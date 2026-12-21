package mate.specification.book;

import java.util.Locale;
import mate.model.Book;
import mate.specification.SpecificationProvider;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

@Component
public class AuthorSpecificationProvider implements SpecificationProvider<Book> {
    @Override
    public String getKey() {
        return "author";
    }

    @Override
    public Specification<Book> getSpecification(String value) {
        return (root, criteriaQuery, criteriaBuilder)
                -> criteriaBuilder.like(
                        criteriaBuilder.lower(root.get(getKey())),
                "%" + value.toLowerCase(Locale.ROOT) + "%"
        );
    }
}
