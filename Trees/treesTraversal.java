public class treesTraversal {
    static class Node{
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }
    }

     static class BinaryTree{
        static int idx=-1;
        public static Node buildTree(int nodes[]){
            idx++;
            if(nodes[idx]==-1){
                return null;
            }
            Node newNode = new Node(nodes[idx]);
            newNode.left = buildTree(nodes);
            newNode.right = buildTree(nodes);
            return newNode;

        }
    }
    //for pre order traversal

    public static void preOrder(Node root){
        if(root==null){
            return;
        }
        System.out.print(root.data+ " ");
        preOrder(root.left);
        preOrder(root.right);

    }
    // for inorder traversal
    public static void Inoreder(Node root){
        if(root==null){
            return;
        }
        Inoreder(root.left);
        System.out.print(root.data+" ");
        Inoreder(root.right);
    }
    // for post order traversal
    public static void postorder(Node root){
        if(root==null){
            return;
        }
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data+" ");
    }
    //count how many  number of nodes
    public static int countOfNodes(Node root){
        if(root==null){
            return 0;
        }
        int leftNodes = countOfNodes(root.left);
        int rightNodes= countOfNodes(root.right);

        return leftNodes+rightNodes+1;
    }
    // sum of all nodes
    public static int sumOfNodes(Node root){
        if(root == null){
            return 0;
        }
        int leftsum  = sumOfNodes(root.left);
        int rightsum= sumOfNodes(root.right);

        return leftsum + rightsum + root.data;
    }

    public static void main(String[] args) {
        int nodes[] = {1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        BinaryTree tree = new BinaryTree();
        Node root = tree.buildTree(nodes);
        //preOrder(root);
        //Inoreder(root);
        //postorder(root);
        //System.out.println(countOfNodes(root));
        System.out.println(sumOfNodes(root));

    }
    
}
