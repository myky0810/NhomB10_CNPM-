package connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBContext {
    // Hàm lấy kết nối dựa vào Miền (Bắc, Trung, Nam) và Chế độ (Cập nhật hay Chỉ đọc)
    
    public static Connection getConnection(String mien, boolean isUpdate) throws SQLException {
    try {
        Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
    } catch (ClassNotFoundException e) {
        e.printStackTrace();
    }

    String url = "";
    String user = "";
    String pass = "";

    if (mien.equals("Miền Bắc")) {
        if (isUpdate) {
            url = "jdbc:sqlserver://csdlpt2026.mssql.somee.com:1433;databaseName=QLSV_LOP;encrypt=false;";
            user = "hoang010416_SQLLogin_1";
            pass = "5chj2b5c9c";
        } else {
            url = "jdbc:sqlserver://csdl_mb_read.mssql.somee.com:1433;databaseName=QLSV_SINHVIEN_BACKUP;encrypt=false;";
            user = "trankiet123_SQLLogin_1";
            pass = "bu7qpmns16";
        }
    } 
    else if (mien.equals("Miền Trung")) {
        if (isUpdate) {
            url = "jdbc:sqlserver://csdl_mt_update.mssql.somee.com:1433;databaseName=csdl_mt_update;encrypt=false;";
            user = "huyptmtupdate_SQLLogin_1";
            pass = "y4t5yoqhid";
        } else {
            url = "jdbc:sqlserver://csdl_mt_read.mssql.somee.com:1433;databaseName=csdl_mt_read;encrypt=false;";
            user = "huyptmtread_SQLLogin_1";
            pass = "vw1c5ex5c4";
        }
    } 
    else if (mien.equals("Miền Nam")) {
        if (isUpdate) {
            url = "jdbc:sqlserver://localhost;instanceName=SQLDEV;databaseName=DB1;encrypt=false;";
            user = "hoangnguyen"; 
            pass = "123";
        } else {
            url = "jdbc:sqlserver://192.168.1.50:1433;databaseName=DB2;encrypt=false;";
            user = "kiet123";
            pass = "123";
        }
    }

    return DriverManager.getConnection(url, user, pass);
}
}