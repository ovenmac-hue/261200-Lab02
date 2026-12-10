//680610757 นายธรรศ เตชะทัศนสุนทร

public class Book {
    String title;
    String author;
    double price;

    public Book() {
        this("Unknow Title","Unknow author",0.0);
    }

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        if (price > 0){
            this.price = price;
        }
    }

    public String getDetails(){
        return "Title: " + this.title +
                "\nAuthor: "+this.author +
                "\nPrice: "+ this.price;
    }


    public void updatePrice(double newPrice) {
        if (newPrice < 0) {
            System.out.println("Please insert the new price more than zero");
        } else {
            this.price = newPrice;
        }
    }

    public void applyDiscount(double percentage) {
        if (percentage <= 0.00 || percentage >= 100.00) {
            System.out.println("Invalid discount: " + percentage +
                    "%. It must be greater than 0.00 and less than 100.00");
        } else {
            this.price = this.price - (this.price * percentage / 100);
            System.out.println("Discount applied: " + percentage +
                    "%. Updated price: " + this.price);
        }
    }
}


