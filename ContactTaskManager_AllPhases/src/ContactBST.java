import java.util.ArrayList;
import java.util.List;

/**
 * A Binary Search Tree storing Contact objects, ordered by name.
 * Left subtree = names alphabetically smaller, Right subtree = larger.
 * This allows faster lookup than a linear scan through the Phase 1 linked list.
 */
public class ContactBST {
    TreeNode<Contact> root;

    public void insert(Contact contact) {
        root = insertHelper(root, contact);
    }

    private TreeNode<Contact> insertHelper(TreeNode<Contact> node, Contact contact) {
        if (node == null) {
            return new TreeNode<>(contact);
        }
        int comparison = contact.name.compareToIgnoreCase(node.data.name);
        if (comparison < 0) {
            node.left = insertHelper(node.left, contact);
        } else if (comparison > 0) {
            node.right = insertHelper(node.right, contact);
        }
        // if comparison == 0 (duplicate name), we simply skip inserting again
        return node;
    }

    // Efficient search leveraging the BST ordering (like binary search)
    public Contact search(String name) {
        return searchHelper(root, name);
    }

    private Contact searchHelper(TreeNode<Contact> node, String name) {
        if (node == null) return null;
        int comparison = name.compareToIgnoreCase(node.data.name);
        if (comparison == 0) {
            return node.data;
        } else if (comparison < 0) {
            return searchHelper(node.left, name);
        } else {
            return searchHelper(node.right, name);
        }
    }

    // Inorder traversal of a BST always yields sorted order
    public List<Contact> inorderTraversal() {
        List<Contact> result = new ArrayList<>();
        inorderHelper(root, result);
        return result;
    }

    private void inorderHelper(TreeNode<Contact> node, List<Contact> result) {
        if (node == null) return;
        inorderHelper(node.left, result);
        result.add(node.data);
        inorderHelper(node.right, result);
    }
}
