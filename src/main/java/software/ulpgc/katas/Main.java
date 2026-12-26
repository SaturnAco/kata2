package software.ulpgc.katas;

import java.nio.charset.StandardCharsets;

public class Main {
    static void main() {
        String s = "¡Viva España!";
        byte[] utf = s.getBytes();
        byte[] iso = s.getBytes(StandardCharsets.ISO_8859_1);

        System.out.println(new String(utf));
        System.out.println(new String(utf, StandardCharsets.ISO_8859_1));
        System.out.println(new String(iso));
        System.out.println(new String(iso, StandardCharsets.ISO_8859_1));
    }
}