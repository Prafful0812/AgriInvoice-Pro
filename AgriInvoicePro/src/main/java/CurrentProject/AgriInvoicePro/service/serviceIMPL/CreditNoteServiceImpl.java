package CurrentProject.AgriInvoicePro.service.serviceIMPL;

import CurrentProject.AgriInvoicePro.Mapper.CreditNoteMapper;
import CurrentProject.AgriInvoicePro.model.CreditNote;
import CurrentProject.AgriInvoicePro.model.DTO.CreditNoteDto;
import CurrentProject.AgriInvoicePro.repository.CreditNoteRepository;
import CurrentProject.AgriInvoicePro.service.CreditNoteService;
import CurrentProject.AgriInvoicePro.service.PdfParseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CreditNoteServiceImpl implements CreditNoteService {

    private final CreditNoteRepository repository;
    private final CreditNoteMapper mapper;
    private final PdfParseService pdfParseService;

    @Override
    public CreditNoteDto create(CreditNoteDto dto) {
        CreditNote entity = mapper.toEntity(dto);
        entity.setCreatedAt(Instant.now());
        CreditNote saved = repository.save(entity);
        return mapper.toDto(saved);
    }

    @Override
    public CreditNoteDto uploadAndParse(MultipartFile file) throws Exception {
        CreditNoteDto parsed = pdfParseService.parse(file);
        CreditNote entity = mapper.toEntity(parsed);
        entity.setCreatedAt(Instant.now());
        CreditNote saved = repository.save(entity);
        return mapper.toDto(saved);
    }

    @Override
    public Optional<CreditNoteDto> findById(String id) {
        return repository.findById(id).map(mapper::toDto);
    }

    @Override
    public List<CreditNoteDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).collect(Collectors.toList());
    }
}