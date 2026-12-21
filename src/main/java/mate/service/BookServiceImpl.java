package mate.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import mate.dto.BookDto;
import mate.dto.BookSearchParametersDto;
import mate.dto.CreateBookRequestDto;
import mate.dto.mapper.BookMapper;
import mate.exception.EntityNotFoundException;
import mate.model.Book;
import mate.repository.BookRepository;
import mate.specification.book.BookSpecificationBuilder;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final BookMapper bookMapper;
    private final BookSpecificationBuilder bookSpecificationBuilder;

    @Override
    public List<BookDto> getAll() {
        return bookRepository.findAll().stream()
                .map(bookMapper::toBookDto)
                .toList();
    }

    @Override
    public BookDto getBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Book with id " + id + " not found"
                ));
        return bookMapper.toBookDto(book);
    }

    @Override
    public BookDto createBook(CreateBookRequestDto bookDto) {
        return bookMapper.toBookDto(bookRepository.save(bookMapper.toBookEntity(bookDto)));
    }

    @Override
    public BookDto updateBookById(Long id, CreateBookRequestDto bookDto) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Book with id " + id + " not found"
                ));
        bookMapper.updateBook(bookDto, book);
        return bookMapper.toBookDto(bookRepository.save(book));
    }

    @Override
    public void deleteBookById(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new EntityNotFoundException("Book with id " + id + " not found");
        }
        bookRepository.deleteById(id);
    }

    @Override
    public List<BookDto> search(BookSearchParametersDto bookSearchParametersDto) {
        Specification<Book> specification = bookSpecificationBuilder.build(bookSearchParametersDto);
        List<Book> filteredBooks = bookRepository.findAll(specification);
        return filteredBooks.stream()
                .map(bookMapper::toBookDto)
                .toList();
    }
}
