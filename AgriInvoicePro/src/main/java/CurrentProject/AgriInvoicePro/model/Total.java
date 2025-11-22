package CurrentProject.AgriInvoicePro.model;


import lombok.*;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Total {
    private BigDecimal taxableValue;
    private BigDecimal totalAmount;
    private String amountInWords;
    private BigDecimal taxAmount;
    private String taxAmountInWords;


}
