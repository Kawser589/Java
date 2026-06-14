public class Book {
	private String bookName;
	private String bookAuthor;
	private String bookId;
	private String bookType;
	private int bookCopy;
	private static int uniqueBookCounter = 0;
	
	public Book () {}
	public Book (String bookName, String bookAuthor, String bookId, String bookType, int bookCopy){
		setName(bookName);
		setAuthor (bookAuthor);
		setId (bookId);
		setType (bookType);
		setCopy (bookCopy);
		uniqueBookCounter++; 
	}
	public void setName(String bookName) {
		this.bookName = bookName;
	}
	public String getName(){
		return bookName;
	}
	public void setAuthor(String bookAuthor){
		this.bookAuthor = bookAuthor;
	}
	public String getAuthor(){
		return bookAuthor;
	}
	public void setId (String bookId){
		this.bookId = bookId;
	}
	public String getId (){
		return bookId;
	}
	public void setType(String bookType){
		this.bookType = bookType;
	}
	public String getType (){
		return bookType;
	}
	public void setCopy (int bookCopy) {
		this.bookCopy = bookCopy;
	}
	public int setCopy(){
		return bookCopy;
	}
	 public static int getUniqueBookCounter() {
        return uniqueBookCounter;
    }
	public void showDetails() {
        System.out.println("Book Name: " + bookName);
        System.out.println("Book Author: " + bookAuthor);
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Type: " + bookType);
        System.out.println("Number of Copies: " + bookCopy);
    }
	public void addBookCopy(int x) {
        this.bookCopy += x;
    }
	public static void totalNumberOfUniqueBooks() {
        System.out.println("Total Number of Unique Books: " + uniqueBookCounter);
    }
}