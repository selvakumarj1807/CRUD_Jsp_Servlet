package web;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import Dao.CourseDao;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Course;

@WebServlet("/CourseServlet")
public class CourseServlet extends HttpServlet{
	private static final long serialVersionUID = 1L;
	
	private CourseDao dao;
	
    public CourseServlet() throws ClassNotFoundException, SQLException {
        super();
        // TODO Auto-generated constructor stub
        
        dao = new CourseDao();
    }
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		// response.getWriter().append("Served at: ").append(request.getContextPath());		

		List<Course> courses = dao.getAllCourses();
		
		System.out.println(courses.size());
		
		request.setAttribute("courses", courses);
		
		RequestDispatcher view = request.getRequestDispatcher("view.jsp");
		
		view.forward(request, response);
	}



}
