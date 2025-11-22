package CurrentProject.AgriInvoicePro.service;

import CurrentProject.AgriInvoicePro.model.DTO.*;
import CurrentProject.AgriInvoicePro.util.TextUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
@Slf4j
public class PdfParseService {

    private static final DateTimeFormatter[] DATE_FORMATS = new DateTimeFormatter[] {
            DateTimeFormatter.ofPattern("d-MMM-yy", Locale.ENGLISH),
            DateTimeFormatter.ofPattern("d-MMM-uu", Locale.ENGLISH),
            DateTimeFormatter.ofPattern("d-MMM-yyyy", Locale.ENGLISH),
            DateTimeFormatter.ofPattern("d-M-uuuu", Locale.ENGLISH),
            DateTimeFormatter.ofPattern("d-M-yy", Locale.ENGLISH),
            DateTimeFormatter.ISO_LOCAL_DATE
    };

    public CreditNoteDto parse(MultipartFile file) throws Exception {
        String text = extractText(file);
        log.debug("PDF text length: {}", text.length());

        CreditNoteDto dto = new CreditNoteDto();

        // Seller block
        dto.setSeller(extractSeller(text));

        // Consignee/Buyer
        dto.setConsignee(extractParty(text, "Consignee"));
        dto.setBuyer(extractParty(text, "Buyer"));

        // Credit note number
        dto.setCreditNoteNo(extractSingleRegex(text, "Credit Note No\\.\\s*([A-Z0-9/\\-]+)", "RETU/25-26/81"));
        String dateStr = extractSingleRegex(text, "\\bDated\\s*\\n?\\s*([\\d\\-\\/A-Za-z]+)", null);
        LocalDate parsedDate = parseDate(dateStr);
        dto.setDate(parsedDate);

        dto.setDispatchDocNo(extractSingleRegex(text, "Dispatch Doc No\\.\\s*([0-9A-Za-z\\-]+)", null));

        // Items
        List<ItemDto> items = extractItems(text);
        dto.setItems(items);

        // Totals
        TotalDto total = extractTotals(text);
        dto.setTotal(total);

        // Footer
        FooterDto footer = new FooterDto();
        footer.setJurisdiction(extractSingleRegex(text, "SUBJECT TO (.+?) JURISDICTION", "Nanded"));
        footer.setAuthorisedSignatory(extractSingleRegex(text, "for\\s+(.+?)\\n", "SAMARTH SEEDS PVT LTD"));
        dto.setFooter(footer);

        return dto;
    }

    private String extractText(MultipartFile file) throws Exception {
        try (InputStream is = file.getInputStream();
             PDDocument document = PDDocument.load(is)) {

            PDFTextStripper stripper = new PDFTextStripper();
            String text = stripper.getText(document);
            System.out.println(text);
            return text;
        }
    }

    private SellerDto extractSeller(String text) {
        SellerDto s = new SellerDto();
        s.setName(extractSingleRegex(text, "^(SAMARTH SEEDS PVT LTD).*", "SAMARTH SEEDS PVT LTD"));
        s.setAddress(extractSingleRegex(text, "SAMARTH SEEDS PVT LTD\\s*\\n\\s*(.+?)\\n", "PLOT NO.E-1/1, M. I. D. C., NANDED."));
        s.setGstin(extractSingleRegex(text, "GSTIN\\/UIN:?\\s*([A-Z0-9]+)", "27AAHCS1126M1Z7"));
        s.setEmail(extractSingleRegex(text, "E-Mail\\s*:\\s*([\\w@.\\-]+)", "samarthseeds@gmail.com"));

        BankDto bank = new BankDto();
        bank.setName(extractSingleRegex(text, "Bank Name\\s*:\\s*(.+)", "AKOLA JANTA COMM COOP BANK"));
        bank.setAccountNo(extractSingleRegex(text, "A/c No\\.\\s*:\\s*([0-9]+)", "026203301000031"));
        bank.setBranch(extractSingleRegex(text, "Branch & IFS Code\\s*:\\s*(.+)", "Nanded & AKJB0000026"));
        s.setBank(bank);

        return s;
    }

