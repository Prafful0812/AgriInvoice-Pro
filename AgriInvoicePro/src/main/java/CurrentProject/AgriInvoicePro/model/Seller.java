package CurrentProject.AgriInvoicePro.model;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Seller {
    private String name;
    private String address;
    private String gstin;
    private String state;
    private String stateCode;
    private String email;
    private String pan;
    private BankInfo bank;
}
