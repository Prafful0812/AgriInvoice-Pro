package CurrentProject.AgriInvoicePro.model.DTO;


import lombok.*;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ItemDto {
    private Integer slNo;
    private String description;
    private String batch;
    private String quantity;
    private BigDecimal rate;
    private String per;
    private BigDecimal amount;
    private String hsnSac;
}
