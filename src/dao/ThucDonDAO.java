package dao;


import entity.ThucDon;
import entity.ThucUong;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import ConnectDB.DBUtility;


public class ThucDonDAO {

    private static ThucDonDAO instance;

    public ThucDonDAO() {
    }

    public static ThucDonDAO getInstance() {
        if (instance == null) {
            instance = new ThucDonDAO();
        }
        return instance;
    }

    public static void setInstance(ThucDonDAO instance) {
    	ThucDonDAO.instance = instance;
    }

    public List<ThucDon> GetListMenuByTableId(int id) {
        List<ThucDon> list = new ArrayList<ThucDon>();
        Connection con = DBUtility.openConnection();
        try {
        	 PreparedStatement pstmt = con.prepareStatement("SELECT ThucUong.tenThucUong, CTHD.soLuong, ThucUong.thanhTien, CTHD.soLuong*ThucUong.thanhTien AS tongTien FROM CTHD, HoaDon, ThucUong WHERE CTHD.maHoaDon = HoaDon.maHoaDon AND CTHD.maHoaDon = ThucUong.maThucUong AND HoaDon.tinhTrang = 0 AND CTHD.maBan = ?");
             pstmt.setInt(1, id);
             ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
            	ThucDon tu = new ThucDon(rs.getString(1), rs.getInt(2), rs.getInt(3));
                list.add(tu);
            }
        } catch (SQLException ex) {
            Logger.getLogger(ThucDonDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return list;
    }
}