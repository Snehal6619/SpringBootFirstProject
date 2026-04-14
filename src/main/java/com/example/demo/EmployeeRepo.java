package com.example.demo;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository ("employeeRepo")
public class EmployeeRepo {

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	public boolean isAddNewEmployee(Employee employee) {
		int value= jdbcTemplate.update("insert into employee values(?,?,?)",new PreparedStatementSetter() {

			 @Override
					public void setValues(PreparedStatement ps) throws SQLException {
						  ps.setInt(1,employee.getId());
						  ps.setString(2,employee.getName());
						  ps.setInt(3, employee.getSal());
					}
					
				});
				return value>0?true:false;
			}
	


	public List<Employee> getAllEmployees() {

	    return jdbcTemplate.query("select * from employee", (rs, rowNum) -> {

	        Employee e = new Employee();
	        e.setId(rs.getInt("id"));
	        e.setName(rs.getString("name"));
	        e.setSal(rs.getInt("sal"));

	        return e;
	    });
	}
	
	public boolean deleteEmployeeById(int id) {

	    int value = jdbcTemplate.update("delete from employee where id=?", id);

	    return value > 0;
	}
	
}
