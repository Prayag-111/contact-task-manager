import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/**
 * A generic binary tree used purely for structured data storage.
 * Unlike a Binary Search Tree, there is no ordering rule for where new
 * data goes — insert() fills the tree level by level (left to right),
 * so the tree stays balanced/complete as data is added.
 */
public class BinaryTree<T> {
    TreeNode<T> root;

    // Insert data into the first available position, level by level (BFS-style insert)
    public void insert(T data) {
        TreeNode<T> newNode = new TreeNode<>(data);
        if (root == null) {
            root = newNode;
            return;
        }

        Queue<TreeNode<T>> queue = new ArrayDeque<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            TreeNode<T> current = queue.poll();

            if (current.left == null) {
                current.left = newNode;
                return;
            } else {
                queue.add(current.left);
            }

            if (current.right == null) {
                current.right = newNode;
                return;
            } else {
                queue.add(current.right);
            }
        }
    }

    // Inorder: Left -> Root -> Right
    public List<T> inorderTraversal() {
        List<T> result = new ArrayList<>();
        inorderHelper(root, result);
        return result;
    }

    private void inorderHelper(TreeNode<T> node, List<T> result) {
        if (node == null) return;
        inorderHelper(node.left, result);
        result.add(node.data);
        inorderHelper(node.right, result);
    }

    // Preorder: Root -> Left -> Right
    public List<T> preorderTraversal() {
        List<T> result = new ArrayList<>();
        preorderHelper(root, result);
        return result;
    }

    private void preorderHelper(TreeNode<T> node, List<T> result) {
        if (node == null) return;
        result.add(node.data);
        preorderHelper(node.left, result);
        preorderHelper(node.right, result);
    }

    // Postorder: Left -> Right -> Root
    public List<T> postorderTraversal() {
        List<T> result = new ArrayList<>();
        postorderHelper(root, result);
        return result;
    }

    private void postorderHelper(TreeNode<T> node, List<T> result) {
        if (node == null) return;
        postorderHelper(node.left, result);
        postorderHelper(node.right, result);
        result.add(node.data);
    }
}
