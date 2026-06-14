import java.util.Scanner;

public class LibraryManagement{
	public static void main (String [] args){
		Scanner scStr = new Scanner(System.in);
		Scanner scNum = new Scanner(System.in);
		
		BookList books = new BookList(200);
		System.out.println("=== Welcome to Library Management System ===");
		while(true){
			System.out.println("\n1. Show Available Books");
			System.out.println("2. Insert a new Book");
			System.out.println("3. Show a Book");
			System.out.println("4. Delete a Book");
			System.out.println("5. Search a book By Name");
			System.out.println("0. Exit\n");
			
			System.out.print("Enter Option Number: ");
			int option = scNum.nextInt();
			System.out.print("\n");
			if (option == 1){
				
				books.showAll();
			}
			if (option == 2){
				System.out.println("**Enter Book Information**");
					System.out.print("Enter Book Name: ");
					String bookName = scStr.nextLine();
					System.out.print("Enter Book Author: ");
					String bookAuthor = scStr.nextLine();
					System.out.print("Enter Book ID: ");
					String bookId = scStr.nextLine();
					System.out.print("Enter Book Type: ");
					String bookType = scStr.nextLine();
					
					Book b = new Book(bookName, bookAuthor, bookId, bookType);
					books.insert(b);
			}
			if (option == 3){
				System.out.print("Enter Book ID to See Details: ");
					String bookId = scStr.nextLine();
					Book b = books.getByBookId(bookId);
					if(b != null){
						b.showDetails();
					}
					else{
						System.out.println("\nNo Book Found with this ID\n");
					}
			}
			if (option == 4){
				System.out.print("Enter Book ID to remove Book: ");
					String bookId = scStr.nextLine();
					books.remove(bookId);
			}
			if (option == 5){
				System.out.print("Enter Book name to search Book: ");
				String bookName = scStr.nextLine();
				Book b = books.getByBookName(bookName);
				if (b != null ){
					b.showDetails();
				}
				else{
					System.out.println("\nNo Book found by this name!\n");
				}
			}
			if (option == 0){
				break;
			}
			
		}
	}
}