package com.tcl.function;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @Title
 * @Description ArrayListTest
 * @Program function
 * @Author ex_cheng1.liu
 * @Version 1.0
 * @Date 2025-08-31 14:29
 * @Copyright Copyright (c) 2025 TCL Inc. All rights reserved
 **/
public class ArrayListTest {
    /**
     * 数组函数操作
     */
    public static void main(String[] args) {
        // 1、创建数组
        // 创建一个长度为5的整数数组，默认初始化为0
        int[] arr1 = new int[5];
        // 创建并初始化数组
        int[] arr2 = {1, 2, 3, 4, 5};
        // 创建数组
        int[] arr3 = new int[]{3, 1, 2, 4, 5};
        // 2、创建一个二维数组
        int[][] matrix1 = new int[3][3];
        // 初始化二维数组
        int[][] matrix2 = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        // 初始化二维数组
        int[][] matrix3 = new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        // 3、获取数组的长度 结果: 3
        System.out.println(matrix1.length);
        // 结果: 3
        System.out.println(matrix1[0].length);
        // 4、访问数组元素 结果: 0
        System.out.println(arr1[0]);
        // 5、修改数组 结果: [10, 2, 3, 4, 5]
        arr2[0] = 10;
        System.out.println(Arrays.toString(arr2));
        // 6、遍历数组
        for (int i = 0; i < arr3.length; i++) {
            // System.out.println(arr3[i]);
        }
        // 7、增强for循环遍历
        for (int num : arr1) {
            // System.out.println(num);
        }
        // 8、遍历二维数组
        for (int i = 0; i < matrix2.length; i++) {
            for (int j = 0; j < matrix2[i].length; j++) {
                // System.out.println(matrix2[i][j]);
            }
        }
        // 9、数组转字符串 结果: [[I@619713e5, [I@708f5957, [I@68999068]
        System.out.println(Arrays.toString(matrix3));
        // 10、数组填充 结果: [1, 1, 1, 1, 1]
        Arrays.fill(arr1, 1);
        System.out.println(Arrays.toString(arr1));
        // 11、数组排序 结果:[1, 2, 3, 4, 5]
        Arrays.sort(arr3);
        System.out.println(Arrays.toString(arr3));
        // 12、在排序数组中查找元素 结果: 1
        System.out.println(Arrays.binarySearch(arr3, 2));
        // 13、复制数组 结果: [1, 2, 3, 4, 5]
        int[] copyArr = Arrays.copyOf(arr3, 5);
        System.out.println(Arrays.toString(copyArr));
        // 14、复制数组的子范围 结果: [2, 3]
        int[] subArr = Arrays.copyOfRange(arr3, 1, 3);
        System.out.println(Arrays.toString(subArr));
        // 15、两个数组是否相等 结果: true
        System.out.println(Arrays.equals(arr3, copyArr));
        // 16、数组转换为列表 结果: [1, 2, 3]
        Integer[] arr4 = {1, 2, 3};
        List<Integer> list = Arrays.asList(arr4);
        System.out.println(list);
        // 17、列表转换为数组 结果: [1, 2, 3]
        List<Integer> list2 = new ArrayList<>(Arrays.asList(1, 2, 3));
        Integer[] newArray = list2.toArray(new Integer[0]);
        System.out.println(Arrays.toString(newArray));
    }
}
