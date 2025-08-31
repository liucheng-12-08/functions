package com.tcl.function;

import java.util.Arrays;

/**
 * @Title
 * @Description StingFunctionTest
 * @Program function
 * @Author ex_cheng1.liu
 * @Version 1.0
 * @Date 2025-08-31 11:05
 * @Copyright Copyright (c) 2025 TCL Inc. All rights reserved
 **/
public class StingFunctionTest {
    /**
     * 字符串函数操作
     */
    public static void main(String[] args) {
        // 字面量
        String str1 = "Hello";
        // 使用构造函数
        String str2 = new String("World");
        // 1、字符串长度 结果: 5
        System.out.println(str1.length());
        // 2、获取第一个字符串 结果: W
        System.out.println(str2.charAt(0));
        // 3、内容比较 结果: false
        System.out.println(str1.equals(str2));
        // 4、忽略大小写比较 结果: false
        System.out.println(str1.equalsIgnoreCase(str2));
        // 5、获取字符串 结果: el
        System.out.println(str1.substring(1, 3));
        // 6、查找子串索引 结果: 2
        System.out.println(str1.indexOf("ll"));
        // 7、查找最后一个子串的索引 结果: 3
        System.out.println(str1.lastIndexOf("l"));
        // 8、转换为大写 结果: HELLO
        System.out.println(str1.toUpperCase());
        // 9、转换为小写 结果: hello
        System.out.println(str1.toLowerCase());
        // 10、字符串替换 结果: Heppo
        System.out.println(str1.replace("l", "p"));
        // 结果: Heppo
        System.out.println(str1.replaceAll("l", "p"));
        // 11、字符串分割 结果: [a, b, c]
        String[] split = "a,b,c".split(",");
        System.out.println(Arrays.toString(split));
        // 12、字符串连接 结果: a,b,c
        System.out.println(String.join(",", "a", "b", "c"));
        StringBuilder sb = new StringBuilder();
        sb.append(str1).append(str2);
        // 结果: HelloWorld
        System.out.println(sb.toString());
        // 13、字符串反转 结果: dlroWolleH
        System.out.println(sb.reverse().toString());
        // 14、去除空白 结果: Hello
        System.out.println("  Hello  ".trim());
        // 15、转换为字符串数组 结果: [H, e, l, l, o]
        char[] charArray = str1.toCharArray();
        System.out.println(Arrays.toString(charArray));
        // 16、计算字符之间的差值 结果: 49
        System.out.println('a' - '0');
        // 结果: 2
        System.out.println('c' - 'a');
    }
}
