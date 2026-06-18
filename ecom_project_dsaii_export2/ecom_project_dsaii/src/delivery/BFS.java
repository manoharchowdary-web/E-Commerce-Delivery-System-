package delivery;

class QueueNode{

           int data;
           QueueNode next;
           public QueueNode(int data)
           {
              this.data=data;
           }
        }


class Queue{

    QueueNode front,rear;


    public boolean isEmpty()
    {

        return front==null;
    }


    public void enqueue(int data)
    {
        QueueNode newNode = new QueueNode(data);
        if(rear==null)
        {
            front=rear=newNode;
            return;
        }
        rear.next=newNode;
        rear=newNode;
    }
    public int dequeue()
    {
        if(isEmpty())
        {
            return -1;
        }
        int value=front.data;
        front=front.next;
        if(front==null)
        {
            rear=null;
        }
        return value;
    }
}

public class BFS {

    private Graph graph;

    public BFS(Graph graph)
    {
        this.graph=graph;
    }

    public void traverse(int start,String[] cities){

        boolean[] visited = new boolean[graph.getVertices()];
        Queue queue = new Queue();

        visited[start]=true;
        queue.enqueue(start);

        while(!queue.isEmpty()){

            int current = queue.dequeue();

            System.out.println(current+" -> "+cities[current]);

            Graph.Node temp = graph.getAdj()[current];

            while(temp!=null){

                int neighbor = temp.data;

                if(!visited[neighbor]){

                    visited[neighbor]=true;
                    queue.enqueue(neighbor);
                }

                temp=temp.next;
            }
        }
    }
}

// Finds the nearest warehouse route. 
// Uses the shortest format to find the path in the fastest manner.