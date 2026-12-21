package mate.service;

import java.util.List;
import mate.dto.BookDto;
import mate.dto.BookSearchParametersDto;
import mate.dto.CreateBookRequestDto;

public interface BookService {

    List<BookDto> getAll();

    BookDto getBookById(Long id);

    BookDto createBook(CreateBookRequestDto bookDto);

    BookDto updateBookById(Long id, CreateBookRequestDto bookDto);

    void deleteBookById(Long id);

    List<BookDto> search(BookSearchParametersDto bookSearchParametersDto);

}
