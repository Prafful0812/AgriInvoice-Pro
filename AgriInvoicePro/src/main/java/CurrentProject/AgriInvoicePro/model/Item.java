package CurrentProject.AgriInvoicePro.model;


import lombok.*;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Item {
    private Integer slNo;
    private String description;
    private String batch;
    private String quantity; // keeping as string because PDF may contain 14 bags
    private BigDecimal rate;
    private String per; // eg. per bag
    private BigDecimal amount;
    private String hsnSac;
}

