package com.ohgiraffers.section03.delete;

import java.sql.Connection;

import static com.ohgiraffers.common.JDBCTemplate.*;

public class MenuService {
    public void removeMenu(int menuCode) {
        Connection con = getConnection();
        MenuRepository menuRepository = new MenuRepository();
        int result = menuRepository.deleteMenu(con, menuCode);

        if(result > 0) {
            commit(con);
            System.out.println("메뉴 삭제가 완료 되었습니다.");
        } else {
            rollback(con);
            System.out.println("삭제할 메뉴를 찾지 못했습니다.");
        }

        close(con);
    }
}