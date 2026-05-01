package main;

import bean.Student;
import dao.StudentDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tool.Action;

public class StudentUpdateAction extends Action {

    public String execute(
        HttpServletRequest request,
        HttpServletResponse response
    ) throws Exception {

        String no = request.getParameter("no");

        StudentDao dao = new StudentDao();

        Student student = dao.get(no);

        request.setAttribute("student", student);

        return "/main/student_update.jsp";
    }
}