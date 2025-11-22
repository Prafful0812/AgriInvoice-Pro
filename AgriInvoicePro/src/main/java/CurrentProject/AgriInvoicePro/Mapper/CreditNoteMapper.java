package CurrentProject.AgriInvoicePro.Mapper;

import CurrentProject.AgriInvoicePro.model.*;
import CurrentProject.AgriInvoicePro.model.DTO.*;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class CreditNoteMapper {

    //All Mentioned Items in bill
    public CreditNote toEntity(CreditNoteDto dto) {
        if (dto == null) return null;
        return CreditNote.builder()
                .id(dto.getId())
                .creditNoteNo(dto.getCreditNoteNo())
                .date(dto.getDate())
                .seller(toSeller(dto.getSeller()))
                .consignee(toParty(dto.getConsignee()))
                .buyer(toParty(dto.getBuyer()))
                .originalInvoiceNo(dto.getOriginalInvoiceNo())
                .originalInvoiceDate(dto.getOriginalInvoiceDate())
                .buyerOrderNo(dto.getBuyerOrderNo())
                .dispatchDocNo(dto.getDispatchDocNo())
                .dispatchedThrough(dto.getDispatchedThrough())
                .destination(dto.getDestination())
                .modeTermsPayment(dto.getModeTermsPayment())
                .termsOfDelivery(dto.getTermsOfDelivery())
                .items(toItemList(dto.getItems()))
                .total(toTotal(dto.getTotal()))
                .footer(toFooter(dto.getFooter()))
                .build();
    }

    public CreditNoteDto toDto(CreditNote entity) {
        if (entity == null) return null;
        return CreditNoteDto.builder()
                .id(entity.getId())
                .creditNoteNo(entity.getCreditNoteNo())
                .date(entity.getDate())
                .seller(toSellerDto(entity.getSeller()))
                .consignee(toPartyDto(entity.getConsignee()))
                .buyer(toPartyDto(entity.getBuyer()))
                .originalInvoiceNo(entity.getOriginalInvoiceNo())
                .originalInvoiceDate(entity.getOriginalInvoiceDate())
                .buyerOrderNo(entity.getBuyerOrderNo())
                .dispatchDocNo(entity.getDispatchDocNo())
                .dispatchedThrough(entity.getDispatchedThrough())
                .destination(entity.getDestination())
                .modeTermsPayment(entity.getModeTermsPayment())
                .termsOfDelivery(entity.getTermsOfDelivery())
                .items(toItemDtoList(entity.getItems()))
                .total(toTotalDto(entity.getTotal()))
                .footer(toFooterDto(entity.getFooter()))
                .build();
    }

    //Seller Details
    private Seller toSeller(SellerDto dto) {
        if (dto == null) return null;
        return Seller.builder()
                .name(dto.getName())
                .address(dto.getAddress())
                .gstin(dto.getGstin())
                .state(dto.getState())
                .stateCode(dto.getStateCode())
                .email(dto.getEmail())
                .pan(dto.getPan())
                .bank(toBank(dto.getBank()))
                .build();
    }

    private SellerDto toSellerDto(Seller s) {
        if (s == null) return null;
        return SellerDto.builder()
                .name(s.getName())
                .address(s.getAddress())
                .gstin(s.getGstin())
                .state(s.getState())
                .stateCode(s.getStateCode())
                .email(s.getEmail())
                .pan(s.getPan())
                .bank(toBankDto(s.getBank()))
                .build();
    }

    //Bank Details
    private BankInfo toBank(BankDto dto) {
        if (dto == null) return null;
        return BankInfo.builder()
                .name(dto.getName())
                .accountNo(dto.getAccountNo())
                .branch(dto.getBranch())
                .ifsc(dto.getIfsc())
                .build();
    }

    private BankDto toBankDto(BankInfo b) {
        if (b == null) return null;
        return BankDto.builder()
                .name(b.getName())
                .accountNo(b.getAccountNo())
                .branch(b.getBranch())
                .ifsc(b.getIfsc())
                .build();
    }

    //Company details for supply items
    private Party toParty(PartyDto dto) {
        if (dto == null) return null;
        return Party.builder()
                .name(dto.getName())
                .location(dto.getLocation())
                .address(dto.getAddress())
                .seedLicenseNo(dto.getSeedLicenseNo())
                .state(dto.getState())
                .stateCode(dto.getStateCode())
                .placeOfSupply(dto.getPlaceOfSupply())
                .build();
    }

    private PartyDto toPartyDto(Party p) {
        if (p == null) return null;
        return PartyDto.builder()
                .name(p.getName())
                .location(p.getLocation())
                .address(p.getAddress())
                .seedLicenseNo(p.getSeedLicenseNo())
                .state(p.getState())
                .stateCode(p.getStateCode())
                .placeOfSupply(p.getPlaceOfSupply())
                .build();
    }

    // Item List
    private List<Item> toItemList(List<ItemDto> dtos) {
        if (dtos == null) return null;
        return dtos.stream().map(d -> Item.builder()
                .slNo(d.getSlNo())
                .description(d.getDescription())
                .batch(d.getBatch())
                .quantity(d.getQuantity())
                .rate(d.getRate())
                .per(d.getPer())
                .amount(d.getAmount())
                .hsnSac(d.getHsnSac())
                .build()).collect(Collectors.toList());
    }

    private List<ItemDto> toItemDtoList(List<Item> items) {
        if (items == null) return null;
        return items.stream().map(i -> ItemDto.builder()
                .slNo(i.getSlNo())
                .description(i.getDescription())
                .batch(i.getBatch())
                .quantity(i.getQuantity())
                .rate(i.getRate())
                .per(i.getPer())
                .amount(i.getAmount())
                .hsnSac(i.getHsnSac())
                .build()).collect(Collectors.toList());
    }

    // Total amount
    private Total toTotal(TotalDto dto) {
        if (dto == null) return null;
        return Total.builder()
                .taxableValue(dto.getTaxableValue())
                .totalAmount(dto.getTotalAmount())
                .amountInWords(dto.getAmountInWords())
                .taxAmount(dto.getTaxAmount())
                .taxAmountInWords(dto.getTaxAmountInWords())
                .build();
    }

    private TotalDto toTotalDto(Total t) {
        if (t == null) return null;
        return TotalDto.builder()
                .taxableValue(t.getTaxableValue())
                .totalAmount(t.getTotalAmount())
                .amountInWords(t.getAmountInWords())
                .taxAmount(t.getTaxAmount())
                .taxAmountInWords(t.getTaxAmountInWords())
                .build();
    }

    // Footer Details
    private Footer toFooter(FooterDto dto) {
        if (dto == null) return null;
        return Footer.builder()
                .jurisdiction(dto.getJurisdiction())
                .authorisedSignatory(dto.getAuthorisedSignatory())
                .notes(dto.getNotes())
                .build();
    }

    private FooterDto toFooterDto(Footer f) {
        if (f == null) return null;
        return FooterDto.builder()
                .jurisdiction(f.getJurisdiction())
                .authorisedSignatory(f.getAuthorisedSignatory())
                .notes(f.getNotes())
                .build();
    }
}
