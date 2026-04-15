package edu.library_management_system.controller;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
//import edu.library_management_system.dto.BookRequestDto;
import edu.library_management_system.dto.UpdateBookPriceDto;
import edu.library_management_system.dto.request.BookRequestDto;
import edu.library_management_system.dto.response.ApiResonposeDto;
import edu.library_management_system.dto.response.BookResponseDto;
import edu.library_management_system.service.BookServices;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

@RestController
@RequestMapping("/book") // -Common end point for all handler method (here book use for all url)
public class BookController {

	// controller->servies->repository connect

	private BookServices bookservices;

	public BookController(BookServices bookServices) {
		this.bookservices = bookServices;
	}

	// Creating the handlers method
	// Not Recommended way to create handler method
	// restAPI created

	@GetMapping("/{id}")
	public ResponseEntity<ApiResonposeDto<BookResponseDto>> getBook(@PathVariable int id) {
		BookResponseDto book = bookservices.getBookById(id);

		return ResponseEntity.ok(ApiResonposeDto.success(book, "Book fetched Successfully "));

	}

	@GetMapping
	public ResponseEntity<ApiResonposeDto<List<BookResponseDto>>> getAllBook() {
		List<BookResponseDto> book = bookservices.getAllBooks();
		return ResponseEntity.ok(ApiResonposeDto.success(book, "Books feteched sucessfully"));
//		return bookservices.getAllBooks();

	}

	@GetMapping("/{search}")
	public ResponseEntity<ApiResonposeDto<BookResponseDto>> getBookBYTitleAndAuthor(
			@RequestParam @NotBlank(message = "title is required") String title,
			@RequestParam @NotBlank(message = "author is required") String author) {
		BookResponseDto book = bookservices.getBookByTitleAndAuthor(title, author);

		return ResponseEntity.ok(ApiResonposeDto.success(book, "Book fetched Successfully"));
	}

	@GetMapping("/price")
	public ResponseEntity<ApiResonposeDto<List<BookResponseDto>>> getBookbyPrice(
			@RequestParam @Positive(message = "price must be greater" + "than 0") double price) {

		List<BookResponseDto> books = bookservices.getBookByPrice(price);

		return ResponseEntity.ok(ApiResonposeDto.success(books, "Books by given Price Fteched Succesfully"));

	}

	@GetMapping("/Filter")
	public ResponseEntity<ApiResonposeDto<List<BookResponseDto>>> getBooks(@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "2") int size, @RequestParam(defaultValue = "title") String sortBy,
			@RequestParam(defaultValue = "asc") String sortDirection) {
		// Sorting Logic
		Sort sort = (sortDirection.equalsIgnoreCase("desc")) ? Sort.by(sortBy).descending()
				: Sort.by(sortBy).ascending();

		Pageable p = PageRequest.of(page, size, sort);

		Page<BookResponseDto> books = bookservices.getBooks(p);

		return ResponseEntity.ok(ApiResonposeDto.success(books.toList(), "Books Feteched Successfully "));
	}

	@PostMapping
	public ResponseEntity<ApiResonposeDto<BookResponseDto>> addBook(@Valid @RequestBody BookRequestDto bookDto) {

		BookResponseDto book = bookservices.addBook(bookDto);

		return ResponseEntity.status(HttpStatus.CREATED).body(ApiResonposeDto.created(book, "Book Added Sucessfully "));
	}

	@PutMapping("/{id}")
	public ResponseEntity<ApiResonposeDto<BookResponseDto>> UpdateBook(@PathVariable int id,
			@Valid @RequestBody BookRequestDto dto) {

		BookResponseDto book = bookservices.updateBook(id, dto);

		return ResponseEntity.ok(ApiResonposeDto.success(book, "Book Updated Sucessfully"));
	}

	@PatchMapping("/{id}")
	public ResponseEntity<ApiResonposeDto<BookResponseDto>> updateBookPrice(@PathVariable int id,
			@Valid @RequestBody UpdateBookPriceDto dto,
			@RequestHeader(value = "prefer", required = false) String prefer) {

		BookResponseDto book = bookservices.updateBookPrice(id, dto);

		if ("return = representation".equals(prefer)) {
			return ResponseEntity.ok(ApiResonposeDto.success(book, "Price Updated Sucessfully"));
		}
		return ResponseEntity.noContent().build();
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteBook(@PathVariable int id) {

		bookservices.deleteBook(id);
		return ResponseEntity.noContent().build();
	}

}
//@RequestBody - it converts the JSON into java object 
//@Valid - Enable the validation annotation 
//Task - Integrated in others methods also like id did