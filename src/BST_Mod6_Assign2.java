import java.util.*;
public class BST_Mod6_Assign2 {
    public static void main (String[] args) throws Exception {
        BST tree = new BST();
        tree.insert(50);
        tree.insert(30);
        tree.insert(70);
        tree.insert(20);
        tree.insert(40);
        tree.insert(60);
        tree.insert(80);
       // System.out.println("Size:" + tree.getSize());
        System.out.print("In order: ");
        tree.postorder();
        System.out.println();
        System.out.println("Size:" + tree.getSize());


    }

    }

class TreeNode {
    int element;
    public TreeNode left;
    public TreeNode right;

    TreeNode(int a) {
        element = a;
    }
}

class BST {
    int size = 0;
    TreeNode root;

    BST() {
        root = null;
        size = 0;
    }

    public int getSize() {
        return size;
    }

    public TreeNode getRoot() {
        return root;
    }

    public boolean insert(int value) {
        if (root == null) {
            root = new TreeNode(value);
            size++;
            return true;
        }

        TreeNode parent = null;
        TreeNode current = root;

        while (current != null) {
            if (value < current.element) {
                parent = current;
                current = current.left;
            } else if (value > current.element) {
                parent = current;
                current = current.right;
            } else {
                return false;
            }
        }
        if (value < parent.element) {
            parent.left = new TreeNode(value);
        } else {
            parent.right = new TreeNode(value);
        }
        size++;
        return true;
    }
        public boolean search(int number) {
        TreeNode current = root;
            while (current != null) {
                if (number < current.element) {
                    current = current.left;
                }
               else if (number > current.element) {
                    current = current.right;
                } else {return true;}
            }
            return false;
        }

        public void inorder() {
            inorder(root);
        }
        private void inorder(TreeNode node) {
            if (node == null) {
                return;
            }
                inorder(node.left);
                System.out.print(node.element + " ");
                inorder(node.right);
        }

        public void preorder(){
            preorder(root);
        }
        private void preorder(TreeNode node) {
        if (node == null) {
            return;
        }
        System.out.print(node.element + " ");
        preorder(node.left);
        preorder(node.right);
    }

    public void postorder(){
        postorder(root);
    }
    private void postorder(TreeNode node) {
        if (node == null) {
            return;
        }
        postorder(node.left);
        postorder(node.right);
        System.out.print(node.element + " ");
    }

    public void clear(){
        root = null;
        size = 0;
    }

    public boolean delete(int del) {
        TreeNode parent = null;
        TreeNode current = root;

        while (current != null) {
            if (del < current.element) {
                parent = current;
                current = current.left;
            } else if (del > current.element) {
                parent = current;
                current = current.right;
            } else {

                break;
            }

        }
        if (current == null) {
            return false;

        }
        if (current.left == null) {
            if (parent == null) {
                root = current.right;
            } else if (del < parent.element) {
                parent.left = current.right;
            } else {
                parent.right = current.right; // Note to self look at this!!!
            }
        } else {
                TreeNode rightMost = current.left;
                TreeNode parentOfRightMost = current;
                while (rightMost.right != null) {
                    parentOfRightMost = rightMost;
                    rightMost = rightMost.right;
                }
            current.element = rightMost.element;
            if (parentOfRightMost.right == rightMost) {
                parentOfRightMost.right  = rightMost.left;
            } else {
                parentOfRightMost.left = rightMost.left;
            }
        }
        size--;
        return true;
    }
    }













