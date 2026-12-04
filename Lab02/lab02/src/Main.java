public class Main {
    public static void main(String[] args) {
//        Book pasapatee = new Book("Pasapatee","Someone",-99.0);
//        pasapatee.updatePrice(-10000);
//        System.out.println(pasapatee.getDetails());
//        Book blank = new Book();
//        System.out.println(blank.getDetails());

        Book unknownBook = new Book();
        System.out.println(unknownBook.getDetails());

        Book hp1Book = new Book("Harry Potter and the Philosopher\'s Stone", "J.K. Rowling", 350.00);
        System.out.println(hp1Book.getDetails());

        hp1Book.updatePrice(32000.00);
        System.out.println(hp1Book.getDetails());

        hp1Book.applyDiscount(12);
        System.out.println(hp1Book.getDetails());
    }
}
