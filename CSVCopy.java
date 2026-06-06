import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class CSVCopy {
    public static void main(String[] args) {
        String sourceFile = "students.csv";
        String targetFile = "students_copy.csv";
        int jumlahBaris = 0;

        try (
            BufferedReader br = new BufferedReader(new FileReader(sourceFile));
            BufferedWriter bw = new BufferedWriter(new FileWriter(targetFile))
        ) {
            String line;
            while ((line = br.readLine()) != null) {
                bw.write(line);
                bw.newLine();
                jumlahBaris++;
            }
            System.out.println("Penyalinan berhasil!");
            System.out.println("File sumber : " + sourceFile);
            System.out.println("File tujuan : " + targetFile);
            System.out.println("Total baris disalin: " + jumlahBaris + " baris");
        } catch (IOException e) {
        }
    }
}
