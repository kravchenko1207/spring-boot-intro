package mate.repository;

import java.util.List;
import mate.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {

    List<Book> id(Long id);
}
