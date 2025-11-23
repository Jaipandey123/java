public class Book{
private String title;
private String author;
private String Isavailable;
public String getTitle() {
    return title;
}
public void setTitle(String title) {
   System.out.println("Title of the book: " + title);
    this.title = title;
}
public String getAuthor() {
    return author;
}
public void setAuthor(String author) {
    System.out.println("Author of the book: " + author);
    this.author = author;
}
public String getIsavailable() {
    return Isavailable;
}
public void setIsavailable(String isavailable) {
    System.out.println("isavailable" + isavailable);
    this.Isavailable = isavailable;
}

}
class PrintDetails{
public static void main(String[] args) {
    Book s=new Book();
    s.setTitle("Atomic Habits");
    s.getTitle();
    s.setAuthor("Jai");
    s.getAuthor();
    s.setIsavailable("yes");
}
}

