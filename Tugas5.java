import java.util.*;
public class Tugas5 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("masukkan kata: ");
        String kata = input.nextLine();
        System.out.println("huruf apa?");
        char hrf = input.next().charAt(0);

        hitung(kata, hrf);

    }
    public static int hitung(String str, char a) {

        int jumlah = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == a) {
                jumlah++;
            }
        }
        System.out.println("Banyak huruf " + a + " di kata " + str + " adalah sebanyak " + jumlah + " huruf");
        return jumlah;
    }
}
