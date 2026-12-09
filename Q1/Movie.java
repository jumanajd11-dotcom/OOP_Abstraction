public class Movie extends Product {

    private String director;

    public Movie(){

    }

    @Override
    public double getDiscount() {
        double dicount =0.0;
        if(getPrice()<=100) {
            dicount =getPrice()*0.25;
        }
        return dicount;
    }

    public Movie(String name, double price, String director){
        super(name, price);
        this.director=director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getDirector() {
        return director;
    }
}
