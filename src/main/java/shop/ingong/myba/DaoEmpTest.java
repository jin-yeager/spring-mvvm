package shop.ingong.myba;

import java.util.ArrayList;

public class DaoEmpTest {
	public static void main(String[] args) {
		DaoEmp de = new DaoEmp();
		int cnt = de.selectList().size();
		System.out.println(cnt);
		
		
	}
}
