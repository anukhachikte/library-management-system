package edu.library_management_system.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import edu.library_management_system.entity.Book;
@Repository //internally it create class nd create bean

//repo directly connect with db so he only knows the book 
//he had no idea about bookdto

public interface BookRepository extends JpaRepository <Book, Integer>{
       
	public Book findByTitleAndAuthor(String title,String author);
        //Internally jpql Query Work 
	// select b from book b where
	//b.title=:title and b.author=:author
	
	@Query("select b from Book b where b.price=:price")
	//: parameter
	public List<Book> getBookByPrice(double price );
}
    