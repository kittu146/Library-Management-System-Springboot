package in.rahul.main.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "books")

public class Books {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long bookId;

	@NotBlank(message = "Book Title is Required.")
	private String bookTitle;

	@NotBlank(message = "Book Author is Required.")
	private String bookAuthor;

	// @NotBlank(message = "Book Category is Required.")
	private String bookCategory;

	@NotNull(message = "Book Available Copies is Required.")
	private int bookAvailableCopies;

	public long getBookId() {
		return bookId;
	}

	public void setBookId(long bookId) {
		this.bookId = bookId;
	}

	public String getBookTitle() {
		return bookTitle;
	}

	public void setBookTitle(String bookTitle) {
		this.bookTitle = bookTitle;
	}

	public String getBookAuthor() {
		return bookAuthor;
	}

	public void setBookAuthor(String bookAuthor) {
		this.bookAuthor = bookAuthor;
	}

	public String getBookCategory() {
		return bookCategory;
	}

	public void setBookCategory(String bookCategory) {
		this.bookCategory = bookCategory;
	}

	public int getBookAvailableCopies() {
		return bookAvailableCopies;
	}

	public void setBookAvailableCopies(int bookAvailableCopies) {
		this.bookAvailableCopies = bookAvailableCopies;
	}
	

}
