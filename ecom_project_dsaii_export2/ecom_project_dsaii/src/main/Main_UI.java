package main;

import java.util.Scanner;

import catelog.*;
import inventory.*;
import delivery.*;
import orders.*;
import inventory.storage.*;
import orders.reports.*;
import sorting.Sortmanager;


public class Main_UI {

	public static int getCityIndex(
			String city,String cities[]){

			    for(int i=0;i<cities.length;i++){

			        if(cities[i].equalsIgnoreCase(city))

			            return i;
			    }

			    return -1;
			}
	
public static void main(String[] args){

Scanner sc=new Scanner(System.in);

BST catalog=new BST();

ProductStorage.loadProducts(catalog);


AVLTree inventory=new AVLTree();

InventoryStorage.loadInventory(inventory);


B_plusTree orders=new B_plusTree();

OrderStorage.loadOrders(orders);


ReportManager report=
        new ReportManager();


Sortmanager sorter=
        new Sortmanager();



Graph cityNetwork=
        new Graph(10);


String cities[]={
"Hyderabad",
"Chennai",
"Bengaluru",
"Mumbai",
"Delhi",
"Agra",
"Cochin",
"Kolkata",
"Vizag",
"Vijaywada"
};



Kruskal mst=
        new Kruskal(10,15);



mst.addEdge(0,1,10);
mst.addEdge(0,2,6);
mst.addEdge(0,9,7);
mst.addEdge(1,6,9);
mst.addEdge(2,3,5);
mst.addEdge(3,4,8);
mst.addEdge(4,5,4);
mst.addEdge(4,7,11);
mst.addEdge(7,8,12);
mst.addEdge(8,9,3);
mst.addEdge(2,6,13);
mst.addEdge(3,7,14);
mst.addEdge(5,7,15);
mst.addEdge(1,9,10);
mst.addEdge(2,8,9);



cityNetwork.addEdge(0,1);
cityNetwork.addEdge(0,2);
cityNetwork.addEdge(0,9);
cityNetwork.addEdge(1,6);
cityNetwork.addEdge(1,9);
cityNetwork.addEdge(2,3);
cityNetwork.addEdge(2,6);
cityNetwork.addEdge(2,8);
cityNetwork.addEdge(3,4);
cityNetwork.addEdge(3,7);
cityNetwork.addEdge(4,5);
cityNetwork.addEdge(4,7);
cityNetwork.addEdge(5,7);
cityNetwork.addEdge(7,8);
cityNetwork.addEdge(8,9);



BFS bfs=
        new BFS(cityNetwork);


DFS dfs=
        new DFS(cityNetwork);



int choice;


do{


System.out.println("\n===== E-Commerce Delivery & Warehouse Optimization System =====");

System.out.println("1. Product Catalog");
System.out.println("2. Inventory Management");
System.out.println("3. Delivery Network");
System.out.println("4. Order Management");
System.out.println("5. Reports");
System.out.println("6. Sorting");
System.out.println("7. Exit");


System.out.print("Enter Choice: ");

choice=sc.nextInt();



switch(choice){



case 1:

int productChoice;


do{


System.out.println("\n===== Product Catalog =====");

System.out.println("1. Show Products");
System.out.println("2. Add Product");
System.out.println("3. Search Product");
System.out.println("4. Back");


productChoice=sc.nextInt();



switch(productChoice){


case 1:

System.out.println("1. Inorder");
System.out.println("2. Preorder");
System.out.println("3. Postorder");


int t=sc.nextInt();


if(t==1)
catalog.inorder();

else if(t==2)
catalog.preorder();

else if(t==3)
catalog.postorder();

break;



case 2:


System.out.print("Enter Product ID: ");

int id=sc.nextInt();

sc.nextLine();


System.out.print("Enter Product Name: ");

String name=sc.nextLine();


System.out.print("Enter Product Price: ");

double price=sc.nextDouble();



Product p=
new Product(id,name,price);



catalog.insert(p);

ProductStorage.saveProduct(p);


System.out.println("Product Added Successfully!");

break;



case 3:


System.out.print("Enter Product ID: ");

int search=sc.nextInt();


Product found=
catalog.search(search);



if(found!=null)
System.out.println(found);

else
System.out.println("Product Not Found");


break;



}


}while(productChoice!=4);


break;



case 2:


int invChoice;


do{


System.out.println("\n===== Inventory =====");

System.out.println("1. Add Stock");
System.out.println("2. View Inventory");
System.out.println("3. Back");


invChoice=sc.nextInt();



switch(invChoice){


case 1:


System.out.print("Enter Product ID: ");

int pid=sc.nextInt();


System.out.print("Enter Quantity: ");

int qty=sc.nextInt();


inventory.insert(pid,qty);


InventoryStorage.saveInventory(pid,qty);


System.out.println("Inventory Updated!");

break;



case 2:

inventory.inorder();

break;


}


}while(invChoice!=3);



break;



case 3:


int dChoice;


do{


System.out.println("\n===== Delivery Network =====");

System.out.println("1. Display Network");
System.out.println("2. BFS");
System.out.println("3. DFS");
System.out.println("4. Kruskal MST");
System.out.println("5. Back");


dChoice=sc.nextInt();



switch(dChoice){


case 1:

cityNetwork.display(cities);

break;


case 2:

sc.nextLine();

System.out.print("Start City: ");

String city=sc.nextLine();


int start=
getCityIndex(city,cities);


if(start==-1){

    System.out.println("City Not Found");

    break;
}


bfs.traverse(
start,
cities);

break;

case 3:

sc.nextLine();

System.out.print("Start City: ");

String city1=sc.nextLine();


int start1=
getCityIndex(city1,cities);


if(start1==-1){

    System.out.println("City Not Found");

    break;
}


dfs.traverse(
start1,
cities);

break;



case 4:

mst.generateMST(cities);

break;



}


}while(dChoice!=5);



break;



case 4:


int oChoice;


do{


System.out.println("\n===== Orders =====");

System.out.println("1. Add Order");
System.out.println("2. Search");
System.out.println("3. Range Search");
System.out.println("4. Display");
System.out.println("5. Back");


oChoice=sc.nextInt();



switch(oChoice){


case 1:

System.out.print("Order ID: ");

int oid=sc.nextInt();

sc.nextLine();


System.out.print("Customer: ");

String customer=sc.nextLine();


Order order=
new Order(oid,customer);


orders.insert(order);

OrderStorage.saveOrder(order);


break;



case 2:

System.out.print("Order ID: ");

System.out.println(
orders.search(sc.nextInt()));

break;



case 3:

System.out.print("Start: ");

int start=sc.nextInt();


System.out.print("End: ");

int end=sc.nextInt();


orders.rangeSearch(start,end);

break;



case 4:

orders.display();

break;



}


}while(oChoice!=5);


break;



case 5:


int rChoice;


do{


System.out.println("\n===== Reports =====");

System.out.println("1. Products");
System.out.println("2. Inventory");
System.out.println("3. Delivery");
System.out.println("4. Orders");
System.out.println("5. Back");


rChoice=sc.nextInt();



switch(rChoice){


case 1:
report.productReport(catalog);
break;


case 2:
report.inventoryReport(inventory);
break;


case 3:
report.deliveryReport(cityNetwork);
break;


case 4:
report.orderReport(orders);
break;


}


}while(rChoice!=5);


break;



case 6:


System.out.println("\n===== Sorting =====");

System.out.println("1. Merge Sort");
System.out.println("2. Quick Sort");
System.out.println("3. Heap Sort");


int s=sc.nextInt();


int size=catalog.countNodes();

Product arr[]=new Product[size];

catalog.storeProducts(arr,0);



if(s==1)
sorter.mergeSort(arr,0,size-1);

else if(s==2)
sorter.quickSort(arr,0,size-1);

else if(s==3)
sorter.heapSort(arr);



sorter.display(arr);


break;



case 7:

System.out.println("Exiting...");

break;



default:

System.out.println("Invalid Choice");


}


}while(choice!=7);



sc.close();

}

}