package BaiGioi2;

class Book {
    // Thuộc tính (public)
    public String title;
    public String author;
    public double price;

    // Phương thức (public)
    public void printInfo() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
    }
}
