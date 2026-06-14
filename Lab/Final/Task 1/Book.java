public class Book {
	private String bookName;
	private String bookAuthor;
	private String bookId;
	private String bookType;
		
	public Book () {}
	public Book (String bookName, String bookAuthor, String bookId, String bookType){
		setBookName(bookName);
		setBookAuthor(bookAuthor);
		setBookId(bookId);
		setBookType(bookType);
	}
	
	public void setBookName(String bookName) {
		this.bookName = bookName;
	}
	public String getBookName(){
		return bookName;
	}
	public void setBookAuthor(String bookAuthor){
		this.bookAuthor = bookAuthor;
	}
	public String getBookAuthor(){
		return bookAuthor;
	}
	public void setBookId (String bookId){
		this.bookId = bookId;
	}
	public String getBookId (){
		return bookId;
	}
	public void setBookType(String bookType){
		this.bookType = bookType;
	}
	public String getBookType (){
		return bookType;
	}
	public void showDetails() {
        System.out.println("Book Name: " + bookName);
        System.out.println("Book Author: " + bookAuthor);
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Type: " + bookType);
    }
}