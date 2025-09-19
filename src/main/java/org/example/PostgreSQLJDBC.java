package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class PostgreSQLJDBC {
    public static Connection getConnection() throws Exception {
        Class.forName("org.postgresql.Driver");
        return DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/postgres", "postgres", "0000");
    }

    public static void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS COMPANY " +
                "(ID INT PRIMARY KEY NOT NULL, " +
                "NAME TEXT NOT NULL, " +
                "AGE INT NOT NULL, " +
                "ADDRESS CHAR(50), " +
                "SALARY REAL)";
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(sql);
            System.out.println("Table created successfully (or already exists).");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void insertData() {
        String sql = "INSERT INTO COMPANY (ID, NAME, AGE, ADDRESS, SALARY) " +
                "VALUES (1, 'Paul', 32, 'California', 20000.00)";
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(sql);
            System.out.println("Data inserted successfully.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void selectData() {
        String sql = "SELECT * FROM COMPANY";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                int id = rs.getInt("ID");
                String name = rs.getString("NAME");
                int age = rs.getInt("AGE");
                String address = rs.getString("ADDRESS");
                float salary = rs.getFloat("SALARY");
                System.out.println("ID: " + id + ", Name: " + name +
                        ", Age: " + age + ", Address: " + address +
                        ", Salary: " + salary);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void updateData() {
        String sql = "UPDATE COMPANY SET SALARY = 25000.00 WHERE ID = 1";
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            int rows = stmt.executeUpdate(sql);
            System.out.println("Updated " + rows + " rows.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void deleteData() {
        String sql = "DELETE FROM COMPANY WHERE ID = 1";
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            int rows = stmt.executeUpdate(sql);
            System.out.println("Deleted " + rows + " rows.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void insertMultipleRows() {
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            conn.setAutoCommit(false);

            String sql1 = "INSERT INTO COMPANY (ID,NAME,AGE,ADDRESS,SALARY) " +
                    "VALUES (1, 'Paul', 32, 'California', 20000.00);";
            stmt.executeUpdate(sql1);

            String sql2 = "INSERT INTO COMPANY (ID,NAME,AGE,ADDRESS,SALARY) " +
                    "VALUES (2, 'Allen', 25, 'Texas', 15000.00);";
            stmt.executeUpdate(sql2);

            String sql3 = "INSERT INTO COMPANY (ID,NAME,AGE,ADDRESS,SALARY) " +
                    "VALUES (3, 'Teddy', 23, 'Norway', 20000.00);";
            stmt.executeUpdate(sql3);

            String sql4 = "INSERT INTO COMPANY (ID,NAME,AGE,ADDRESS,SALARY) " +
                    "VALUES (4, 'Mark', 25, 'Rich-Mond', 65000.00);";
            stmt.executeUpdate(sql4);

            conn.commit();
            System.out.println("Records created successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        createTable();
        insertMultipleRows();
        insertData();
        selectData();
        updateData();
        selectData();
        deleteData();
        selectData();
    }
}
