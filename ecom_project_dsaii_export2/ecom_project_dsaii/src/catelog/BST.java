package catelog;

public class BST {

    private Node root;

    class Node {
        Product product;
        Node left, right;

        Node(Product product) {
            this.product = product;
        }
    }

    public void insert(Product p) {
        root = insert(root, p);
    }

    private Node insert(Node root, Product p) {

        if (root == null)
            return new Node(p);

        if (p.getProductId() < root.product.getProductId())
            root.left = insert(root.left, p);
        else
            root.right = insert(root.right, p);

        return root;
    }

    public Product search(int id) {

        Node current = root;

        while (current != null) {

            if (id == current.product.getProductId())
                return current.product;

            if (id < current.product.getProductId())
                current = current.left;
            else
                current = current.right;
        }

        return null;
    }

    public void inorder() {
        inorder(root);
    }

    private void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.println(root.product);
            inorder(root.right);
        }
    }
    
	public void preorder() {
        preorder(root);
    }
    
    private void preorder(Node root) {
        if(root != null){
            System.out.println(root.product);
            preorder(root.left);
            preorder(root.right);
        }
    }
    
    public void postorder() {
        postorder(root);
    }
    private void postorder(Node root){
        if(root != null){
            postorder(root.left);
            postorder(root.right);
            System.out.println(root.product);
        }
    }


    public void clear() {
        root = null;
    }
    
    public void storeProducts(Product arr[],int index){

        storeProducts(root,arr,index);
    }


    private int storeProducts(Node node,Product arr[],int index){

        if(node==null)
            return index;


        index=storeProducts(node.left,arr,index);


        arr[index]=node.product;
        index++;


        index=storeProducts(node.right,arr,index);


        return index;
    }
    
    public int countNodes(){

        return countNodes(root);
    }


    private int countNodes(Node node){

        if(node==null)
            return 0;


        return 1+
        countNodes(node.left)+
        countNodes(node.right);
    }
}