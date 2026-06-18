package delivery;
class StackNode{

    int data;

    StackNode next;

    public StackNode(int data)
    {
        this.data=data;
    }
}

class Stack{

    StackNode top;
    public boolean isEmpty()
    {
        return top==null;
    }


    public void push(int data)
    {
        StackNode newNode = new StackNode(data);
        newNode.next=top;
        top=newNode;
    }


    public int pop()
    {
        if(isEmpty()) 
        {
            return -1;
        }
        int value=top.data;
        top=top.next;
        return value;
    }
}

public class DFS 
{
	 private Graph graph;
	    public DFS(Graph graph)
	    {
	        this.graph=graph;
	    }
        
	    public void traverse(int start,String[] cities){

	        boolean[] visited = new boolean[graph.getVertices()];
	        Stack stack = new Stack();

	        stack.push(start);

	        while(!stack.isEmpty()){

	            int current = stack.pop();

	            if(!visited[current]){

	                visited[current]=true;

	                System.out.println(current+" -> "+cities[current]);

	                Graph.Node temp = graph.getAdj()[current];

	                while(temp!=null){

	                    if(!visited[temp.data]){

	                        stack.push(temp.data);
	                    }

	                    temp=temp.next;
	                }
	            }
	        }
	    }
}


// Finds if the route to the perceived location is fully present or if any breaks are there in a single stretch.
// Traverses one path fully, if not having a complete path to the end, uses backtracking mechanism to move back & try a different nodular approach.
