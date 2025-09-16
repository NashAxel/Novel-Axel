public class Novel {
    //Properti
    private int ISBN;
    private String title;
    private String author;
    private double price;
    private String genre;

    //Konstruktor
    public Novel(int ISBN, String title, String author, double price, String genre) {
        this.ISBN = ISBN;
        this.title = title;
        this.author = author;
        this.price = price;
        this.genre = genre;
    }

    //getter dan setter
    public int getISBN() {
        return ISBN;
    }
    public void setISBN(int ISBN) {
        this.ISBN = ISBN;
    }
    public String getauthor(){
        return author;
    }
    public void setauthor(String author){
        this.author = author;
    }
    public String gettitle(){
        return title;
    }
    public void settitle(String title){
        this.title = title;
    }
    public double getprice(){
        return price;
    }
    public void setprice(double price){
        this.price = price;
    }
    public String getgenre(){
        return genre;
    }
    public void setgenre(String genre){
        this.genre = genre;
    }

    //Metode untuk menampilkan informasi data
    public void displayInfo() {
        System.out.println("ISBN: " + ISBN);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: Rp" + price);
        System.out.println("Genre: " + genre);
    }
}
