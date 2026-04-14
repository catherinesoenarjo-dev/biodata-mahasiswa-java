import java.util.Scanner;

public class Biodata {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Siapa nama Anda?: ");
        String nama = s.nextLine();
        System.out.print("Berapa Umur Anda?: ");
        int umur = s.nextInt();
        System.out.print("Angkatan Berapa?: ");
        int akt = s.nextInt();
        s.nextLine();
        System.out.print("Program Studi?: ");
        String prodi = s.nextLine();

        System.out.println("\n=== Biodata Mahasiswa ===");
        System.out.println("Nama: " + nama);
        System.out.println("Umur: " + umur);
        System.out.println("Program Studi: " + prodi);
        System.out.println("Angkatan: " + akt);

        if (umur >= 18) {
            System.out.println("Kategori: Dewasa");
        } else {
            System.out.println("Kategori: Muda");
        }

        if (umur > 22 && akt > 2025) {
            System.out.println("Status Akademik: Mahasiswa in danger");
        } else if (umur <= 22 && akt <= 2025) {
            System.out.println("Status Akademik: Mahasiswa aman");
        } else {
            System.out.println("Status Akademik: Lainnya");
        }
        
        s.close();
}
}
