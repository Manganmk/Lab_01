import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Scanner;

public class PersonGenerator {

    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        ArrayList<Person> people = new ArrayList<>();
        boolean moreData = true;
        while (moreData)
        {
            String id = SafeInput.getNonZeroLenString(in, "Please enter ID");
            String firstName = SafeInput.getNonZeroLenString(in, "Please enter your first name");
            String lastName = SafeInput.getNonZeroLenString(in, "Please enter your last name");
            String title = SafeInput.getNonZeroLenString(in, "Please enter your title");
            int YOB = SafeInput.getRangedInt(in, "Please enter your year of birth", Person.MIN_YOB, Person.MAX_YOB);
            Person person = new Person(id, firstName, lastName, title, YOB);
            people.add(person);
            System.out.println("Added: " + person.formalName());

            moreData = SafeInput.getYNConfirm(in, "Do you want to enter another person?");
        }
        String fileName = SafeInput.getNonZeroLenString(in, "Please enter your file name");
        Path file = Path.of(fileName);

        try (BufferedWriter writer = Files.newBufferedWriter(file))
        {
            for ( Person person : people )
            {
                writer.write(person.toCSV());
                writer.newLine();
            }
            System.out.println("Saved " + people.size() + " records to"+file.toAbsolutePath());
        }
        catch (IOException e)
        {
            System.out.println("Something went wrong:" + e.getMessage());
        }

    }

}