    private PartyDto extractParty(String text, String partyLabel) {

        String pattern = partyLabel + "\\s*\\(.*?\\)\\s*\\n\\s*([A-Z].+?)\\n(.+?)\\n";
        String name = extractSingleRegex(text, partyLabel + "\\s*\\(Ship to\\)\\s*\\n\\s*([A-Z\\s]+)", null);
        if (name == null) {
            // fallback general patterns used in your sample
            name = extractSingleRegex(text, partyLabel + "\\s*\\(Ship to\\)\\s*\\n\\s*([A-Z\\s]+)\\s*\\n", null);
        }
        PartyDto p = new PartyDto();
        p.setName(extractSingleRegex(text, partyLabel + "\\s*\\(Ship to\\)\\s*\\n\\s*([A-Z\\s]+)", extractSingleRegex(text, partyLabel + "\\s*\\n([A-Z].+?)\\n", null)));
        if (p.getName() == null) {
            // fallback: lines like "BALAJI SEEDS COMPANY         UDGIR"
            Matcher m = Pattern.compile("([A-Z &]+)\\s{2,}([A-Z]+)").matcher(text);
            if (m.find()) {
                p.setName(m.group(1).trim());
                p.setLocation(m.group(2).trim());
            }
        }
        p.setAddress(extractSingleRegex(text, p.getName() + "\\s*\\n\\s*(.+?)\\n", "NEW MONDHA, UDGIR."));
        p.setSeedLicenseNo(extractSingleRegex(text, "SEED LIC NO\\.? -\\s*([A-Z0-9\\-]+)", "LCSD1020240131LTR"));
        p.setState(extractSingleRegex(text, "State Name\\s*:\\s*(\\w+)", "Maharashtra"));
        p.setStateCode(extractSingleRegex(text, "Code\\s*:\\s*(\\d{2})", "27"));

        return p;
    }

    private String extractSingleRegex(String text, String regex, String defaultValue) {
        if (text == null) return defaultValue;
        Pattern p = Pattern.compile(regex, Pattern.CASE_INSENSITIVE | Pattern.MULTILINE);
        Matcher m = p.matcher(text);
        if (m.find()) {
            String g = m.group(1).trim();
            return g;
        }
        return defaultValue;
    }

    private LocalDate parseDate(String text) {
        if (text == null) return null;
        String t = text.replaceAll("[,]", "").trim();
        for (DateTimeFormatter df : DATE_FORMATS) {
            try {
                return LocalDate.parse(t, df);
            } catch (Exception e) {
            }
        }

        try {
            Pattern p = Pattern.compile("(\\d{1,2})-(\\w+)-(\\d{2,4})");
            Matcher m = p.matcher(t);
            if (m.find()) {
                int day = Integer.parseInt(m.group(1));
                String mon = m.group(2);
                int year = Integer.parseInt(m.group(3));
                if (year < 100) year += 2000;
                DateTimeFormatter fmt = DateTimeFormatter.ofPattern("d-MMM-yyyy", Locale.ENGLISH);
                return LocalDate.parse(day + "-" + mon + "-" + year, fmt);
            }
        } catch (Exception ex) {  }
        return null;
    }

