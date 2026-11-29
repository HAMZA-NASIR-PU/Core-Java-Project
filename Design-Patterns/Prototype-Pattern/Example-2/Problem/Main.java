// Concept of Deep Copy and Shallow Copy.
// This code is doing shallow copy.

class Author {
    String name;

    public Author(String name) {
        this.name = name;
    }

}

class Document implements Cloneable {
    String title;
    Author author;

    public Document(String title, Author author) {
        this.title = title;
        this.author = author;
    }

    @Override
    public Document clone() {
        try {

            return (Document) super.clone();

        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

}

public class Main {

    public static void main(String[] args) {

        Document document = new Document("Java Design Patterns", new Author("Hamza"));

        Document cloned = document.clone();

        cloned.author.name = "Ali";

        System.out.println("Original: " + document.author.name);
        System.out.println("Cloned: " + cloned.author.name);

    }

}
