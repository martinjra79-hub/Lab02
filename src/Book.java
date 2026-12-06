//680610749 Taichak Chaiprakarn
public class Book {
    String title ;
    String author ;
    Double price ;

    public Book() {
        this("Unknown title","Unknown author", 0.0 );
    }

    public Book(String title, String author, Double price) {
        this.title = title;
        this.author = author;
        if(price > 0)
            this.price =  price;
        else
            this.price = price;
    }
    public String getDetails() {
        return("Title: " + this.title + "\n" +
                "Author: "+ this.author + "\n" +
                "Price: "+ this.price + "\n");
    }
    public void updatePrice(double newPrice) {
        if(newPrice > 0)
            this.price = newPrice;
    }
    public void applyDiscount(double discountPercent) {
        if (discountPercent <= 0.00 || discountPercent >= 100.00) {
            System.out.println("Invalid discount: " + discountPercent
                    + "% (must be greater than 0 and less than 100). Price not updated.");
        } else {
            this.price = this.price * (1 - discountPercent / 100.0);
            System.out.println("Applied " + discountPercent + "% discount. New price: " + this.price);
        }
    }
}
