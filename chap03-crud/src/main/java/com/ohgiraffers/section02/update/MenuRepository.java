package com.ohgiraffers.section02.update;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Properties;

import static com.ohgiraffers.common.JDBCTemplate.close;

/* Repository 계층
* DBMS를 통해 수행 되는 CRUD 작업 단위의 메소드를 정의
* */
public class MenuRepository {
    public int updateMenu(Connection con, Menu menu) {
        PreparedStatement pstmt = null;
        Properties properties = new Properties();
        int result = 0;

        try {
            properties.loadFromXML(
                    new FileInputStream(
                            "src/main/java/com/ohgiraffers/mapper/MenuMapper.xml"
                    )
            );
            String sql = properties.getProperty("updateMenu");

            pstmt = con.prepareStatement(sql);

            pstmt.setString(1, menu.getMenuName());
            pstmt.setInt(2, menu.getMenuPrice());
            pstmt.setInt(3, menu.getMenuCode());

            result = pstmt.executeUpdate();

        } catch (IOException e) {
            e.printStackTrace();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close(pstmt);
        }

        return result;
    }
}
