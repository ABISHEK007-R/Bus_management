package com.wipro.bus.servlet;
import java.io.IOException;
import java.util.ArrayList;

import com.wipro.bus.bean.ScheduleBean;
import com.wipro.bus.service.Administrator;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String operation=request.getParameter("operation");
		if(operation.equals("newSchedule"))
		{
		String s=addSchedule(request);
		if(s.equals("SUCCESS"))
		{
			response.sendRedirect("success.jsp");
		}
		else {
			response.sendRedirect("errorInserting.html");
		}
		}
		if(operation.equals("viewSchedule")) {
		ArrayList<ScheduleBean> sbl = viewSchedule(request);

		if (sbl == null || sbl.isEmpty()) {
		    response.sendRedirect( "displaySchedule.jsp?msg=No matching schedules exists! Please try again!");
		} else {
		    request.setAttribute("scheduleList", sbl);

		    RequestDispatcher rd =
		            request.getRequestDispatcher("displaySchedule.jsp");
		    rd.forward(request, response);
		}
		}
	}
    public String addSchedule(HttpServletRequest request) {
    	String s=null;
    	ScheduleBean sb=new ScheduleBean();
    	sb.setScheduleId(null);
    	sb.setSource(request.getParameter("source"));
    	sb.setDestination(request.getParameter("destination"));
    	sb.setStartTime(request.getParameter("startTime"));
    	sb.setArrivalTime(request.getParameter("arrivalTime"));
        Administrator admin=new Administrator();
        try {
        s= admin.addSchedule(sb);
        }
        catch(Exception e)
        {
        	System.out.println(e);
        }
    	return s;
    }
    public ArrayList<ScheduleBean> viewSchedule(HttpServletRequest request){
    	ArrayList<ScheduleBean> sbl=null;
    	 Administrator admin=new Administrator();
    	 try {
    	 sbl=admin.viewSchedule(request.getParameter("source"),request.getParameter("destination"));
    	 }
    	 catch(Exception e) {
    		 System.out.println(e);
    	 }
         return sbl;
}
}