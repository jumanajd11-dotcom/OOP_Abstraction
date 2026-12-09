public class Book extends Product{

    private String author;

    public Book(){

    }

    @Override
    public double getDiscount() {
        double dicount =0.0;
        if(getPrice()>=100) {
             dicount =getPrice()*0.50;
        }
        return dicount;
    }

    public Book(String name, double price,String author){
        super(name, price);
        this.author=author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

}
