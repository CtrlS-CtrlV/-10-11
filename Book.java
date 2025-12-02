public class Book {
    private int id;
    private String title;
    private String category;
    private double price;

    public Book(int id, String title, String category, double price) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.price = price;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return String.format("Book{id=%d, category='%s', price=%.2f}", id, category, price);
    }
}
