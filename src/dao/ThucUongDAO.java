package dao;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import ConnectDB.DBUtility;
import entity.ThucUong;


public class ThucUongDAO {
    
    private static ThucUongDAO instance;
    
    public ThucUongDAO() {
    }
    
    public static ThucUongDAO getInstance() {
        if (instance == null) {
            instance = new ThucUongDAO();
        }
        return instance;
    }
    
    public List<ThucUong> GetListThucUong() {
        List<ThucUong> tu = new ArrayList<ThucUong>();
        Connection con = DBUtility.openConnection();
        try {
            PreparedStatement pstmt = con.prepareStatement("SELECT * FROM ThucUong");
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
            	ThucUong tu1 = new ThucUong(rs.getInt(1), rs.getString(2), rs.getInt(3));
               tu.add(tu1);
            }
        } catch (SQLException ex) {
            Logger.getLogger(ThucUongDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return tu;
    }
}