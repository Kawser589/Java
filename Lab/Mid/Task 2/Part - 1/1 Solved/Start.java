public class Start {
	public static void main (String [] args) {
		
		Book book1 = new Book("Bangla", "Tanvir", "101", "Educational", 5);
        Book book2 = new Book("Calculus", "James Stewart", "8th", "Mathmatics", 10);
        Book book3 = new Book("Boss Baby", "Netflix", "45th", "Animation Story", 15);
        Book book4 = new Book("Angry Birds 2", "Rio", "2nd", "Gamming", 20);

		book1.showDetails();
		book2.showDetails();
        book3.showDetails();
        book4.showDetails();

		book4.addBookCopy(3);
        book4.showDetails();
		
        Book.totalNumberOfUniqueBooks();
		
	}
}