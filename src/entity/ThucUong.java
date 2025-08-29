/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package entity;

import java.util.Date;


public class ThucUong {

    private int maThucUong;
    private String tenThucUong;
    private int thanhTien;
   

   
   
    
    public ThucUong(int maThucUong, String tenThucUong, int thanhTien) {
		super();
		this.maThucUong = maThucUong;
		this.tenThucUong = tenThucUong;
		this.thanhTien = thanhTien;
	}

	
    

    public int getMaThucUong() {
		return maThucUong;
	}

	public void setMaThucUong(int maThucUong) {
		this.maThucUong = maThucUong;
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

	@Override
    public String toString() {
        return tenThucUong;
    }

}