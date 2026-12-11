package codingChallange.com;
//public class Main {
//    public static void main(String[] args) {
//
//        String str = "My Name Is Jagannath";
//
//        String[] words = str.split(" ");
//
//        for (int i = words.length - 1; i >= 0; i--) {
//
//            String word = words[i];
//
//            for (int j = 0; j < word.length(); j += 2) {
//
//                System.out.print(word.charAt(j));
//
//                if (j + 2 < word.length()) {
//                    System.out.print("_");
//                }
//            }
//
//            System.out.print(" ");
//        }
//    }
//}

public class Main {
    public static void main(String[] args) {

        String input = "My Name Is Jagannath";

        String[] words = input.split(" ");

        for (int i = words.length - 1; i >= 0; i--) {

            String word = words[i];

            for (int j = 0; j < word.length(); j += 2) {

                System.out.print(word.charAt(j));

                if (j < word.length() - 1) {
                    System.out.print("_");
                }
            }

            if (i != 0) {
                System.out.print(" ");
            }
        }
    }
}