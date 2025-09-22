public class StringReverser {

    public static void main(String[] args) {
        String name = "Hello world ";
        System.out.println(reverseName(name, name.length() - 1));
    }

    public static String reverseName(String name, int index) {

        if (index < 0) {
            return "";
        } else {
            return name.charAt(index) + reverseName(name, index - 1);

        }

    }
}

