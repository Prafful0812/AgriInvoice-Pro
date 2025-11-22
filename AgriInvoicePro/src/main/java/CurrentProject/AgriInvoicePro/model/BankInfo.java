package CurrentProject.AgriInvoicePro.model;


import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BankInfo {
    private String name;
    private String accountNo;
    private String branch;
    private String ifsc;
}

