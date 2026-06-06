import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class CSVWriterScanner {
    public static void main(String[] args) {
        String csvFile = "new_students.csv";
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("=== Program Input Data Mahasiswa ===");
            System.out.print("Masukkan jumlah mahasiswa yang akan diinput: ");
            int jumlah = Integer.parseInt(scanner.nextLine());
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(csvFile))) {
                bw.write("NIM,NAMA,UMUR,PRODI");
                bw.newLine();
                
                for (int i = 1; i <= jumlah; i++) {
                    System.out.println("\n--- Mahasiswa ke-" + i + " ---");
                    System.out.print("NIM    : ");
                    String nim = scanner.nextLine();
                    System.out.print("Nama   : ");
                    String nama = scanner.nextLine();
                    System.out.print("Umur   : ");
                    String umur = scanner.nextLine();
                    System.out.print("Prodi  : ");
                    String prodi = scanner.nextLine();
                    
                    String baris = nim + "," + nama + "," + umur + "," + prodi;
                    bw.write(baris);
                    bw.newLine();
                }
                
                System.out.println("\nData berhasil disimpan ke file: " + csvFile);
            } catch (IOException e) {
            }
        }
    }
}
