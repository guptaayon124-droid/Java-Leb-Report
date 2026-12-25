public class TreeProgram {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static Node insert(Node root, int value) {

        if (root == null) {
            return new Node(value);
        }

        if (value < root.data) {
            root.left = insert(root.left, value);
        } else if (value > root.data) {
            root.right = insert(root.right, value);
        }

        return root;
    }

    static Node minValue(Node root) {
        while (root.left != null) {
            root = root.left;
        }
        return root;
    }

    static Node delete(Node root, int value) {

        if (root == null) return null;

        if (value < root.data) {
            root.left = delete(root.left, value);
        } else if (value > root.data) {
            root.right = delete(root.right, value);
        } else {

            if (root.left == null) return root.right;

            if (root.right == null) return root.left;

            Node temp = minValue(root.right);

            root.data = temp.data;

            root.right = delete(root.right, temp.data);
        }

        return root;
    }

    static void inorder(Node root) {

        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }

    public static void main(String[] args) {

        Node root = null;

        root = insert(root, 50);
        root = insert(root, 30);
        root = insert(root, 70);
        root = insert(root, 20);
        root = insert(root, 40);

        System.out.println("Before Deletion:");
        inorder(root);

        root = delete(root, 30);

        System.out.println("\nAfter Deletion:");
        inorder(root);
    }
}