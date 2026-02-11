package com.bufferzero;

public class MainArray {
    public static void main(String[] args) {
        CustomPush list = new CustomPush();
        list.add(43); // 0
        list.add(23); // 1
        list.add(32); // 2
        list.add(89); // 3
        list.add(12); // 4
        list.add(90); // 5
        System.out.println(list);
        list.delete(1);
        System.out.println(list);
    }
}
