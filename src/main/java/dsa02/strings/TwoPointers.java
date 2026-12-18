package dsa02.strings;

public class TwoPointers {
    public static String reverse(String text) {
        char[] characters = text.toCharArray();
        int left = 0;
        int right = characters.length - 1;
        while (left < right) {
            char temporary = characters[left];
            characters[left++] = characters[right];
            characters[right--] = temporary;
        }
        return new String(characters);
    }

    public static void main(String[] args) {
        System.out.println(reverse("pattern")); // nrettap
    }
}
