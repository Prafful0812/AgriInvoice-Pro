package CurrentProject.AgriInvoicePro.repository;

import CurrentProject.AgriInvoicePro.model.CreditNote;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface CreditNoteRepository extends MongoRepository<CreditNote, String> {
    Optional<CreditNote> findByCreditNoteNo(String creditNoteNo);
}
