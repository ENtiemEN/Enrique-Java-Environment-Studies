package BroCode.j01_fundamentals;

public class StringMethods {
    public static void main(String[] args){
        String name = "enrique Julca Delgado";

        System.out.println(name.length());
        System.out.println(name.toUpperCase().charAt(0));
        System.out.println(name.indexOf("J")); // Case Sensitive
        System.out.println(name.lastIndexOf("l")); // last appearance

        System.out.println(name.toLowerCase());

        String string = "  Diana  Alva     ";
        string = string.trim();

        System.out.println(string.trim());

        System.out.println(string.replace("a","o"));

    }
}
