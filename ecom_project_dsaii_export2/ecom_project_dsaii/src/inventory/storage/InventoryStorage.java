package inventory.storage;

import java.io.*;
import inventory.AVLTree;

public class InventoryStorage {

    public static void saveInventory(int id, int quantity) {

        try {

            FileWriter writer =
                    new FileWriter(
                            "src/data/inventory.txt",
                            true);

            writer.write(
                    id + "|" +
                    quantity + "\n");

            writer.close();

        } catch (IOException e) {

            System.out.println("Inventory Save Error: " + e.getMessage());
        }
    }

    public static void loadInventory(AVLTree inventory) {

        try {

            BufferedReader reader =
                    new BufferedReader(
                            new FileReader(
                                    "src/data/inventory.txt"));

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|");

                if (data.length < 2)
                    continue;

                int id =
                        Integer.parseInt(data[0]);

                int quantity =
                        Integer.parseInt(data[1]);

                inventory.insert(
                        id,
                        quantity);
            }

            reader.close();

        } catch (IOException e) {

            System.out.println("Inventory Load Error: " + e.getMessage());
        }
    }
}