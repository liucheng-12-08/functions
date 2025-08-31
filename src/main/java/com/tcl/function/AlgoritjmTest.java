package com.tcl.function;

import java.util.*;

/**
 * @Title
 * @Description AlgoritjmTest
 * @Program function
 * @Author ex_cheng1.liu
 * @Version 1.0
 * @Date 2025-08-31 14:56
 * @Copyright Copyright (c) 2025 TCL Inc. All rights reserved
 **/
public class AlgoritjmTest {
    /**
     * 算法
     * 1、DFS：适用于树和图的遍历、组合问题。
     * 2、BFS：适用于树和图的层次遍历、最短路径问题。
     * 3、二分查找：适用于有序数组的搜索问题。
     * 4、动态规划：适用于最优化问题、序列问题。
     * 5、贪心算法：适用于局部最优问题、调度问题。
     * 6、回溯算法：适用于组合、排列、子集问题。
     * 7、滑动窗口：适用于子数组、子串问题。
     * 8、拓扑排序：适用于依赖关系问题、课程安排问题。
     * 9、快慢指针：多用于检测链表中的环、找到环的起点。
     * 10、双指针：处理字符串、数组、链表问题。
     * 11、优先队列：处理调度、合并等问题。
     * 12、并查集：处理动态连通性问题。
     * 13、前缀和：用于快速计算子数组和。
     * 14、单调栈：用于查找数组中前后更大或更小的元素。
     * 15、排序：包括快速排序、归并排序和堆排序等常见排序算法。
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
     * 深度优先搜索模板（DFS）
     */
    public class DFSTemplate {

        /**
         * 深度优先搜索
         */
        public void dfs(TreeNode node) {
            if (node == null) {
                return;
            }
            // 处理当前节点
            System.out.println(node.val);
            // 递归处理左右子节点
            dfs(node.left);
            dfs(node.right);
        }

        /**
         * 二叉树的最大深度
         */
        public int maxDepth(TreeNode root) {
            if (root == null) {
                return 0;
            }
            return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
        }

    }

    /**
     * 广度优先搜索模板（BFS）
     */
    public class BFSTemplate {

        /**
         * 广度优先搜索
         */
        public void bfs(TreeNode root) {
            if (root == null) {
                return;
            }
            Queue<TreeNode> queue = new LinkedList<>();
            queue.offer(root);
            while (!queue.isEmpty()) {
                TreeNode node = queue.poll();
                System.out.println(node.val);

                if (node.left != null) {
                    queue.offer(node.left);
                }
                if (node.right != null) {
                    queue.offer(node.right);
                }
            }
        }

        /**
         * 二叉树的层序遍历
         */
        public List<List<Integer>> levelOrder(TreeNode root) {
            List<List<Integer>> result = new ArrayList<>();
            if (root == null) {
                return result;
            }
            Queue<TreeNode> queue = new LinkedList<>();
            queue.offer(root);
            while (!queue.isEmpty()) {
                int levelSize = queue.size();
                List<Integer> level = new ArrayList<>();
                for (int i = 0; i < levelSize; i++) {
                    TreeNode node = queue.poll();
                    level.add(node.val);
                    if (node.left != null) {
                        queue.offer(node.left);
                    }
                    if (node.right != null) {
                        queue.offer(node.right);
                    }
                }
                result.add(level);
            }
            return result;
        }
    }

    /**
     * 二分查找模板
     */
    public class BinarySearchTemplate {

        /**
         * 二分查找
         */
        public int binarySearch(int[] nums, int target) {
            int left = 0;
            int right = nums.length - 1;
            while (left <= right) {
                int mid = left + (right - left) / 2;
                if (nums[mid] == target) {
                    return mid;
                } else if (nums[mid] < target) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
            return -1;
        }

        /**
         * 搜索旋转排序数组
         */
        public int search(int[] nums, int target) {
            int left = 0, right = nums.length - 1;

            while (left <= right) {
                int mid = left + (right - left) / 2;

                if (nums[mid] == target) {
                    return mid;
                }

                if (nums[left] <= nums[mid]) {
                    if (nums[left] <= target && target < nums[mid]) {
                        right = mid - 1;
                    } else {
                        left = mid + 1;
                    }
                } else {
                    if (nums[mid] < target && target <= nums[right]) {
                        left = mid + 1;
                    } else {
                        right = mid - 1;
                    }
                }
            }

            return -1;
        }
    }


    /**
     * 动态规划（DP）模板
     */
    public class DpTemplate {

