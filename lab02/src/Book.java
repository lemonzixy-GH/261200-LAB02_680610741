//680610741 ชญานนท์ พงษ์กลาง
public class Book {
    String title;
    String author;
    double price;

    public Book() {
        this("MaiRoo Title", "MaiRoo Author", 0.0);
    }

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        if (price > 0)
            this.price = price;
        else
            this.price = 100.0;
    }

    public String getDetails() {
        return "title: " + this.title + "\nauthor: " + this.author + "\nprice: " + this.price;
    }

    public void updatePrice(double newPrice) {
        if (newPrice > 0)
            this.price = newPrice;
    }

    public void bookDiscount(double discount) {
        if (discount > 0 && discount <= 100)
            this.price = this.price * (1.0 - (discount / 100.0));

    }

}
