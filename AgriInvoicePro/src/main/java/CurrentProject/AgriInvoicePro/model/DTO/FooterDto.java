package CurrentProject.AgriInvoicePro.model.DTO;


import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FooterDto {
    private String jurisdiction;
    private String authorisedSignatory;
    private String notes;
}