        public int dp(int[] nums) {
            int n = nums.length;
            int[] dp = new int[n];

            // 初始化
            dp[0] = nums[0];
            for (int i = 1; i < n; i++) {
                dp[i] = Math.max(dp[i - 1], nums[i]);
            }
            return dp[n - 1];
        }

        /**
         * 最长上升子序列
         */
        public int lengthOfLIS(int[] nums) {
            if (nums == null || nums.length == 0) {
                return 0;
            }
            int[] dp = new int[nums.length];
            Arrays.fill(dp, 1);
            int maxLength = 1;
            for (int i = 1; i < nums.length; i++) {
                for (int j = 0; j < i; j++) {
                    if (nums[i] > nums[j]) {
                        dp[i] = Math.max(dp[i], dp[j] + 1);
                    }
                }
                maxLength = Math.max(maxLength, dp[i]);
            }
            return maxLength;
        }

    }

    /**
     * 贪心算法模板
     */
    public class GreedyTemplate {

        public int solve(int[] nums) {
            int result = 0;
            for (int num : nums) {
                // 执行贪心选择
                if (someCondition(num)) {
                    result += num;
                }
            }
            return result;
        }

        private boolean someCondition(int num) {
            // 自定义条件
            return true;
        }

        /**
         * 无重叠区间
         */
        public int eraseOverlapIntervals(int[][] intervals) {
            if (intervals.length == 0) {
                return 0;
            }
            Arrays.sort(intervals, (a, b) -> a[1] - b[1]);
            int count = 1;
            int end = intervals[0][1];
            for (int i = 1; i < intervals.length; i++) {
                if (intervals[i][0] >= end) {
                    count++;
                    end = intervals[i][1];
                }
            }
            return intervals.length - count;
        }
    }

    /**
     * 回溯算法模板
     */
    public class BacktrackingTemplate {
        private List<List<Integer>> result = new ArrayList<>();

        public List<List<Integer>> solve(int[] nums) {
            backtrack(new ArrayList<>(), nums);
            return result;
        }

        /**
         * 回溯方法
         */
        private void backtrack(List<Integer> tempList, int[] nums) {
            if (tempList.size() == nums.length) {
                result.add(new ArrayList<>(tempList));
            } else {
                for (int i = 0; i < nums.length; i++) {
                    if (tempList.contains(nums[i])) {
                        continue;
                    }
                    tempList.add(nums[i]);
                    backtrack(tempList, nums);
                    // 回溯，尝试所有可能结果
                    tempList.remove(tempList.size() - 1);
                }
            }
        }

        /**
         * 全排列
         */
        public List<List<Integer>> permute(int[] nums) {
            List<List<Integer>> result = new ArrayList<>();
            backtrack(result, new ArrayList<>(), nums);
            return result;
        }

        private void backtrack(List<List<Integer>> result, List<Integer> tempList, int[] nums) {
            if (tempList.size() == nums.length) {
                result.add(new ArrayList<>(tempList));
            } else {
                for (int i = 0; i < nums.length; i++) {
                    if (tempList.contains(nums[i])) {
                        continue;
                    }
                    tempList.add(nums[i]);
                    backtrack(result, tempList, nums);
                    tempList.remove(tempList.size() - 1);
                }
            }
        }

    }

    /**
     * 滑动窗口模板
     */
    public class SlidingWindowTemplate {

        public int solve(int[] nums) {
            int left = 0, right = 0;
            int maxLength = 0;
            while (right < nums.length) {
                // 扩大窗口
                right++;
                // 收缩窗口
                while (someCondition()) {
                    left++;
                }
                maxLength = Math.max(maxLength, right - left);
            }
            return maxLength;
        }

        private boolean someCondition() {
            // 自定义条件
            return false;
        }

        /**
         * 最长无重复子串
         */
        public int lengthOfLongestSubstring(String s) {
            Set<Character> set = new HashSet<>();
            int left = 0, right = 0, maxLength = 0;
            while (right < s.length()) {
                if (!set.contains(s.charAt(right))) {
                    set.add(s.charAt(right));
                    right++;
                    maxLength = Math.max(maxLength, set.size());
                } else {
                    set.remove(s.charAt(left));
                    left++;
                }
            }
            return maxLength;
        }

    }

    /**
     * 拓扑排序模板
     */
    public class TopologicalSortTemplate {

