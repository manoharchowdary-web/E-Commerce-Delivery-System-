package inventory;

public class AVLTree {

    private Node root;

    private class Node{

        int productId;
        int stock;
        int height;

        Node left,right;

        public Node(int productId,int stock){

            this.productId = productId;
            this.stock = stock;
            this.height = 1;
        }
    }
    
    public void insert(int productId,int stock){

        root = insert(root,productId,stock);

    }
    
    public int height(Node node){

        if(node==null)
            return 0;

        return node.height;
    }
    
    public int getBalance(Node node){

        if(node==null)
            return 0;

        return height(node.left)-height(node.right);
    }
    
    private Node rightRotate(Node y){   // RR rotate -> LL Mis-align

        Node x = y.left;
        Node t2 = x.right;

        x.right = y;

        y.left = t2;

        y.height =
            Math.max(height(y.left),
                     height(y.right))+1;

        x.height =
            Math.max(height(x.left),
                     height(x.right))+1;

        return x;
    }
    
    private Node leftRotate(Node x){    // LL rotate -> RR Mis-Align

        Node y = x.right;
        Node t2 = y.left;

        y.left = x;

        x.right = t2;

        x.height=
          Math.max(height(x.left),
                   height(x.right))+1;

        y.height=
          Math.max(height(y.left),
                   height(y.right))+1;

        return y;
    }
    
    private Node insert(Node node,int productId,int stock){

        // Normal BST insertion

        if(node == null)
            return new Node(productId,stock);


        if(productId < node.productId)

            node.left =
                insert(node.left,productId,stock);


        else if(productId > node.productId)

            node.right =
                insert(node.right,productId,stock);

        else{

            node.stock += stock;

            return node;
        }


        // Update height

        node.height =
            1 + Math.max(
                height(node.left),
                height(node.right)
            );


        int balance = getBalance(node);


        // LL

        if(balance > 1 &&
           productId < node.left.productId){
            return rightRotate(node);
        }


        // RR

        if(balance < -1 &&
           productId > node.right.productId){
            return leftRotate(node);
        }


        // LR

        if(balance > 1 &&
           productId > node.left.productId){
            node.left =
                leftRotate(node.left);

            return rightRotate(node);
        }


        // RL

        if(balance < -1 &&
           productId < node.right.productId){
            node.right =
                rightRotate(node.right);

            return leftRotate(node);
        }
        else{
            node.stock += stock;
            return node;
        }
      }
        public void inorder() {
            inorder(root);
        }

        private void inorder(Node node) {

            if(node != null){

                inorder(node.left);

                System.out.println(
                    "Product ID: " +
                    node.productId +
                    " Stock: " +
                    node.stock
                );

                inorder(node.right);
            }
         }
            
            public void preorder() {
                preorder(root);
            }

            private void preorder(Node node){

                if(node != null){

                    System.out.println(
                        "Product ID: " +
                        node.productId +
                        " Stock: " +
                        node.stock
                    );

                    preorder(node.left);

                    preorder(node.right);
                }
            }
                
                public void postorder() {
                    postorder(root);
                }

                private void postorder(Node node){

                    if(node != null){

                        postorder(node.left);

                        postorder(node.right);

                        System.out.println(
                            "Product ID: " +
                            node.productId +
                            " Stock: " +
                            node.stock
                        );
             }
                
    }
    
}
