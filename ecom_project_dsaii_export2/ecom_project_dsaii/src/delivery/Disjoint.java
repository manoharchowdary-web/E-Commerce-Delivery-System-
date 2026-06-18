package delivery;

public class Disjoint {

	 int[] parent;

	    public Disjoint(int vertices)
	    {
	        parent=new int[vertices];
	        for(int i=0;i<vertices;i++)
	        {
	            parent[i]=i;
	        }
	    }

	    public int find(int node)
	    {
	        if(parent[node]==node)
	            return node;
	        return find(parent[node]);
	    }

	    public void union(int x,int y)
	    {
	        int rootX=find(x);
	        int rootY=find(y);
	        parent[rootY]=rootX;
	    }
}