        public List<Integer> topologicalSort(int numCourses, int[][] prerequisites) {
            List<Integer> result = new ArrayList<>();
            List<Integer>[] graph = new List[numCourses];
            int[] inDegree = new int[numCourses];

            for (int i = 0; i < numCourses; i++) {
                graph[i] = new ArrayList<>();
            }

            for (int[] pre : prerequisites) {
                graph[pre[1]].add(pre[0]);
                inDegree[pre[0]]++;
            }

            Queue<Integer> queue = new LinkedList<>();
            for (int i = 0; i < numCourses; i++) {
                if (inDegree[i] == 0) {
                    queue.offer(i);
                }
            }

            while (!queue.isEmpty()) {
                int course = queue.poll();
                result.add(course);
                for (int next : graph[course]) {
                    inDegree[next]--;
                    if (inDegree[next] == 0) {
                        queue.offer(next);
                    }
                }
            }
            return result.size() == numCourses ? result : new ArrayList<>();
        }

        /**
         * 课程表
         */
        public boolean canFinish(int numCourses, int[][] prerequisites) {
            List<Integer>[] graph = new List[numCourses];
            int[] inDegree = new int[numCourses];

            for (int i = 0; i < numCourses; i++) {
                graph[i] = new ArrayList<>();
            }

            for (int[] pre : prerequisites) {
                graph[pre[1]].add(pre[0]);
                inDegree[pre[0]]++;
            }

            Queue<Integer> queue = new LinkedList<>();
            for (int i = 0; i < numCourses; i++) {
                if (inDegree[i] == 0) {
                    queue.offer(i);
                }
            }

            int count = 0;
            while (!queue.isEmpty()) {
                int course = queue.poll();
                count++;

                for (int next : graph[course]) {
                    inDegree[next]--;
                    if (inDegree[next] == 0) {
                        queue.offer(next);
                    }
                }
            }

            return count == numCourses;
        }
    }

    /**
     * 快慢指针模板
     */
    public class FastSlowPointerTemplate {

        /**
         * 链表定义
         */
        public class ListNode {
            int val;
            ListNode next;

            ListNode(int val) {
                this.val = val;
            }
        }

        /**
         * 是否有环
         */
        public boolean hasCycle(ListNode head) {
            if (head == null || head.next == null) {
                return false;
            }
            ListNode slow = head;
            ListNode fast = head.next;
            while (slow != fast) {
                if (fast == null || fast.next == null) {
                    return false;
                }
                slow = slow.next;
                fast = fast.next.next;
            }
            return true;
        }

        /**
         * 环形链表II
         */
        public ListNode detectCycle(ListNode head) {
            if (head == null || head.next == null) {
                return null;
            }
            ListNode slow = head;
            ListNode fast = head;
            // 检测环
            while (fast != null && fast.next != null) {
                slow = slow.next;
                fast = fast.next.next;
                if (slow == fast) {
                    // 发现环，寻找环的起点
                    ListNode pointer1 = head;
                    ListNode pointer2 = slow;
                    while (pointer1 != pointer2) {
                        pointer1 = pointer1.next;
                        pointer2 = pointer2.next;
                    }
                    return pointer1;
                }
            }
            return null;
        }
    }

    /**
     * 双指针模板
     */
    public class TwoPointerTemplate {
        public int solve(int[] nums, int target) {
            int left = 0, right = nums.length - 1;
            int result = 0;
            while (left < right) {
                // 执行逻辑
                int sum = nums[left] + nums[right];
                if (sum == target) {
                    // 找到目标
                    result++;
                    left++;
                    right--;
                } else if (sum < target) {
                    left++;
                } else {
                    right--;
                }
            }
            return result;
        }

        /**
         * 两数之和II-输入有序数组
         */
        public int[] twoSum(int[] numbers, int target) {
            int left = 0, right = numbers.length - 1;
            while (left < right) {
                int sum = numbers[left] + numbers[right];
                if (sum == target) {
                    // 注意：返回的索引是从 1 开始
                    return new int[]{left + 1, right + 1};
                } else if (sum < target) {
                    left++;
                } else {
                    right--;
                }
            }
            // 没找到，返回无效值
            return new int[]{-1, -1};
        }
    }

    /**
     * 优先队列模板
     */
    public class PriorityQueueTemplate {

        public class ListNode {
            int val;
            ListNode next;

            public ListNode(int val) {
                this.val = val;
            }
        }

        public int solve(int[] nums) {
            PriorityQueue<Integer> pq = new PriorityQueue<>();
            for (int num : nums) {
                pq.offer(num);
            }
            while (!pq.isEmpty()) {
                System.out.println(pq.poll());
            }
            // 根据实际问题返回结果
            return 0;
        }

