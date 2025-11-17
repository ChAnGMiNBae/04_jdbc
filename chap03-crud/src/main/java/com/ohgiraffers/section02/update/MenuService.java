package com.ohgiraffers.section02.update;

import java.sql.Connection;

import static com.ohgiraffers.common.JDBCTemplate.*;

public class MenuService {
    public void modifyMenu(Menu modifyMenu) {
        Connection con = getConnection();
        MenuRepository menuRepository = new MenuRepository();
        int result = menuRepository.updateMenu(con, modifyMenu);

        if(result > 0) {
            commit(con);
            System.out.println("해당 메뉴가 수정 완료 되었습니다.");
        } else {
            rollback(con);
            System.out.println("해당 코드로 메뉴를 찾을 수 없습니다.");
        }

        close(con);
    }
}