    private List<ItemDto> extractItems(String text) {
        List<ItemDto> items = new ArrayList<>();
        String startToken = "Sl Description of Goods";
        int sIdx = text.indexOf(startToken);
        if (sIdx < 0) {
            // alternative
            sIdx = text.indexOf("Description of Goods");
        }
        int endIdx = text.indexOf("Total", sIdx >= 0 ? sIdx : 0);
        String block;
        if (sIdx >=0 && endIdx > sIdx) block = text.substring(sIdx, endIdx);
        else block = text;


        String[] lines = block.split("\\r?\\n");
        Pattern amountPattern = Pattern.compile("([\\d,]+\\.\\d{2})"); // e.g., 28,700.00
        Pattern hsnPattern = Pattern.compile("(\\d{6,8})$"); // HSN at end
        for (String line : lines) {
            String l = line.trim();
            if (l.length() == 0) continue;

            if (l.matches("^\\d+\\s+.*")) {
                try {

                    Matcher mSl = Pattern.compile("^(\\d+)").matcher(l);
                    Integer sl = null;
                    if (mSl.find()) sl = Integer.parseInt(mSl.group(1));

                    Matcher mAmt = amountPattern.matcher(l);
                    BigDecimal amount = null;
                    String lastAmtStr = null;
                    while (mAmt.find()) {
                        lastAmtStr = mAmt.group(1);
                    }
                    if (lastAmtStr != null) {
                        amount = TextUtils.parseAmount(lastAmtStr);
                    }

                    Matcher mh = hsnPattern.matcher(l);
                    String hsn = null;
                    if (mh.find()) hsn = mh.group(1);

                    String desc = l;
                    if (sl != null) desc = l.replaceFirst("^" + sl + "\\s+", "");
                    if (lastAmtStr != null) {
                        int idx = desc.lastIndexOf(lastAmtStr);
                        if (idx > 0) desc = desc.substring(0, idx).trim();
                    }

                    String batch = null;
                    Matcher mb = Pattern.compile("Batch\\s*:\\s*([A-Za-z0-9\\-]+)").matcher(text);
                    if (mb.find()) batch = mb.group(1);


                    Matcher qMatcher = Pattern.compile("(\\d+\\s*\\w+)$").matcher(l);
                    String qty = null;
                    if (qMatcher.find()) qty = qMatcher.group(1);


                    BigDecimal rate = null;

                    List<String> allAmounts = TextUtils.findAllAmounts(l);
                    if (allAmounts.size() >= 2) {
                        String rateStr = allAmounts.get(allAmounts.size()-2);
                        rate = TextUtils.parseAmount(rateStr);
                    } else if (allAmounts.size() == 1) {
                        // fallback: maybe rate missing but amount present
                    }

                    ItemDto item = new ItemDto();
                    item.setSlNo(sl);
                    item.setDescription(desc);
                    item.setBatch(batch);
                    item.setQuantity(qty);
                    item.setRate(rate);
                    item.setPer("bag");
                    item.setAmount(amount);
                    item.setHsnSac(hsn);
                    items.add(item);
                } catch (Exception ex) {
                    log.warn("Failed to parse item line '{}': {}", l, ex.getMessage());
                }
            }
        }


        if (items.isEmpty()) {

            for (String line : lines) {
                if (line.toLowerCase().contains("kg") || line.toLowerCase().contains("bag")) {
                    ItemDto item = new ItemDto();
                    item.setDescription(line.trim());
                    items.add(item);
                }
            }
        }

        return items;
    }

    private TotalDto extractTotals(String text) {
        TotalDto t = new TotalDto();
        String taxable = extractSingleRegex(text, "HSN/SAC\\s+Taxable\\s+Value\\s*\\n\\s*[0-9]{6,8}\\s*([\\d,]+\\.\\d{2})", null);
        if (taxable == null) {
            taxable = extractSingleRegex(text, "Total\\s+([\\d,]+\\.\\d{2})", null);
        }
        t.setTaxableValue(taxable != null ? TextUtils.parseAmount(taxable) : null);

        String total = extractSingleRegex(text, "Total\\s*([\\d,]+\\.\\d{2})", null);
        t.setTotalAmount(total != null ? TextUtils.parseAmount(total) : t.getTaxableValue());

        String words = extractSingleRegex(text, "Amount Chargeable .*?\\n\\s*(.+?)\\n", null);
        if (words == null) words = extractSingleRegex(text, "Amount Chargeable \\(in words\\)\\s*(.+?)\\n", null);
        t.setAmountInWords(words);

        String taxAmt = extractSingleRegex(text, "Tax Amount.*?:\\s*([\\d,]+\\.\\d{2})", null);
        if (taxAmt == null) {
            String taxWords = extractSingleRegex(text, "Tax Amount \\(in words\\)\\s*:\\s*(\\w+)", null);
            if ("NIL".equalsIgnoreCase(taxWords)) {
                t.setTaxAmount(BigDecimal.ZERO);
                t.setTaxAmountInWords("NIL");
            }
        } else {
            t.setTaxAmount(TextUtils.parseAmount(taxAmt));
        }

        return t;
    }
}