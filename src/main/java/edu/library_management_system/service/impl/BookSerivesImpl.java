package edu.library_management_system.service.impl;

//Business Logic in services layer repository builtin method we call
//nd others method like entity to dto and viceversa
import java.util.List;
import org.springframework.data.domain.Pageable;
;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import edu.library_management_system.dto.UpdateBookPriceDto;
import edu.library_management_system.dto.request.BookRequestDto;
import edu.library_management_system.dto.response.BookResponseDto;
import edu.library_management_system.entity.Book;
import edu.library_management_system.mapper.BookMapper;
import edu.library_management_system.repository.BookRepository;
import edu.library_management_system.service.BookServices;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BookSerivesImpl implements BookServices {

	private final BookRepository bookrepository;
	private final BookMapper mapper;

	// fetch book by id using this logic
	@Override
	public BookResponseDto getBookById(int id) {

		// If a value is present, returns the value(book),
		// otherwise throws NoSuchElementException.

		Book book = bookrepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Book not Found with Given ID:"+id));
		return mapper.toDto(book);
	}

	@Override
	public List<BookResponseDto> getAllBooks() {
		// TODO Auto-generated method stub

		List<Book> books = bookrepository.findAll();
		return books.stream().map(mapper::toDto).toList();
	}

	@Override
	public BookResponseDto getBookByTitleAndAuthor(String title, String author) {

		Book book = bookrepository.findByTitleAndAuthor(title, author);
		// TODO Auto-generated method stub
		return mapper.toDto(book);
	}

	@Override
	public List<BookResponseDto> getBookByPrice(double price) {

		List<Book> books = bookrepository.getBookByPrice(price);

		return books.stream().map(mapper::toDto).toList();
	}

	@Override
	public BookResponseDto addBook(BookRequestDto dto) {
		// TODO Auto-generated method stub
		// convert bookdto book into
		Book book = mapper.toEntity(dto);
		Book newBook = bookrepository.save(book);

		// return to user in form of dto again
		return mapper.toDto(newBook);
	}

	@Override
	public BookResponseDto updateBook(int id, BookRequestDto dto) {

		Book book = bookrepository.findById(id).orElseThrow();

		book.setTitle(dto.getTitle());
		book.setAuthor(dto.getAuthor());
		book.setPrice(dto.getPrice());
		book.setYear(dto.getYear());

		Book updated = bookrepository.save(book);

		return mapper.toDto(updated);
	}

	@Override
	public BookResponseDto updateBookPrice(int id, UpdateBookPriceDto dto) {
		Book book = bookrepository.findById(id).orElseThrow();

		book.setPrice(dto.getPrice());

		Book b = bookrepository.save(book);

		return mapper.toDto(b);
		// return nhi karna kuch so no return later on changes in return type im
	}

	@Override
	public void deleteBook(int id) {
		// bookrepository.deleteById(id);

		// or

		// used most in real time senario
		Book book = bookrepository.findById(id).orElseThrow();
		bookrepository.delete(book);

	}

	@Override
	public Page<BookResponseDto> getBooks(Pageable p) {
		Page<Book> books = bookrepository.findAll(p);

		return books.map(mapper::toDto);
	}

}
