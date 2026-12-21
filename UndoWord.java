import java.util.Scanner;
class UndoWord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a sentence:");
        String s = sc.nextLine();
        int pos = s.lastIndexOf(" ");
        if (pos != -1) {
            s = s.substring(0, pos);
        } else {
            s = "";
        }
        System.out.println("After removing last word:");
        System.out.println(s);
        sc.close();
    }
}