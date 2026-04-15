package edu.library_management_system.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import edu.library_management_system.dto.request.BookRequestDto;
import edu.library_management_system.dto.response.BookResponseDto;
import edu.library_management_system.entity.Book;
//coNVERTION OF BOOK INTO BOOKDTO AND VICEVERSA 
//Inject the dependicies injection into pom.xml called model mapper version 3.1.1 
//ModelMapper Work - Entity → DTO & DTO → Entity


@Component
public class BookMapper {
	@Autowired
	private ModelMapper mapper;
	//Here we change bookDto to BookResponseDto for response DTO only in dto 
	public BookResponseDto toDto(Book book) {
		return mapper.map(book, BookResponseDto.class);
	}
  public Book toEntity(BookRequestDto dto) {
	  return mapper.map(dto,Book.class);
	  
  }
}
