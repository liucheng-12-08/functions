package com.tcl.function;

import java.util.LinkedList;
import java.util.Queue;

/**
 * @Title
 * @Description TreeNodeTest
 * @Program function
 * @Author ex_cheng1.liu
 * @Version 1.0
 * @Date 2025-08-31 14:45
 * @Copyright Copyright (c) 2025 TCL Inc. All rights reserved
 **/
public class TreeNodeTest {
    /**
     * 二叉树
     * 1、创建二叉树
     * 2、插入节点
     * 3、前序遍历
     * 4、中序遍历
     * 5、后序遍历
     * 6、层序遍历
     * 7、查找节点
     */
    /**
     * 二叉树定义
     */
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        public TreeNode(int val) {
            this.val = val;
        }
    }

    /**
     * 插入节点
     */
    public static TreeNode insert(TreeNode root, int val) {
        if (root == null) {
            return new TreeNode(val);
        }
        if (val < root.val) {
            root.left = insert(root.left, val);
        } else if (val > root.val) {
            root.right = insert(root.right, val);
        }
        return root;
    }

    /**
     * 二叉树前序遍历
     */
    public static void preOrderTraversal(TreeNode root) {
        if (root == null) {
            return;
        }
        System.out.println(root.val + " ");
        preOrderTraversal(root.left);
        preOrderTraversal(root.right);
    }

    /**
     * 二叉树中序遍历
     */
    public static void inOrderTraversal(TreeNode root) {
        if (root == null) {
            return;
        }
        inOrderTraversal(root.left);
        System.out.println(root.val + " ");
        inOrderTraversal(root.right);
    }

    /**
     * 二叉树后序遍历
     */
    public static void postOrderTraversal(TreeNode root) {
        if (root == null) {
            return;
        }
        postOrderTraversal(root.left);
        postOrderTraversal(root.right);
        System.out.println(root.val + " ");
    }

    /**
     * 二叉树层序遍历
     */
    public static void levelOrderTraversal(TreeNode root) {
        if (root == null) {
            return;
        }
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            System.out.println(node.val + " ");
            if (node.left != null) {
                queue.offer(node.left);
            }
            if (node.right != null) {
                queue.offer(node.right);
            }
        }
    }

    /**
     * 查找节点
     */
    public static TreeNode search(TreeNode root, int val) {
        if (root == null || root.val == val) {
            return root;
        }
        if (val < root.val) {
            return search(root.left, val);
        } else {
            return search(root.right, val);
        }
    }

    /**
     * 二叉树操作
     */
    public static void main(String[] args) {
        // 1、创建二叉树
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(7);
        // 2、插入节点
        root = insert(root, 8);
        // 3、前序遍历 结果: 12453678
        preOrderTraversal(root);
        // 4、中序遍历 结果: 42516378
        inOrderTraversal(root);
        // 5、后序遍历 结果: 45268731
        postOrderTraversal(root);
        // 6、层序遍历 结果: 12345678
        levelOrderTraversal(root);
        // 7、查找节点
        TreeNode search = search(root, 2);
        System.out.println(search.val);
    }
}
