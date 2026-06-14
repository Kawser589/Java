public class BookList{
	private Book books[];
	public BookList(){
		books = new Book[5];
	}
	public BookList (int size){
		books = new Book[size];
	}
	public void insert (Book b){
		boolean flag = false;
		for (int i = 0; i < books.length; i ++){
			if (books[i] == null){
				books[i] = b;
				flag = true;
				break;
			}
		}
		if(flag){
			System.out.println("\nNew Book Added Successfully....\n\n");
		}
		else{
			System.out.println("\nBook Adding FAILD ! ! !\n\n");
		}
	}
	public Book getByBookId(String bookId){
		Book b = null;
		for (int i = 0; i < books.length; i ++){
			if (books[i] != null){
				if(books[i].getBookId().equals(bookId)){
					b = books[i];
					break;
				}
			}
		}
		return b;
	}
	public void remove (String bookId){
		boolean flag = false;
		for (int i = 0; i < books.length; i++){
			if (books[i] != null){
				if(books[i].getBookId().equals(bookId)){
					books[i] = null;
					flag = true;
					break;
				}
			}
		}
		if(flag){
			System.out.println("\nBook Delete Successful...\n\n");
		}
		else{
			System.out.println("\nNo Book found with this ID ! !\n\n");
		}
	}
	public Book getByBookName(String bookName){
		Book b = null;
		for (int i = 0; i < books.length; i ++){
			if (books[i] != null){
				if(books[i].getBookName().equals(bookName)){
					b = books[i];
					break;
				}
			}
		}
		return b;
	}
	public void showAll(){
		for(int i=0; i<books.length; i++){
			if(books[i] != null){
				books[i].showDetails();
			}
		}
	}
}

			
		
	
	
	