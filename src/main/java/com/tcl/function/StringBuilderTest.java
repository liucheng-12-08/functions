package com.tcl.function;

/**
 * @Title
 * @Description StringBuilderTest
 * @Program function
 * @Author ex_cheng1.liu
 * @Version 1.0
 * @Date 2025-08-31 11:07
 * @Copyright Copyright (c) 2025 TCL Inc. All rights reserved
 **/
public class StringBuilderTest {
    /**
     * StringBuilder函数操作
     */
    public static void main(String[] args) {
        // 1、连接字符串 结果: Hello World
        StringBuilder sb = new StringBuilder();
        sb.append("Hello");
        sb.append(" ");
        sb.append("World");
        System.out.println(sb.toString());
        // 2、插入字符串 结果: Hellinserto World
        sb.insert(4, "insert");
        System.out.println(sb.toString());
        // 3、替换字符串 结果: Helljavao World
        sb.replace(4, 10, "java");
        System.out.println(sb.toString());
        // 4、反转字符 结果: dlroW oavajlleH
        sb.reverse();
        System.out.println(sb.toString());
        // 5、提取子字符串 结果: lr
        System.out.println(sb.substring(1,3));
        // 6、修改指定位置的字符 结果: dTroW oavajlleH
        sb.setCharAt(1, 'T');
        System.out.println(sb.toString());
        // 7、获取长度 结果: 15
        System.out.println(sb.length());
        // 8、获取容量 结果: 34
        System.out.println(sb.capacity());
        // 9、获取指定位置的字符 结果: T
        System.out.println(sb.charAt(1));
        // 10、转换为字符串 结果: dTroW oavajlleH
        System.out.println(sb.toString());
        // 11、设置长度 结果: dTroW
        sb.setLength(5);
        System.out.println(sb.toString());
    }
}
