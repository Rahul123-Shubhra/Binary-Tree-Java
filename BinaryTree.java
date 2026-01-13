import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;
public class BinaryTree
{

    private TreeNode root;

    public void createBinaryTree()
    {
        TreeNode first = new TreeNode(1);
        TreeNode secound = new TreeNode(2);
        TreeNode third = new TreeNode(3);
        TreeNode fourth = new TreeNode(4);
        TreeNode fifth = new TreeNode(5);

        root = first;
        first.left = secound;
        first.right = third;

        secound.left = fourth;
        secound.right = fifth;
    }

    public void preOrder(TreeNode root)
    {
        //RECURSIVE PRE-ORDER TRAVERSAL -->
        if(root==null)
        {
            return;
        }
        System.out.print(root.data + " ");
        preOrder(root.left);
        preOrder(root.right);
    }

    private class TreeNode
    {

        private TreeNode left;
        private TreeNode right;
        private int data;

        public TreeNode(int data)
        {
            this.data = data;
        }

    }

    public void iterativePreOrder()
    {
        if(root==null)
        {
            return;
        }
        Stack<TreeNode> stack = new Stack<>();
        stack.push(root);

        while(!stack.isEmpty())
        {
            TreeNode temp = stack.pop();
            System.out.print(temp.data);
            if(temp.right != null)
            {
                stack.push(temp.right);
            }
            if (temp.left != null)
            {
                stack.push(temp.left);
            }
        }
    }

    public void postOrderRecursive(TreeNode root)
    {
        if(root == null)
        {
            return;
        }
        postOrderRecursive(root.left);
        postOrderRecursive(root.right);
        System.out.print(root.data + " ");
    }

    public void inOrder(TreeNode root)
    {
        //RECURSIVE INORDER TRAVERSAL
        if(root == null)
        {
            return;
        }
        inOrder(root.left);
        System.out.print(root.data + " ");
        inOrder(root.right);
    }

    public void iterativeInOrder(TreeNode root)
    {
        if(root == null)
        {
            return;
        }
        Stack<TreeNode> stack = new Stack<>();
        TreeNode temp = root;
        while(!stack.isEmpty() || temp != null)
        {
            if(temp != null)
            {
                stack.push(temp);
                temp = temp.left;
            }
            else
            {
                temp = stack.pop();
                System.out.print(temp.data + " ");
                temp = temp.right;
            }
        }
    }

    public void postOrderIterative()
    {
        TreeNode current = root;
        Stack<TreeNode> stack = new Stack<>();

        while(current != null || !stack.isEmpty())
        {
            if(current != null)
            {
                stack.push(current);
                current = current.left;
            }
            else
            {
                TreeNode temp = stack.peek().right;
                if(temp ==null)
                {
                    temp = stack.pop();
                    System.out.print(temp.data + " ");
                    while(!stack.isEmpty() && temp == stack.peek().right)
                    {
                        temp = stack.pop();
                        System.out.print(temp.data + " ");
                    }

                }
                else
                {
                    current = temp;
                }
            }
        }
    }

    public void levelOrderTraversal()
    {
        if(root == null)
        {
            return;
        }
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while(!queue.isEmpty())
        {
            TreeNode temp = queue.poll();
            System.out.print(temp.data + " ");
            if(temp.left!=null)
            {
                queue.offer(temp.left);
            }
            if(temp.right!=null)
            {
                queue.offer(temp.right);
            }
        }
    }

    public int findMax(TreeNode root)
    {
        if(root == null)
        {
            return Integer.MIN_VALUE;
        }
        int result = root.data;
        int left = findMax(root.left);
        int right = findMax(root.right);
        if(left>result)
        {
            result = left;
        }
        if(right>result)
        {
            result=right;
        }

        return result;
    }

    public static void main(String args[])
    {

        BinaryTree bt = new BinaryTree();
        bt.createBinaryTree();
//        bt.iterativePreOrder();
//        bt.inOrder(bt.root);
//        bt.iterativeInOrder(bt.root);
//        bt.postOrderIterative();
//        bt.levelOrderTraversal();
        System.out.println(bt.findMax(bt.root));
    }
}
