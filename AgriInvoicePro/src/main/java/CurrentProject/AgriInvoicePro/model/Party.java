package CurrentProject.AgriInvoicePro.model;


import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Party {
    private String name;
    private String location;
    private String address;
    private String seedLicenseNo;
    private String state;
    private String stateCode;

    private String placeOfSupply;
}
