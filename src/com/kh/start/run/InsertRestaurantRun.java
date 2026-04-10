package com.kh.start.run;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class InsertRestaurantRun {

	public static void main(String[] args) {
		Connection conn = null;
		Statement stmt = null;
		int result = 0;
		
		Scanner sc = new Scanner(System.in);
		System.out.println("RESTAURANT_ID를 입력해주세요 > ");
		String restaurantId = sc.nextLine();
		System.out.println("RESTAURANT_NAME를 입력해주세요 > ");
		String restaurantName = sc.nextLine();
		System.out.println("RESTAURANT_ADDRESS를 입력해주세요 > ");
		String restaurantAddress = sc.nextLine();
		System.out.println("BUSINNESS_DAY를 입력해주세요 > ");
		String businnessDay = sc.nextLine();
		System.out.println("BUSINNESS_HOUR를 입력해주세요 > ");
		String businnessHour = sc.nextLine();
		System.out.println("OPEN_DATE를 입력해주세요 > ");
		String openDate = sc.nextLine();
		
		String sql = null;
		StringBuilder sb = new StringBuilder();
		sb.append("INSERT INTO RESTAURANT VALUES(");
		sb.append("'" + restaurantId + "', ");
		sb.append("'" + restaurantName + "', ");
		sb.append("'" + restaurantAddress + "', ");
		sb.append("'" + businnessDay + "', ");
		sb.append("'" + businnessHour + "', ");
		sb.append("TO_DATE('"+openDate +"','YYYY-MM-DD'))");
		
		sql = sb.toString();
		
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			conn = DriverManager.getConnection("jdbc:oracle:thin:@127.0.0.1:1521:XE",
										"C##SG",
										"SG");
			
			conn.setAutoCommit(false);
			
			stmt = conn.createStatement();
			
			result = stmt.executeUpdate(sql);
			
			
			if(result >0) conn.commit();
			
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			try {
				stmt.close();
				conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
			sc.close();
		}
		
		
		
		
		
		
		
		
		
		
	}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
