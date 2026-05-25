import java.io.*;
import java .util.Vector;

public class helloworld {
    public static void main(String[] args) {
        System.out.println("hello world");

        Vector <Character> lettere = new Vector();
            lettere.add('f');
            lettere.add('a');
            lettere.add('n');
            lettere.add('z');
            lettere.add('o');
            lettere.add('n');
            lettere.add('e');
        for (Character lettera : lettere) {
            System.out.println(lettera);
        }
    }
}
