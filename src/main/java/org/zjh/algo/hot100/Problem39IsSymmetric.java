package org.zjh.algo.hot100;

/**
 * 给你一个二叉树的根节点 root ， 检查它是否轴对称。
 *
 * @author kayson
 * @date 2026/5/22
 */
public class Problem39IsSymmetric {

    public boolean isSymmetric(TreeNode root) {
        return check(root.left, root.right);
    }

    private boolean check(TreeNode p, TreeNode q) {
        if (p == null && q == null) {
            return true;
        }
        if (p == null || q == null) {
            return false;
        }
        return (p.val == q.val) && check(p.left, q.right) && check(p.right, q.left);
    }
}
