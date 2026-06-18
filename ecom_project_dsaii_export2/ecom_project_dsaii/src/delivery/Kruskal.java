package delivery;

public class Kruskal {
	 private int vertices;
	 private Edge[] edges;
	 private int edgeCount;

    public Kruskal(int vertices,int maxEdges)
    {
	   this.vertices=vertices;
	   edges = new Edge[maxEdges];
	   edgeCount=0;
	}
    
    public void addEdge(int source,int destination,int weight)
    {
        edges[edgeCount++] =new Edge(source,destination,weight);
    }
    
    private void sortEdges()
    { 
        for(int i=0;i<edgeCount-1;i++)                        // Bubble Sort Implementation.
        {
            for(int j=0;j<edgeCount-i-1;j++)
            {
                if(edges[j].weight >edges[j+1].weight)
                {
                    Edge temp=edges[j];
                    edges[j]=edges[j+1];
                    edges[j+1]=temp;
                }
            }
        }
    }
   
    public void generateMST(String[] cities)
    {
        sortEdges();
        Disjoint ds = new Disjoint(vertices);
        int totalCost=0;
        System.out.println("Minimum Spanning Tree:");
        for(int i=0;i<edgeCount;i++)
        {
            Edge current=edges[i];
            int rootSource=ds.find(current.source);
            int rootDestination=ds.find(current.destination);
            if(rootSource!=rootDestination)                       // If no LOOP-
            {         
            	System.out.println(cities[current.source]+" -> "+cities[current.destination]+" | Cost: "+current.weight);
                totalCost+=current.weight;
                ds.union(rootSource,rootDestination);
            }
        }

        System.out.println( "Total Cost: "+totalCost);
    }
}
