package mate.dto.mapper;

import mate.dto.BookDto;
import mate.dto.CreateBookRequestDto;
import mate.model.Book;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface BookMapper {
    BookDto toBookDto(Book book);

    Book toBookEntity(CreateBookRequestDto requestDto);

    @Mapping(target = "id", ignore = true)
    Book updateBook(CreateBookRequestDto requestDto, @MappingTarget Book book);
}
