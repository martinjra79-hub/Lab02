public class Main {
    public static void main(String[] args) {
//        Book pasapatee = new Book("pasapatee","Somchai Seatang",199);
//        System.out.println(pasapatee.getDetails();
//        pasapatee.updatePrice(-1990000);
//        System.out.println(pasapatee.getDetails());
        Book blank = new Book();
        System.out.println(blank.getDetails());
        double[] discounts = {-20, 0, 0.5, 25.00, 50, 100.00, 150};
        for (double d : discounts) {

            Book hp1Book = new Book("Atomic", "Adam ", 279.00);
            System.out.println(hp1Book.getDetails());
            System.out.println("Testing discount: " + d);
            hp1Book.applyDiscount(d);
            hp1Book.updatePrice(320.00);
            System.out.println(hp1Book.getDetails());
        }
        Book unknownBook = new Book();
        System.out.println(unknownBook.getDetails());
    }
}

