public class Main {
    public static void main(String[] args) {
        System.out.println("First System: ");

        Book book1 = new Book("Java book" , 100.0, "author A");
        Book book2 = new Book("python book", 200.0," author B");

        System.out.println("Name: " + book1.getName() + " Price: " + book1.getPrice() + " Author: " + book1.getAuthor() + " Discount: " + book1.getDiscount());
        System.out.println("Name: " + book2.getName() + " Price: " + book2.getPrice() + " Author: " + book2.getAuthor() + " Discount: " + book2.getDiscount());

        System.out.println(" ");
        
        Movie movie1 = new Movie("Carton", 100.0, "director A");
        Movie movie2 = new Movie("Animation", 200.0, "director B");

        System.out.println("Name: " + movie1.getName() + " Price: " + movie1.getPrice() + " Director: " + movie1.getDirector()+ " Discount: " + movie1.getDiscount());
        System.out.println("Name: " + movie2.getName() + " Price: " + movie2.getPrice() + " Director: " + movie2.getDirector()+ " Discount: " + movie2.getDiscount());
      
    }
}
