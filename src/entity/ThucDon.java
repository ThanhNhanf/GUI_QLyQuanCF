
package entity;

public class ThucDon {

    private String tenThucUong;
 
    private int thanhTien;
   

    public ThucDon() {
    }

    public ThucDon(String tenThucUOng, int count, int thanhTien) {
        this.tenThucUong = tenThucUong;
        this.thanhTien = thanhTien;
        
    }

    public String getTenThucUong() {
        return tenThucUong;
    }

    public void setTenThucUong(String tenThucUong) {
        this.tenThucUong = tenThucUong;
    }
    
    public int getThanhTien() {
        return thanhTien;
    }

    public void setThanhTien(int thanhTien) {
        this.thanhTien = thanhTien;
    }
}