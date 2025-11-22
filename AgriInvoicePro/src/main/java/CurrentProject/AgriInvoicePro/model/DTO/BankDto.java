package CurrentProject.AgriInvoicePro.model.DTO;


import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BankDto {
    private String name;
    private String accountNo;
    private String branch;
    private String ifsc;
}

