package edu.library_management_system.service;

import java.util.List;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import edu.library_management_system.dto.UpdateBookPriceDto;
import edu.library_management_system.dto.request.BookRequestDto;
import edu.library_management_system.dto.response.BookResponseDto;

public interface BookServices {

	// Getting /Fetching book info from user

	// Here we change all return type bookDto To BookResponseDto (For Response DTO)
     
	public BookResponseDto getBookById(int id);
	
	public BookResponseDto getBookByTitleAndAuthor(String title, String author);

	public List<BookResponseDto> getBookByPrice(double price);

	//Pagination
	public Page<BookResponseDto> getBooks(Pageable p);

	public List<BookResponseDto> getAllBooks();

	public BookResponseDto addBook(BookRequestDto dto);

	// update book info

	public BookResponseDto updateBook(int id, BookRequestDto dto);

	public void deleteBook(int id);

	public BookResponseDto updateBookPrice(int id, UpdateBookPriceDto dto);

}
