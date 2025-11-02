package util;

import db.DBConnection;

import java.sql.PreparedStatement;

public class CrudUtil {
    public static <T> T execute(String sql, Object... args){
        PreparedStatement psTm = DBConnection.getInstance().getConnection().prepareStatement(sql);
    }
}
