package com.tcl.function;

/**
 * @Title
 * @Description Place
 * @Program function
 * @Author ex_cheng1.liu
 * @Version 1.0
 * @Date 2025-08-31 14:49
 * @Copyright Copyright (c) 2025 TCL Inc. All rights reserved
 **/
public class PlaceTest {
    /**
     * 位操作
     * 1、按位与（&）
     * 2、按位或 (|)
     * 3、按位异或 (^)
     * 4、按位取反（~）
     * 5、左移 (<<) 左移乘2
     * 6、右移 (>>) 右移除2
     * 7、无符合右移 (>>>)
     * 8、判断奇偶性
     * 9、交换两个数（不使用临时变量）
     * 10、计算绝对值
     * 11、检查两个数是否有相同符合
     * 12、快速计算2的幂次倍数
     **/
    /**
     * 位操作
     */
    public static void main(String[] args) {
        // 1、按位与（&）
        // 0101
        int a = 5;
        // 0011
        int b = 3;
        // 结果: 1，即 0011
        System.out.println(a & b);
        // 2、按位或 (|)
        // 结果: 7，即 0111
        System.out.println(a | b);
        // 3、按位异或 (^) 结果: 6，即 0110
        System.out.println(a ^ b);
        // 4、按位取反（~）结果: -6，即 1010
        System.out.println(~a);
        // 5、左移 (<<) 左移乘2 结果: 10，即 1010
        System.out.println(a << 1);
        // 6、右移 (>>) 右移除2 结果: 2，即 0010
        System.out.println(a >> 1);
        // 7、无符合右移 (>>>)
        // 11111111111111111111111111111011
        int c = -5;
        // 结果: 2147483645，即 01111111111111111111111111111101
        System.out.println(c >>> 1);
        // 8、判断奇偶性
        int n = 5;
        // 是否奇数 结果: true
        System.out.println((n & 1) == 1);
        // 是否偶数 结果: false
        System.out.println((n & 1) == 0);
        // 9、交换两个数（不使用临时变量）
        a = a ^ b;
        b = a ^ b;
        a = a ^ b;
        // 结果: 3, 5
        System.out.println(a + ", " + b);
        // 10、计算绝对值
        int absValue = (c ^ (c >> 31)) - (c >> 31);
        // 结果: 5
        System.out.println(absValue);
        // 11、检查两个数是否有相同符合
        int d = -5;
        int e = 3;
        // true 表示相同符号, false 表示不同符号
        boolean sameSign = (d ^ e) >= 0;
        // 结果: false
        System.out.println(sameSign);
        // 12、快速计算2的幂次倍数 结果: 2 ^ 3 = 8
        System.out.println(1 << 3);
    }
}
