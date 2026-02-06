import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("text123.txt"));

            writer.write("შიგან ასე გავერივე, გნოლის ჯოგსა ვითა ქორი,");
            writer.newLine();

            writer.write("კაცი კაცსა შემოვტყორცი, ცხენ-კაცისა დავდგი გორი;");
            writer.newLine();

            writer.write("კაცი, ჩემგან განატყორცი ბრუნავს ვითა ტანაჯორი,");
            writer.newLine();

            writer.write("ერთობ სრულად ამოვწყვიდე წინა კერძო რაზმი ორი");
            writer.newLine();

            writer.close();

            System.out.println("ფაილი წარმატებით შეიქმნა");

        } catch (IOException e) {
            System.out.println("შეცდომა: " + e.getMessage());
        }

        int wordCount = 0;

        try {
            BufferedReader reader = new BufferedReader(new FileReader("text123.txt"));

            String line;

            while ((line = reader.readLine()) != null) {

                String[] words = line.split(" ");

                wordCount += words.length;
            }

            reader.close();

            System.out.println("სიტყვების რაოდენობა: " + wordCount);

        } catch (IOException e) {
            System.out.println("შეცდომა: " + e.getMessage());
        }

        Scanner scanner = new Scanner(System.in);

        System.out.print("შეიყვანეთ სიტყვა: ");
        String searchWord = scanner.nextLine();

        boolean found = false;

        try {
            BufferedReader reader = new BufferedReader(new FileReader("text123.txt"));

            String line;

            while ((line = reader.readLine()) != null) {

                if (line.contains(searchWord)) {
                    found = true;
                    break;
                }
            }

            reader.close();

            if (found) {
                System.out.println("სიტყვა მოიძებნა");
            } else {
                System.out.println("სიტყვა ვერ მოიძებნა");
            }

        } catch (IOException e) {
            System.out.println("შეცდომა: " + e.getMessage());
        }

        String text = "Assure polite his real and other figures though.\n"
                + "Day age advantages and sufficient eating expression traveling.\n"
                + "Of on am father by agreed supply rather either.\n"
                + "Own handsome delicate property mistresses her end appetite.\n"
                + "Mean are sons too sold nor said.\n"
                + "Son share three men power by you.\n"
                + "Now merits wonder effect garret own.";

        try {

            BufferedWriter writer = new BufferedWriter(new FileWriter("text.txt"));

            writer.write(text);

            writer.close();

            System.out.println("ტექსტი ჩაიწერა");

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        try {

            BufferedReader reader = new BufferedReader(new FileReader("text.txt"));
            BufferedWriter writer = new BufferedWriter(new FileWriter("text_upper.txt"));

            String line;

            while ((line = reader.readLine()) != null) {

                writer.write(line.toUpperCase());
                writer.newLine();
            }

            reader.close();
            writer.close();

            System.out.println("CAPITAL ფაილი შეიქმნა");

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        try {

            BufferedWriter writer = new BufferedWriter(new FileWriter("combined.txt"));

            writer.write("first file");
            writer.newLine();

            BufferedReader reader1 = new BufferedReader(new FileReader("file1.txt"));

            String line;

            while ((line = reader1.readLine()) != null) {
                writer.write(line);
                writer.newLine();
            }

            reader1.close();

            writer.newLine();

            writer.write("second file");
            writer.newLine();

            BufferedReader reader2 = new BufferedReader(new FileReader("file2.txt"));

            while ((line = reader2.readLine()) != null) {
                writer.write(line);
                writer.newLine();
            }

            reader2.close();
            writer.close();

            System.out.println("ფაილები გაერთიანდა");

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}