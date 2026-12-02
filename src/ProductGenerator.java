import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Scanner;

public class ProductGenerator
{

    public static void main(String[] args)
        {
            Scanner in = new Scanner(System.in);
            ArrayList<Product> products = new ArrayList<>();
            boolean moreData = true;
            while (moreData)
            {
                String ID = SafeInput.getNonZeroLenString(in, "Please enter ID");
                String Name = SafeInput.getNonZeroLenString(in, "Please enter Product name");
                String Description = SafeInput.getNonZeroLenString(in, "Please enter your description");
                double Cost = SafeInput.getRangedDouble(in, "Enter the cost", 0.0, 10000.0);
                Product product = new Product(ID, Name, Description, Cost);
                products.add(product);
                System.out.println("Added: " + product.getName());

                moreData = SafeInput.getYNConfirm(in, "Do you want to enter another product?");
            }
            String fileName = SafeInput.getNonZeroLenString(in, "Please enter your file name");
            Path file = Path.of(fileName.trim());

            try (BufferedWriter writer = Files.newBufferedWriter(file))
            {
                for ( Product product : products )
                {
                    writer.write(product.toCSV());
                    writer.newLine();
                }
                System.out.println("Saved " + products.size() + " records to"+file.toAbsolutePath());
            }
            catch (IOException e)
            {
                System.out.println("Something went wrong:" + e.getMessage());
            }

        }

    }


