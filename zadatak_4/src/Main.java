import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Unesite putanju do izvorne datoteke.");
        String putanja_original = scanner.nextLine();
        File original_datoteka = new File(putanja_original);

        if (!original_datoteka.exists()) {
            System.out.println("Datoteka ne postoji.");
            scanner.close();
            return;
        }
        if (!original_datoteka.canRead()) {
            System.out.println("Datoteku nije moguće pročitati.");
            scanner.close();
            return;
        }
        String putanja_copy;
        File copy_datoteka;

        while (true) {

            System.out.println("Unesite putanju do destinacijske datoteke.");
            putanja_copy = scanner.nextLine();
            copy_datoteka = new File(putanja_copy);

            if (copy_datoteka.exists()) {
                System.out.println("Datoteka već postoji. Želite li je prepisati (D/N)?");
                String odabir = scanner.nextLine();

                if (odabir.equalsIgnoreCase("D")) {
                    break;

                } else {
                    System.out.println("Odaberi drugo ime datoteke.");

                }
            } else {
                break;
            }
        }
        try (FileInputStream fis = new FileInputStream(putanja_original);
             FileOutputStream fos = new FileOutputStream(putanja_copy)) {
            int byte_read;
            while ((byte_read = fis.read()) != -1) {
                fos.write(byte_read);
            }
            System.out.println("Kopiranje završeno");
        } catch (IOException e) {
            System.out.println("Došlo je do greške: " + e.getMessage());
            scanner.close();
            return;

        }
        System.out.println("Želite li izbrisati kopiju datoteke (D/N)?");
        String brisanje = scanner.nextLine();

        if (brisanje.equalsIgnoreCase("D")) {
            if (copy_datoteka.exists()) {
                if (copy_datoteka.delete()) {
                    System.out.println("Kopija uspješno izbrisana");
                } else {
                    System.out.println("Ne mogu obrisati datoteku");
                }
            } else {
                System.out.println("Datoteka ne postoji");
            }
        }
        scanner.close();
    }
}