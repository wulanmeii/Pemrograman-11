import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class CSVWriter {
    public static void main(String[] args) {
        String csvFile = "new_students.csv";
        String[] data = {
            "NIM,NAMA,UMUR,PRODI",
            "01,Andri,21,TI",
            "02,Bebeb,22,TI",
            "03,Cica,21,TE",
            "04,Dedi,22,TE"
        };

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(csvFile))) {
            for (String line : data) {
                bw.write(line);
                bw.newLine();
            }
            System.out.println("Data berhasil ditulis ke file: " + csvFile);
        } catch (IOException e) {
        }
    }
}
