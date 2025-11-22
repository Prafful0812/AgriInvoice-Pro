package CurrentProject.AgriInvoicePro.model;


import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Footer {
    private String jurisdiction;
    private String authorisedSignatory;
    private String notes;


}

