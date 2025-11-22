package CurrentProject.AgriInvoicePro.model.DTO;


import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDate;
import java.util.List;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreditNoteDto {

    private String id;

    @NotBlank
    private String creditNoteNo;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate date;

    @Valid
    private SellerDto seller;

    @Valid
    private PartyDto consignee;

    @Valid
    private PartyDto buyer;

    private String originalInvoiceNo;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate originalInvoiceDate;

    private String buyerOrderNo;
    private String dispatchDocNo;
    private String dispatchedThrough;
    private String destination;
    private String modeTermsPayment;
    private String termsOfDelivery;

    @Valid
    private List<ItemDto> items;

    @Valid
    private TotalDto total;

    @Valid
    private FooterDto footer;
}

