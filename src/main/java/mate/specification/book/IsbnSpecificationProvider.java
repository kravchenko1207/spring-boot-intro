package mate.specification.book;

import mate.model.Book;
import mate.specification.SpecificationProvider;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

@Component
public class IsbnSpecificationProvider implements SpecificationProvider<Book> {
    @Override
    public String getKey() {
        return "isbn";
    }

    @Override
    public Specification<Book> getSpecification(String value) {
        return (root, query, criteriaBuilder)
                -> criteriaBuilder.equal(root.get(getKey()), value);
    }
}
