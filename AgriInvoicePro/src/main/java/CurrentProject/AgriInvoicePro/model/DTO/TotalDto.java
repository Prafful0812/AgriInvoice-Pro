package CurrentProject.AgriInvoicePro.model.DTO;


import lombok.*;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TotalDto {
    private BigDecimal taxableValue;
    private BigDecimal totalAmount;
    private String amountInWords;
    private BigDecimal taxAmount;
    private String taxAmountInWords;
}
