package CurrentProject.AgriInvoicePro.service;

import CurrentProject.AgriInvoicePro.model.DTO.CreditNoteDto;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;

public interface CreditNoteService {
    CreditNoteDto create(CreditNoteDto dto);
    CreditNoteDto uploadAndParse(MultipartFile file) throws Exception;
    Optional<CreditNoteDto> findById(String id);
    List<CreditNoteDto> findAll();
}