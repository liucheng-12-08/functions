package com.tcl.function;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

/**
 * @Title
 * @Description GraphTest
 * @Program function
 * @Author ex_cheng1.liu
 * @Version 1.0
 * @Date 2025-08-31 14:46
 * @Copyright Copyright (c) 2025 TCL Inc. All rights reserved
 **/
public class GraphTest {
    /**
     * 创建一个有向图
     * 1、创建邻接矩阵
     * 2、邻接矩阵深度优先搜索
     * 3、创建邻接表（图）
     * 4、深度优先搜索
     * 5、广度优先搜索
     */
    /**
     * 图定义
     */
    static class Graph {
        // 顶点数量
        private int v;
        // 邻接表
        private LinkedList<Integer>[] adj;

        /**
         * 构造函数
         */
        public Graph(int v) {
            this.v = v;
            adj = new LinkedList[v];
            for (int i = 0; i < v; i++) {
                adj[i] = new LinkedList<>();
            }
        }

        /**
         * 添加边
         */
        public void addEdge(int v, int w) {
            adj[v].add(w);
            // 如果是有向图，移除这一行
            adj[w].add(v);
        }

        /**
         * 获取邻接表
         */
        public LinkedList<Integer>[] getAdj() {
            return adj;
        }
    }

    /**
     * 图的遍历-深度优先搜索（DFS）
     */
    public static void dfs(Graph graph, int v, boolean[] visited) {
        visited[v] = true;
        System.out.println(v + " ");
        for (int neighbor : graph.getAdj()[v]) {
            if (!visited[neighbor]) {
                dfs(graph, neighbor, visited);
            }
        }
    }

    /**
     * 图的遍历-广度优先搜索（BFS）
     * @param graph
     * @param start
     */
    public static void bfs(Graph graph, int start) {
        boolean[] visited = new boolean[graph.getAdj().length];
        Queue<Integer> queue = new LinkedList<>();
        visited[start] = true;
        queue.offer(start);
        while (!queue.isEmpty()) {
            int v = queue.poll();
            System.out.println(v + " ");
            for (int neighbor : graph.getAdj()[v]) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.offer(neighbor);
                }
            }
        }
    }

    /**
     * 图操作
     */
    public static void main(String[] args) {
        // 1、创建邻接矩阵 结果: [[0, 1, 0, 0], [1, 0, 1, 1], [0, 1, 0, 1], [0, 1, 1, 0]]
        int[][] graphArr = {{0, 1, 0, 0}, {1, 0, 1, 1}, {0, 1, 0, 1}, {0, 1, 1, 0}};
        System.out.println(Arrays.deepToString(graphArr));
        boolean[] visited1 = new boolean[graphArr.length];
        // 2、邻接矩阵深度优先搜索
        dfs(graphArr, 0, visited1);
        // 3、创建邻接表（图）
        Graph graph = new Graph(5);
        graph.addEdge(0, 1);
        graph.addEdge(0, 4);
        graph.addEdge(1, 2);
        graph.addEdge(1, 3);
        graph.addEdge(1, 4);
        graph.addEdge(2, 3);
        graph.addEdge(3, 4);
        // 4、深度优先搜索 结果: 0 1 2 3 4
        System.out.println("深度优先搜索");
        boolean[] visited = new boolean[5];
        dfs(graph, 0, visited);
        // 5、广度优先搜索 结果: 0 1 4 2 3
        System.out.println("广度优先搜索");
        bfs(graph, 0);
    }

    /**
     * 邻接矩阵深度优先搜索
     */
    public static void dfs(int[][] graph, int start, boolean[] visited) {
        visited[start] = true;
        System.out.print(start + " ");
        for (int i = 0; i < graph[start].length; i++) {
            if (graph[start][i] == 1 && !visited[i]) {
                dfs(graph, i, visited);
            }
        }
    }
}
