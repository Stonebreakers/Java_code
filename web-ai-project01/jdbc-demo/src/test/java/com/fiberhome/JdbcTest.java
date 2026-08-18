package com.fiberhome;

import com.fiberhome.pojo.User;
import org.junit.jupiter.api.Test;

import java.sql.*;

public class JdbcTest {

    @Test
    public void testUpdate() throws ClassNotFoundException, SQLException {

        Class.forName("com.mysql.cj.jdbc.Driver");

        String url = "jdbc:mysql://localhost:3306/web01";
        String username = "root";
        String password = "1234";
        Connection connection = DriverManager.getConnection(url, username, password);

        Statement statement = connection.createStatement();
        int i = statement.executeUpdate("update user set age = 25 where id = 1");
        System.out.println(i);

        statement.close();
        connection.close();
    }

    @Test
    public void testSelect() throws SQLException, ClassNotFoundException {
        // 1. 加载驱动（mysql8.0+可省略，写上兼容旧版本）
        Class.forName("com.mysql.cj.jdbc.Driver");

        // 2. 数据库连接信息
        String url = "jdbc:mysql://localhost:3306/web01";
        String user = "root";
        String pwd = "1234";

        // 3. 获取连接
        try (Connection conn = DriverManager.getConnection(url, user, pwd)) {
            // 4. 编写SQL，user是关键字，加上反引号
            String sql = "select id,username,password,name,age from user where username = ? and password = ?";

            // 5. 创建PreparedStatement
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                // 给占位符赋值
                pstmt.setString(1, "daqiao");
                pstmt.setString(2, "123456");

                // 6. 执行查询，得到结果集
                try (ResultSet rs = pstmt.executeQuery()) {
                    // 7. 遍历结果集，封装为User对象
                    if (rs.next()) {
                        User user1 = new User();
                        user1.setId(rs.getInt("id"));
                        user1.setUsername(rs.getString("username"));
                        user1.setPassword(rs.getString("password"));
                        user1.setName(rs.getString("name"));
                        user1.setAge(rs.getInt("age"));

                        // 控制台输出对象
                        System.out.println("查询到的用户信息：");
                        System.out.println(user1);
                    } else {
                        System.out.println("没有匹配的用户！");
                    }
                }
            }
        }
    }
}