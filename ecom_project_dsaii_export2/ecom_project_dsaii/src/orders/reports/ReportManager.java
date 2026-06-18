package orders.reports;

import catelog.BST;
import inventory.AVLTree;
import orders.B_plusTree;
import delivery.Graph;

public class ReportManager {

    public void productReport(BST catalog) {

        System.out.println("\n===== Product Report =====");

        catalog.inorder();
    }

    public void inventoryReport(AVLTree inventory) {

        System.out.println("\n===== Inventory Report =====");

        inventory.inorder();
    }

    public void deliveryReport(Graph graph) {

        System.out.println("\n===== Delivery Network Report =====");

        graph.display();
    }

    public void orderReport(B_plusTree orders) {

        System.out.println("\n===== Order Report =====");

        orders.display();
    }
}