        public ListNode mergeKLists(ListNode[] lists) {
            if (lists == null || lists.length == 0) {
                return null;
            }
            PriorityQueue<ListNode> pq = new PriorityQueue<>(lists.length, (a, b) -> a.val - b.val);
            for (ListNode node : lists) {
                if (node != null) {
                    pq.offer(node);
                }
            }
            ListNode dummy = new ListNode(0);
            ListNode current = dummy;
            while (!pq.isEmpty()) {
                current.next = pq.poll();
                current = current.next;
                if (current.next != null) {
                    pq.offer(current.next);
                }
            }
            return dummy.next;
        }

    }

    /**
     * 并查集模板
     */
    public class UnionFindTemplate {
        private int[] parent;
        private int[] rank;

        public UnionFindTemplate(int size) {
            parent = new int[size];
            rank = new int[size];

            for (int i = 0; i < size; i++) {
                parent[i] = i;
                rank[i] = 1;
            }
        }

        public int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]); // 路径压缩
            }
            return parent[x];
        }

        public void union(int x, int y) {
            int rootX = find(x);
            int rootY = find(y);

            if (rootX != rootY) {
                if (rank[rootX] > rank[rootY]) {
                    parent[rootY] = rootX;
                } else if (rank[rootX] < rank[rootY]) {
                    parent[rootX] = rootY;
                } else {
                    parent[rootY] = rootX;
                    rank[rootX]++;
                }
            }
        }

        /**
         * 岛屿数量
         */
        public int numIslands(char[][] grid) {
            if (grid == null || grid.length == 0) {
                return 0;
            }

            int rows = grid.length;
            int cols = grid[0].length;
            UnionFind uf = new UnionFind(rows * cols);
            int count = 0;

            // 初始化并查集和计数
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    if (grid[i][j] == '1') {
                        count++;
                    }
                }
            }

            // 遍历网格，进行合并操作
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    if (grid[i][j] == '1') {
                        grid[i][j] = '0';
                        count--;

                        // 合并相邻的岛屿
                        if (i > 0 && grid[i - 1][j] == '1') {
                            uf.union(i * cols + j, (i - 1) * cols + j);
                            count++;
                        }
                        if (i < rows - 1 && grid[i + 1][j] == '1') {
                            uf.union(i * cols + j, (i + 1) * cols + j);
                            count++;
                        }
                        if (j > 0 && grid[i][j - 1] == '1') {
                            uf.union(i * cols + j, i * cols + j - 1);
                            count++;
                        }
                        if (j < cols - 1 && grid[i][j + 1] == '1') {
                            uf.union(i * cols + j, i * cols + j + 1);
                            count++;
                        }
                    }
                }
            }

            return count;
        }

        class UnionFind {
            private int[] parent;
            private int[] rank;

            public UnionFind(int size) {
                parent = new int[size];
                rank = new int[size];

                for (int i = 0; i < size; i++) {
                    parent[i] = i;
                    rank[i] = 1;
                }
            }

            public int find(int x) {
                if (parent[x] != x) {
                    parent[x] = find(parent[x]);
                }
                return parent[x];
            }

            public void union(int x, int y) {
                int rootX = find(x);
                int rootY = find(y);

                if (rootX != rootY) {
                    if (rank[rootX] > rank[rootY]) {
                        parent[rootY] = rootX;
                    } else if (rank[rootX] < rank[rootY]) {
                        parent[rootX] = rootY;
                    } else {
                        parent[rootY] = rootX;
                        rank[rootX]++;
                    }
                }
            }
        }
    }

    /**
     * 前缀和模板
     */
    public class PrefixSumTemplate {

        public int[] calculatePrefixSum(int[] nums) {
            int n = nums.length;
            int[] prefixSum = new int[n + 1];

            for (int i = 0; i < n; i++) {
                prefixSum[i + 1] = prefixSum[i] + nums[i];
            }
            return prefixSum;
        }

        public int rangeSum(int[] prefixSum, int left, int right) {
            return prefixSum[right + 1] - prefixSum[left];
        }

        private int[] prefixSum;

        /**
         * 区域和检索-数组不可变
         */
        public PrefixSumTemplate(int[] nums) {
            int n = nums.length;
            prefixSum = new int[n + 1];
            for (int i = 0; i < n; i++) {
                prefixSum[i + 1] = prefixSum[i] + nums[i];
            }
        }

        public int sumRange(int left, int right) {
            return prefixSum[right + 1] - prefixSum[left];
        }
    }

    /**
     * 单调栈模板
     */
    public class MonotonicStackTemplate {

        public int[] nextGreaterElement(int[] nums) {
            int n = nums.length;
            int[] result = new int[n];
            Stack<Integer> stack = new Stack<>();
            for (int i = n - 1; i >= 0; i--) {
                while (!stack.isEmpty() && stack.peek() <= nums[i]) {
                    stack.pop();
                }
                result[i] = stack.isEmpty() ? -1 : stack.peek();
                stack.push(nums[i]);
            }
            return result;
        }

        /**
         * 每日温度
         */
        public int[] dailyTemperatures(int[] temperatures) {
            int n = temperatures.length;
            int[] result = new int[n];
            Stack<Integer> stack = new Stack<>();
            for (int i = 0; i < n; i++) {
                while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                    int index = stack.pop();
                    result[index] = i - index;
                }
                stack.push(i);
            }
            return result;
        }
    }

    /**
     * 快速排序模板
     */
    public class QuickSortTemplate {

        public void quickSort(int[] nums, int left, int right) {
            if (left < right) {
                int pivotIndex = partition(nums, left, right);
                quickSort(nums, left, pivotIndex - 1);
                quickSort(nums, pivotIndex + 1, right);
            }
        }

        private int partition(int[] nums, int left, int right) {
            int pivot = nums[right];
            int i = left;

            for (int j = left; j < right; j++) {
                if (nums[j] < pivot) {
                    swap(nums, i, j);
                    i++;
                }
            }
            swap(nums, i, right);
            return i;
        }

        private void swap(int[] nums, int i, int j) {
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
        }
    }

    /**
     * 归并排序模板
     */
    public class MergeSortTemplate {

        public void mergeSort(int[] nums, int left, int right) {
            if (left < right) {
                int mid = left + (right - left) / 2;
                mergeSort(nums, left, mid);
                mergeSort(nums, mid + 1, right);
                merge(nums, left, mid, right);
            }
        }

        private void merge(int[] nums, int left, int mid, int right) {
            int[] temp = new int[right - left + 1];
            int i = left, j = mid + 1, k = 0;

            while (i <= mid && j <= right) {
                if (nums[i] <= nums[j]) {
                    temp[k++] = nums[i++];
                } else {
                    temp[k++] = nums[j++];
                }
            }

            while (i <= mid) {
                temp[k++] = nums[i++];
            }

            while (j <= right) {
                temp[k++] = nums[j++];
            }

            System.arraycopy(temp, 0, nums, left, temp.length);
        }
    }

    /**
     * 堆排序模板
     */
    public class HeapSortTemplate {
        public void heapSort(int[] nums) {
            int n = nums.length;

            // Build heap (rearrange array)
            for (int i = n / 2 - 1; i >= 0; i--) {
                heapify(nums, n, i);
            }

            // One by one extract an element from heap
            for (int i = n - 1; i >= 0; i--) {
                // Move current root to end
                swap(nums, 0, i);

                // Call max heapify on the reduced heap
                heapify(nums, i, 0);
            }
        }

        private void heapify(int[] nums, int n, int i) {
            int largest = i;
            int left = 2 * i + 1;
            int right = 2 * i + 2;

            // If left child is larger than root
            if (left < n && nums[left] > nums[largest]) {
                largest = left;
            }

            // If right child is larger than largest so far
            if (right < n && nums[right] > nums[largest]) {
                largest = right;
            }

            // If largest is not root
            if (largest != i) {
                swap(nums, i, largest);

                // Recursively heapify the affected sub-tree
                heapify(nums, n, largest);
            }
        }

        private void swap(int[] nums, int i, int j) {
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
        }
    }

    /**
     * 冒泡排序模板
     */
    public class BubbleSortTemplate {
        public void bubbleSort(int[] nums) {
            int n = nums.length;
            boolean swapped;

            for (int i = 0; i < n - 1; i++) {
                swapped = false;
                for (int j = 0; j < n - 1 - i; j++) {
                    if (nums[j] > nums[j + 1]) {
                        swap(nums, j, j + 1);
                        swapped = true;
                    }
                }
                // 如果在内层循环中没有发生交换，说明数组已经有序，提前结束
                if (!swapped) {
                    break;
                }
            }
        }

        private void swap(int[] nums, int i, int j) {
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
        }

    }
}
