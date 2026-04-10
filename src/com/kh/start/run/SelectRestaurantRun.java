package com.kh.start.run;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SelectRestaurantRun {

	public static void main(String[] args) {
		
		Connection conn = null;
		Statement stmt = null;
		ResultSet rset = null;
		
		String sql = """
						SELECT 	RESTAURANT_ID,
								RESTAURANT_NAME,
								RESTAURANT_ADDRESS,
								BUSINESS_DAYS,
								BUSINESS_HOURS,
								OPEN_DATE
							FROM RESTAURANT
							ORDER BY RESTAURANT_ID
					""";
		
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			conn = DriverManager.getConnection("jdbc:oracle:thin:@127.0.0.1:1521:XE",
										"C##SG",
										"SG");
			
			stmt = conn.createStatement();
			
			rset = stmt.executeQuery(sql);
			
			while(rset.next()) {
				String restaurantId = rset.getString("RESTAURANT_ID");
				String restaurantName = rset.getString("RESTAURANT_NAME");
				String restaurantAddress = rset.getString("RESTAURANT_ADDRESS");
				String businessDay = rset.getString("BUSINESS_DAYS");
				String businessHour = rset.getString("BUSINESS_HOURS");
				String openDate = rset.getString("OPEN_DATE");
				
				System.out.println("번호 : " + restaurantId);
				System.out.println("음식점 : " + restaurantName);
				System.out.println("주소 : " + restaurantAddress);
				System.out.println("영업일 : " + businessDay);
				System.out.println("영업시간 : " + businessHour);
				System.out.println("개업일 : " + openDate);
				
				System.out.println();
			}
			
			
			
			
			
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				if(rset != null && !rset.isClosed()) rset.close();
				if(stmt != null && !stmt.isClosed()) stmt.close();
				if(conn != null && !conn.isClosed()) conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
