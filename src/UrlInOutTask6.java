import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;

public class UrlInOutTask6 {
    public static void main(String[] args) throws IOException {

        // URL from your PDF
        URL url = new URL("https://ewib.nbp.pl/plewibnra?dokNazwa=plewibnra.txt");

        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Enter the first three digits of bank account:");
        String accountNumber = bufferedReader.readLine().trim();

        try (BufferedReader br = new BufferedReader(new InputStreamReader(url.openStream()))) {

            String line;
            boolean found = false;

            System.out.println("Reading data from file:");

            while ((line = br.readLine()) != null) {

                // Example line format:
                // 101 NARODOWY BANK POLSKI
                // 102 PKO BP
                // etc.

                String[] words = line.split("\\s+", 2);

                if (words.length < 2) continue;

                String bankNumber = words[0].trim();
                String bankName = words[1].trim();

                if (bankNumber.equals(accountNumber)) {
                    System.out.println("Bank number: " + bankNumber);
                    System.out.println("Your bank name is: " + bankName);
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Bank not found for digits: " + accountNumber);
            }

        } catch (IOException e) {
            System.out.println("Data loading error");
        }
    }
}

