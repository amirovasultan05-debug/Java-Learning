import java.util.Arrays;

public class Strings {
    public static void main(String[] args) {

        String text = "programming";

        // Basic String Operations
        System.out.println(text);
        System.out.println(text.length());
        System.out.println(text.substring(2, 5));
        System.out.println(text.substring(3));
        System.out.println(text.toString());

        // String Comparison
        System.out.println(text.equals("programming"));
        System.out.println(text.equals("Programming"));
        System.out.println(text.equalsIgnoreCase("Programming"));
        System.out.println("a".compareTo("A"));
        System.out.println("a".compareToIgnoreCase("A"));

        // Changing Case
        System.out.println(text.toLowerCase());
        System.out.println(text.toUpperCase());

        // Checking Empty and Blank Strings
        System.out.println("".isEmpty());
        System.out.println("".isBlank());
        System.out.println("  ".isEmpty());
        System.out.println("  ".isBlank());

        // Replacing and Removing Spaces
        System.out.println(text.replace('m', 'k'));
        System.out.println(text.replace("m", "k"));
        System.out.println("  programming   ".trim());

        // Accessing Characters
        System.out.println(text.charAt(text.length() - 1));
        System.out.println(Arrays.toString(text.toCharArray()));

        // Concatenation
        System.out.println(text.concat(" class")); // Same as: text + " class"

        // Checking Prefix and Suffix
        System.out.println(text.startsWith("b"));
        System.out.println(text.startsWith("p"));
        System.out.println(text.endsWith("g"));
        System.out.println(text.endsWith("t"));

        // Searching in Strings
        System.out.println(text.contains("r"));
        System.out.println(text.indexOf("m"));
        System.out.println(text.lastIndexOf("m"));
        System.out.println("helloworld".indexOf("l"));
        System.out.println("helloworld".lastIndexOf("l"));
        System.out.println("helloworld".indexOf("l", "helloworld".indexOf("l") + 1));
    }
}
