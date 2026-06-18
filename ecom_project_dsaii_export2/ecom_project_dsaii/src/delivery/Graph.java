package delivery;

public class Graph 
{

    private int vertices;

    private Node[] adj;
       class Node
      {

        int data;

        Node next;

        public Node(int data)
        {

            this.data=data;
        }
    }


    public Graph(int vertices)
    {
        this.vertices=vertices;
        adj=new Node[vertices];
    }
    public Node[] getAdj(){

        return adj;
    }

    public int getVertices(){

        return vertices;
    }

    public void addEdge(int source,int destination)
    {
            Node newNode= new Node(destination);
            newNode.next=adj[source];
            adj[source]=newNode;
            newNode=new Node(source);
            newNode.next=adj[destination];
            adj[destination]=newNode;
    }


    public void display()
    {
        for(int i=0;i<vertices;i++)
        {
          System.out.print(i+" -> ");
          Node temp=adj[i];
          while(temp!=null)
          {
          System.out.print(temp.data+" ");
          temp=temp.next;
          }
            System.out.println();
        }
    }
    public void display(String cities[]){

        System.out.println(
        "\n===== Delivery Network =====");


        for(int i=0;i<vertices;i++){


            Node temp=adj[i];


            while(temp!=null){


                System.out.println(
                cities[i]+" -> "+
                cities[temp.data]);


                temp=temp.next;
            }
        }
    }

}