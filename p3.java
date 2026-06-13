public class p3 {
    public static void main(String[] args) {
        String sentence = "cat is cute but dog is hungry";

        String[] words = sentence.split(" ");

        for (int i = words.length - 1; i >= 0; i--) {
            System.out.print(words[i] + " ");
        }
    }
}