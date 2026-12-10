public class Main {
    public static void main(String[] args){
//        Book pasapatee = new Book("PasaPatee","Somchai",-199.00);
//        System.out.println(pasapatee.getDetails());
//        pasapatee.updatePrice(-1900000);
//        System.out.println(pasapatee.getDetails());

        Book unknownBook = new Book();
        System.out.println(unknownBook.getDetails());

        Book hp1Book = new Book("Harry Potter and the Philosopher\'s Stone", "J.K. Rowling", 350.00);
        System.out.println(hp1Book.getDetails());

        hp1Book.updatePrice(32000.00);
        System.out.println(hp1Book.getDetails());


        double[] discounts = {-20, 0, 0.5, 25.00, 50, 100.00, 150};
        for (double discount : discounts) {
            Book testBook = new Book("Harry Potter and the Philosopher\'s Stone", "J.K. Rowling", 350.00);
            testBook.applyDiscount(discount);
        }
    }
}