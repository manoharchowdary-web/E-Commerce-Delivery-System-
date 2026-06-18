package orders;

public class B_plusTree {
	    private static final int MAX=3;
	    private Node root;

	    private class Node{
	        int count;
	        int[] keys = new int[MAX];
	        Node[] children = new Node[MAX+1];
	        boolean isLeaf;
	        Order[] orders = new Order[MAX];
	        Node next;
	        
	        public Node(boolean isLeaf)
	        {
	            this.isLeaf=isLeaf;
	            count=0;
	        }
	    }
	    
	    public Order search(int key)
	    {
	        return search(root,key);
	    }
	    private Order search(Node node,int key)
	    {

	        if(node==null) 
	        {
	            return null;
	        }
	        int i=0;
            while(i<node.count &&key>node.keys[i])       	        // Locate correct position.
	        {
	            i++;
	        }
	      
	        if(node.isLeaf)            // If the current node = leaf node
	        {
	            for(int j=0;j<node.count;j++)
	            {
	                if(node.keys[j]==key)
	                {
	                    return node.orders[j];            // Check if key exists in that node.
	                }
	            }
	            return null;
	        }
	        return search(node.children[i],key);       // Recurse backward trail
	    }
	    
	    public void insert(Order order)
	    {
	        if(root==null)
	        {
	            root=new Node(true);
	            root.keys[0]=order.orderId;
	            root.orders[0]=order;
	            root.count=1;
	            return;
	        }
                                                    // Executes till here if no overflow yet
	        if(root.count < MAX)
	        {
	            insertIntoLeaf(root,order);
	        }else
	        {
	            splitRoot(order);
	        }
	    }	    
	    
	    private void insertIntoLeaf(Node node,Order order)       // Insert if the node is Lnode.
	    {
	        int i=node.count-1;                        // Shifting larger keys to right	        
	        while(i>=0 && order.orderId < node.keys[i])
	        {
	            node.keys[i+1]= node.keys[i];
	            node.orders[i+1]= node.orders[i];
	            i--;
	        }
	        
	        node.keys[i+1]=order.orderId;
	        node.orders[i+1]= order;           // Insert next new key 
	        node.count++;
	    }
	    
	    public void display()
	    {
	    	
	        Node current=root;
	        while(current!=null &&!current.isLeaf)          	        // Move to leftmost leaf
	        {
	            current=current.children[0];
	        }
	      
	        while(current!=null)                 // Traverse that leaf's chain
	        {
	            for(int i=0;i<current.count;i++)
	            {
	                System.out.println(current.orders[i]);
	            }
	            current=current.next;
	        }
	    }
	    
	    private void splitRoot(Order order)
	    {
	  
	        int[] tempKeys = new int[MAX+1];             // Temp. arrays for keys & orders 
	        Order[] tempOrders = new Order[MAX+1];
	        for(int i=0;i<MAX;i++)                      // Copy the pre-existing data
	        {
	            tempKeys[i]=root.keys[i];
	            tempOrders[i]=root.orders[i];
	        }
	        int i=MAX-1;                                  // Insertion of new order
	        while(i>=0 && order.orderId < tempKeys[i])
	        {
	            tempKeys[i+1]=tempKeys[i];
	            tempOrders[i+1]=tempOrders[i];
	            i--;
	        }
	        tempKeys[i+1]=order.orderId;
	        tempOrders[i+1]=order;
	        int mid=(MAX+1)/2;                      // Point of splitting for branching
	        Node left=new Node(true);
	        Node right=new Node(true);
	        for(i=0;i<mid;i++)         // Fill the left node (If left)
	        {
	            left.keys[i]= tempKeys[i];
	            left.orders[i]= tempOrders[i];
	            left.count++;
	        }
	        
	        for(i=mid;i<MAX+1;i++)        // Fill the right node (If right)
	        {
	            right.keys[right.count]=tempKeys[i];
	            right.orders[right.count]=tempOrders[i];
	            right.count++;
	        }
	        left.next=right;       // Connection of leaves
	        Node newRoot= new Node(false);       // Creation of new n=root for attachment
	        newRoot.keys[0]= right.keys[0];
	        newRoot.children[0]=left;
	        newRoot.children[1]=right;
	        newRoot.count=1;
	        root=newRoot;
	    }
	    
	    public void rangeSearch(int start,int end)
	    {
	        Node current=root;
	        while(current!=null &&!current.isLeaf)        	        // Move till the leaf
	        {
	            int i=0;
	            while(i<current.count && start>=current.keys[i])
	            {
	                i++;
	            }
	            current=current.children[i];
	        }
	        
	        while(current!=null)              // Traverse between leaves
	        {
	            for(int i=0;i<current.count;i++)
	            {
	                int key=current.keys[i];
	                if(key>=start && key<=end)
	                {
	                    System.out.println(current.orders[i]);
	                }
	                if(key>end)
	                    return;
	            }
	            current=current.next;
	        }
	    }
}

