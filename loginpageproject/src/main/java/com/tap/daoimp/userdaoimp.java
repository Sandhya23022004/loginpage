package com.tap.daoimp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

import com.tap.dao.userdao;
import com.tap.model.user;
import com.tap.util.connectivity;


public class userdaoimp  implements userdao{
	String insert_query="insert into signindetails(`name`,`email`,`password`) values(?,?,?) ";
	String select_query="select password from signindetails where email= ?";
	@Override
	public int insert(user user) {
		Connection connection=connectivity.connection();
		int result=0;
		
		try {
			PreparedStatement preparestatement=connection.prepareStatement(insert_query);
			preparestatement.setString(1,user.getName());
			preparestatement.setString(2, user.getEmail());
			preparestatement.setString(3, user.getPassword());
			result=preparestatement.executeUpdate();
			
		}
		
			catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
				
		return result;
	}
	@Override
	public String getUser(String email) {
		Connection connection=connectivity.connection();
		String password1=null;
		try {
			PreparedStatement preparestatement=connection.prepareStatement(select_query);
		preparestatement.setString(1,email);
		ResultSet res=preparestatement.executeQuery();
		
		while(res.next())
		{
		
			 password1=res.getString("password");
			 System.out.print(password1);
			
	}
		}
		catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return password1;
		
		
		
		
		
		
	} 

}
