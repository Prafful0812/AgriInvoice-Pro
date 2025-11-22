package CurrentProject.AgriInvoicePro.model.DTO;


import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PartyDto {
    private String name;
    private String location;
    private String address;
    private String seedLicenseNo;
    private String state;
    private String stateCode;
    private String placeOfSupply;
}
