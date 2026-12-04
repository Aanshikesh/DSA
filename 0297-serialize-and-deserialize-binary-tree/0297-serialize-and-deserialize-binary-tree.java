import java.util.*;

public class Codec {

    public String serialize(TreeNode root) {

        if (root == null) return "#";

        StringBuilder sb = new StringBuilder();

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        while (!q.isEmpty()) {

            TreeNode curr = q.poll();

            if (curr == null) {
                sb.append("#,");
                continue;
            }

            sb.append(curr.val).append(",");

            q.offer(curr.left);
            q.offer(curr.right);
        }

        return sb.toString();
    }

    public TreeNode deserialize(String data) {

        if (data.equals("#")) return null;

        String[] values = data.split(",");

        TreeNode root = new TreeNode(
            Integer.parseInt(values[0])
        );

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        int i = 1;

        while (!q.isEmpty()) {

            TreeNode curr = q.poll();

            // Construct left child
            if (!values[i].equals("#")) {

                curr.left = new TreeNode(
                    Integer.parseInt(values[i])
                );

                q.offer(curr.left);
            }

            i++;

            // Construct right child
            if (!values[i].equals("#")) {

                curr.right = new TreeNode(
                    Integer.parseInt(values[i])
                );

                q.offer(curr.right);
            }

            i++;
        }

        return root;
    }
}