
// Concept of Deep Copy and Shallow Copy.
// Deep copy of mutable elements in a collection.
import java.util.*;
import java.util.stream.Collectors;

class Attachment implements Cloneable {
    String fileName;

    public Attachment(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public Attachment clone() {
        try {
            return (Attachment) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

}

class Document implements Cloneable {
    String title;
    List<Attachment> attachments;

    public Document(String title, List<Attachment> attachments) {
        this.title = title;
        this.attachments = new ArrayList<>(attachments);
    }

    @Override
    public Document clone() {
        try {
            Document cloned = (Document) super.clone();
            

            // First way:
            
            cloned.attachments = new ArrayList<>();
            
            for (Attachment attachment : this.attachments) {
                cloned.attachments.add(attachment.clone());
            }

            // --------------------------------------------------

            // Second way: Using stream API

            // cloned.attachments = this.attachments.stream()
            //         .map(attachment -> new Attachment(attachment.fileName))
            //         .collect(Collectors.toList());
            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

}

public class Main {

    public static void main(String[] args) {

        Document document = new Document("Java Guide",
                new ArrayList<>(
                        List.of(new Attachment("java.pdf"), new Attachment("spring.pdf"))));

        Document cloned = document.clone();

        cloned.attachments.get(0).fileName = "updated.pdf";

        System.out.println("Original: " + document.attachments.get(0).fileName);
        System.out.println("Cloned: " + cloned.attachments.get(0).fileName);

    }

}
