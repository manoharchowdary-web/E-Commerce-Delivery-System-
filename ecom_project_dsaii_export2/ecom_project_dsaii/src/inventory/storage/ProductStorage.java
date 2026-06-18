package inventory.storage;
import java.io.*;
import catelog.*;

public class ProductStorage {


    public static void saveProduct(Product product){

        try{

            FileWriter writer =
                    new FileWriter(
                    "src/data/products.txt",true);

            writer.write(
                    product.getProductId()+"|"+
                    product.getProductName()+"|"+
                    product.getPrice()+"\n");

            writer.close();

        }

        catch(IOException e){

            System.out.println("Product Save Error");
        }
    }


    public static void loadProducts(BST catalog){

        try{

            BufferedReader reader =
                    new BufferedReader(
                    new FileReader(
                    "src/data/products.txt"));

            String line;


            while((line=reader.readLine())!=null){

                String data[]=line.split("\\|");


                Product product =
                        new Product(
                        Integer.parseInt(data[0]),
                        data[1],
                        Double.parseDouble(data[2]));


                catalog.insert(product);
            }


            reader.close();

        }

        catch(IOException e){

            System.out.println("Product Load Error");
        }
    }
}