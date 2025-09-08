public class BookPBO {

    private String title;
    private int year;
    private double price;

    public BookPBO(String title, int year, double price) {
        this.title = title;
        this.year = year;
        this.price = price;
    }

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }

    public double getPrice() {
        return price;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setPrice(double price) {
        this.price = price;
    }


    public void print() {
        System.out.println("Title : " + title);
        System.out.println("Year  : " + year);
        System.out.println("Price : Rp" + price);
    }
}
