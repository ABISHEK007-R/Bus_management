package com.wipro.bus.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.wipro.bus.bean.ScheduleBean;
import com.wipro.bus.util.DBUtil;
public class ScheduleDAO {
public String createSchedule(ScheduleBean scheduleBean)
{
	String s="FAIL";
	try {
		Connection con=DBUtil.getDBConnection();
		String qurey="insert into schedule_tbl values(?,?,?,?,?)";
		PreparedStatement ps=con.prepareStatement(qurey);
		ps.setString(1,scheduleBean.getScheduleId());
		ps.setString(2,scheduleBean.getSource());
		ps.setString(3,scheduleBean.getDestination());
		ps.setString(4,scheduleBean.getStartTime());
		ps.setString(5,scheduleBean.getArrivalTime());
		if(ps.executeUpdate()==1) {
			s="SUCCESS";
		}
		
		}
	catch(Exception e)
	{
		System.out.println(e);
	}
	return s;
}
public String generateID(String source,String destination) {
	String res=null;
	try {
		Connection con=DBUtil.getDBConnection();
	String s="";
	s=source.charAt(0)+""+source.charAt(1)+""+destination.charAt(0)+""+destination.charAt(1);
	s=s.toUpperCase();
	String q="select schedule_seq.nextval from dual";
	PreparedStatement ps=con.prepareStatement(q);
	ResultSet rs = ps.executeQuery();
	while(rs.next()) {
		res=s+rs.getString(1);
	}
	}
	catch(Exception e) {
		System.out.println(e);
	}
	return res;
	
}
public ArrayList<ScheduleBean> viewSchedule(String source,String destination){
	ArrayList<ScheduleBean> sbl=new ArrayList<ScheduleBean>();
	try {
		Connection con=DBUtil.getDBConnection();
		String q="select * from Schedule_tbl where source=? and destination=?";
		PreparedStatement ps=con.prepareStatement(q);
		ps.setString(1,source);
		ps.setString(2, destination);
		ResultSet rs = ps.executeQuery();
		while(rs.next()) {
			ScheduleBean sb=new ScheduleBean();
			sb.setScheduleId(rs.getString(1));
			sb.setSource(rs.getString(2));
			sb.setDestination(rs.getString(3));
			sb.setStartTime(rs.getString(4));
			sb.setArrivalTime(rs.getString(5));
			sbl.add(sb);
		}
	}
	catch(Exception e) {
		System.out.println(e);
	}
	return sbl;
	
}
}
