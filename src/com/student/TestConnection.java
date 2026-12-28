package com.student;
import java.sql.Connection;
public class TestConnection {
public static void main(String[]args) {
	Connection con = DBConnection.getConncetion();
	if (con != null) {
		System.out.println("JDBC Connection Successfully!");
	}else {
		System.out.println("Connection Failed");
	}
	}
}

