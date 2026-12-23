import java.util.Map;
import java.util.HashMap;

final class CharacterStyle {
    private final String fontFamily;
    private final int fontSize;
    private final String color;

    public CharacterStyle(
        String fontFamily,
        int fontSize,
        String color
    ) {
        this.fontFamily = fontFamily;
        this.fontSize = fontSize;
        this.color = color;
    }

    public void displayStyle() {
        System.out.println("Font: " + this.fontFamily + 
                            ", Size: " + this.fontSize +
                            ", Color: " + this.color);
    }
}

class CharacterStyleFactory {
    private static final Map<String, CharacterStyle> styles = new HashMap<>();

    public static CharacterStyle getStyle(
        String fontFamily,
        int fontSize,
        String color
    ) {
        String key = fontFamily + "-" + fontSize + "-" + color;

        if (!styles.containsKey(key)) {
            System.out.println("Creating new style: " + key);
            styles.put(key, new CharacterStyle(fontFamily, fontSize, color));
        } else {
            System.out.println("Reusing existing style: " + key);
        }

        System.out.println("------------------------------------");

        return styles.get(key);
    }
}

class TextCharacter {

    private final char value;

    // Unique Properties (Extrinsic State)
    private final int x;
    private final int y;

    // Shared Properties (Intrinsic State)
    private final CharacterStyle style;

    public TextCharacter(
        char value,
        int x,
        int y,
        CharacterStyle style
    ) {
        this.value = value;
        this.x = x;
        this.y = y;
        this.style = style;
    }

    public void display() {
        System.out.println(
            "Character: " + this.value +
            ", Position: (" + this.x + ", " + this.y + ")"
        );

        this.style.displayStyle();
        System.out.println("------------------------------------");
    }

    public CharacterStyle getStyle() {
        return this.style;
    }

}

public class Main {
    public static void main(String[] args) {
        
        // Shared style 1
        CharacterStyle arialBlack = CharacterStyleFactory.getStyle("Arial", 12, "Black");

        // Shared style 2
        CharacterStyle timesRed =  CharacterStyleFactory.getStyle("Times New Roman", 14, "Red");

        // Create individual characters
        TextCharacter c1 = new TextCharacter('H', 10, 10, arialBlack);
        TextCharacter c2 = new TextCharacter('E', 20, 10, arialBlack);

        CharacterStyle arialBlack2 = CharacterStyleFactory.getStyle("Arial", 12, "Black");

        TextCharacter c3 = new TextCharacter('L', 30, 10, arialBlack2);
        TextCharacter c4 = new TextCharacter('L', 40, 10, arialBlack2);
        TextCharacter c5 = new TextCharacter('O', 50, 10, timesRed);

        c1.display();
        c2.display();
        c3.display();
        c4.display();
        c5.display();

        // Verify object sharing
        System.out.println("Are styles shared? " + (c1.getStyle() == c2.getStyle()));

        System.out.println("Are styles different? " + (c1.getStyle() != c5.getStyle()));

    }
}
