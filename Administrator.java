package com.wipro.bus.service;
import java.util.ArrayList;

import com.wipro.bus.bean.ScheduleBean;
import com.wipro.bus.dao.ScheduleDAO;
import com.wipro.bus.util.InvalidInputException;
public class Administrator {
  public String addSchedule(ScheduleBean scheduleBean) throws  InvalidInputException{
	  String res=null;
	  if(scheduleBean==null)
	  {
		  throw new InvalidInputException("INVALID INPU");
	  }
	  else if(scheduleBean.getSource()==null||scheduleBean.getDestination()==null)
		 {
			throw new InvalidInputException("Source and Destination can't be empty"); 
		 }
	  else if(scheduleBean.getSource().equalsIgnoreCase(scheduleBean.getDestination()))
	 {
		throw new InvalidInputException("Source and Destination Same"); 
	 }
	  if(scheduleBean.getSource().length()<=1||scheduleBean.getDestination().length()<=1)
		 {
			throw new InvalidInputException("Source and Destination length must be Greater than 2"); 
		 }
	 else
	 {
		 ScheduleDAO sdao=new ScheduleDAO();
		 String id=sdao.generateID(scheduleBean.getSource(),scheduleBean.getDestination());
		 scheduleBean.setScheduleId(id);
		 res=sdao.createSchedule(scheduleBean);
	 }
	  return res;
  }
  public ArrayList<ScheduleBean> viewSchedule(String source,String destination) throws InvalidInputException {
	  ArrayList<ScheduleBean> sbl=null;
		  ScheduleDAO sdao=new ScheduleDAO();
		  sbl=sdao.viewSchedule(source, destination);
	  return sbl;
  }
}

