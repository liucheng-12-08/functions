package com.tcl.function;

import java.util.Random;

/**
 * @Title
 * @Description MathsTest
 * @Program function
 * @Author ex_cheng1.liu
 * @Version 1.0
 * @Date 2025-08-31 14:48
 * @Copyright Copyright (c) 2025 TCL Inc. All rights reserved
 **/
public class MathsTest {
    /**
     * 数学操作
     *  1、最大值
     * 2、最小值
     * 3、绝对值
     * 4、向下取整
     * 5、向上取整
     * 6、四舍五入取整
     * 7、幂次方
     * 8、平方根
     * 9、随机数生成
     * 10、生成 0 到 9 之间的整数随机数
     * 11、random类
     * 12、生成 0 到 9 之间的整数随机数
     * 13、生成任意整数随机数
     */
    /**
     * 数学操作
     */
    public static void main(String[] args) {
        // 1、最大值 结果: 20
        System.out.println(Math.max(10, 20));
        // 2、最小值 结果: 10
        System.out.println(Math.min(10, 20));
        // 3、绝对值 结果: 10
        System.out.println(Math.abs(-10));
        // 4、向下取整 结果: 3.0
        System.out.println(Math.floor(3.7));
        // 5、向上取整 结果: 4.0
        System.out.println(Math.ceil(3.2));
        // 6、四舍五入取整 结果: 4
        System.out.println(Math.round(3.5));
        // 7、幂次方 结果: 8.0
        System.out.println(Math.pow(2, 3));
        // 8、平方根 结果: 4.0
        System.out.println(Math.sqrt(16));
        // 9、随机数生成 结果: 0.0 到 1.0 之间的随机数 结果: 0.7846350296500209
        System.out.println(Math.random());
        // 10、生成 0 到 9 之间的整数随机数 结果: 1
        System.out.println((int) (Math.random() * 10));
        // 11、random类
        Random random = new Random();
        // 12、生成 0 到 9 之间的整数随机数 结果: 6
        System.out.println(random.nextInt(10));
        // 13、生成任意整数随机数 结果: -840368123
        System.out.println(random.nextInt());
    }
}
