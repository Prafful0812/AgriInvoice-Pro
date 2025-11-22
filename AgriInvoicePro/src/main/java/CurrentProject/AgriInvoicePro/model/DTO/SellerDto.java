package CurrentProject.AgriInvoicePro.model.DTO;



import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SellerDto {
    private String name;
    private String address;
    private String gstin;
    private String state;
    private String stateCode;
    private String email;
    private String pan;
    private BankDto bank;
}

