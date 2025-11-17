package com.ohgiraffers.section01.statement;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

import static com.ohgiraffers.common.JDBCTemplate.close;
import static com.ohgiraffers.common.JDBCTemplate.getConnection;

/* 사번을 Scanner로 입력 받아서 사원의 정보를 출력하는 프로그램 작성
* 출력할 사원의 정보 : emp_id, enp_name, salary
* 없는 사번이면 "해당 사원의 조회 결과가 없습니다." 출력
* */
public class Application2 {
    public static void main(String[] args) {
        Connection con = getConnection();
        Statement stmt = null;
        ResultSet rset = null;
        Scanner sc = new Scanner(System.in);
        System.out.print("조회할 사번 입력 : ");
        int empId = sc.nextInt();

        try {
            stmt = con.createStatement();
            rset = stmt.executeQuery(
                    "select emp_id, emp_name, salary from employee where emp_id=" + empId
            );
            if(rset.next()) {
                String empName = rset.getString("emp_name");
                int salary = rset.getInt("salary");
                System.out.println(empId + " " + empName + " " + salary);
            } else {
                System.out.println("해당 사원의 조회 결과가 없습니다.");
            }
        } catch (SQLException e) {
            throw  new RuntimeException(e);
        } finally {
            close(rset);
            close(stmt);
            close(con);
        }
    }
}
