
class Document implements Cloneable {
    private String title;
    private String content;
    private String author;

    public Document(String title, String content, String author) {
        this.title = title;
        this.content = content;
        this.author = author;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setContent(String content) {
        this.content = content;
    }

    @Override
    public Document clone() {
        try {

            return (Document) super.clone();

        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public void display() {
        System.out.println("Title: " + this.title);
        System.out.println("Content: " + this.content);
        System.out.println("Author: " + this.author);
    }

}

public class Main {
    public static void main(String[] args) {

        Document document = new Document("Java Design Patterns", "Learning creational patterns.", "Hamza");

        Document cloned = document.clone();

        cloned.setTitle("Spring Boot Design Patterns");
        cloned.setContent("Learning design patterns in Spring Boot.");

        System.out.println("Original Document");
        document.display();
        System.out.println("\n------------------------\n");

        System.out.println("Cloned Document");
        cloned.display();
    }
}
