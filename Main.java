package Exercise;

import java.util.HashSet;
import java.util.Scanner;
import java.util.logging.SocketHandler;

//abccdfeg
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String word = input.nextLine();
        hesable(word);
    }

    public static void hesable(String word) {
        HashSet set = new HashSet();
        int current = 0;
        int max = 0;
        for (int i = 0; i < word.length(); i++) {
            if(set.contains(word.charAt(i))){
                if (current > max) {
                    max = current;
                }
                current = 0;
            }
            set.add(word.charAt(i));
            current++;
            if (current > max) {
                max = current;
            }
        }
        System.out.println("Sayi : " + max);
    }
}
