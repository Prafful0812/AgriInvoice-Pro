package CurrentProject.AgriInvoicePro.model;

import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

@Document(collection = "credit_notes")
public class CreditNote {
    @Id
    private String id;

    private String creditNoteNo;
    private LocalDate date;

    private Seller seller;
    private Party consignee;
    private Party buyer;

    private String originalInvoiceNo;
    private LocalDate originalInvoiceDate;
    private String buyerOrderNo;
    private String dispatchDocNo;
    private String dispatchedThrough;
    private String destination;
    private String modeTermsPayment;
    private String termsOfDelivery;

    private List<Item> items;
    private Total total;
    private Footer footer;

    @CreatedDate
    private Instant createdAt;
}