package inventory.storage;
import java.io.*;

import orders.*;

public class OrderStorage {


    public static void saveOrder(Order order){

        try{

            FileWriter writer =
                    new FileWriter(
                    "src/data/orders.txt",
                    true);


            writer.write(
                    order.getOrderId()+"|"+
                    order.getCustomerName()+"\n");


            writer.close();

        }

        catch(IOException e){

            System.out.println("Order Save Error");
        }
    }



    public static void loadOrders(B_plusTree tree){

        try{

            BufferedReader reader =
                    new BufferedReader(
                    new FileReader(
                    "src/data/orders.txt"));


            String line;


            while((line=reader.readLine())!=null){


                String data[]=line.split("\\|");


                Order order =
                new Order(
                Integer.parseInt(data[0]),
                data[1]);


                tree.insert(order);
            }


            reader.close();

        }

        catch(IOException e){

            System.out.println("Order Load Error");
        }
    }
}