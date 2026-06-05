package com.pluralsight;


import org.apache.commons.dbcp2.BasicDataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Northwind {

    public static void main(String[] args) {

        BasicDataSource dataSource = new BasicDataSource();
        dataSource.setUrl("jdbc:mysql://localhost:3306/northwind");
        dataSource.setUsername("root");
        dataSource.setPassword("yearup26");

        String sql = """
                select
                    ProductID,
                    ProductName
                from
                    northwind. products
                """;

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet results = stmt.executeQuery();
        ){
            while(results.next()){
                int productID = results.getInt("ProductID");
                String productName = results.getString("ProductName");

                System.out.println(productID);
                System.out.println(productName);
            }
        } catch (SQLException e) {
            System.out.println("the db stuff failed");
            throw new RuntimeException(e);
        }






    }

}
