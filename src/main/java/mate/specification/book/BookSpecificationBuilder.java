package mate.specification.book;

import lombok.RequiredArgsConstructor;
import mate.dto.BookSearchParametersDto;
import mate.model.Book;
import mate.specification.SpecificationProvider;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BookSpecificationBuilder {
    private static final String TITLE = "title";
    private static final String AUTHOR = "author";
    private static final String ISBN = "isbn";
    private final BookSpecificationProviderManager bookSpecificationProviderManager;

    public Specification<Book> build(BookSearchParametersDto bookSearchParametersDto) {
        Specification<Book> specification = (root, query, criteriaBuilder)
                -> criteriaBuilder.conjunction();

        if (bookSearchParametersDto.title() != null && !bookSearchParametersDto.title().isBlank()) {
            SpecificationProvider<Book> titleProvider = bookSpecificationProviderManager
                    .getSpecificationProvider(TITLE);

            Specification<Book> titleSpecification = titleProvider
                    .getSpecification(bookSearchParametersDto.title());

            specification = specification.and(titleSpecification);
        }

        if (bookSearchParametersDto.author() != null && !bookSearchParametersDto.author()
                .isBlank()) {
            SpecificationProvider<Book> authorProvider = bookSpecificationProviderManager
                    .getSpecificationProvider(AUTHOR);

            Specification<Book> authorSpecification = authorProvider
                    .getSpecification(bookSearchParametersDto.author());

            specification = specification.and(authorSpecification);
        }

        if (bookSearchParametersDto.isbn() != null && !bookSearchParametersDto.isbn().isBlank()) {
            SpecificationProvider<Book> isbnProvider = bookSpecificationProviderManager
                    .getSpecificationProvider(ISBN);

            Specification<Book> isbnSpecification = isbnProvider
                    .getSpecification(bookSearchParametersDto.isbn());

            specification = specification.and(isbnSpecification);
        }

        return specification;
    }
}
