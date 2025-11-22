package CurrentProject.AgriInvoicePro.controller;

import CurrentProject.AgriInvoicePro.model.DTO.CreditNoteDto;
import CurrentProject.AgriInvoicePro.service.CreditNoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/credit-notes")
@RequiredArgsConstructor
public class InvoiceController {


    private final CreditNoteService service;

    @PostMapping("/upload")
    public ResponseEntity<CreditNoteDto> uploadPdf(@RequestPart("file") MultipartFile file) throws Exception {
        CreditNoteDto saved = service.uploadAndParse(file);
        return ResponseEntity.created(URI.create("/api/credit-notes/" + saved.getId())).body(saved);
    }

    @GetMapping("/all")
    public ResponseEntity<List<CreditNoteDto>> listAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CreditNoteDto> getById(@PathVariable String id) {
        return service.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
}