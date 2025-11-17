package com.ohgiraffers.section03.delete;

import java.util.Scanner;

/* 삭제할 메뉴 번호를 받아서 해당 메뉴를 삭제하는 기능
* Service, Repository로 분리해서 기능 구현
* */
public class Application {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("삭제할 메뉴 번호: ");
        int menuCode = sc.nextInt();

        MenuService menuService = new MenuService();
        menuService.removeMenu(menuCode);
    }
}