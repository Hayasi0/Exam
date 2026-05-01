package main;

import java.util.List;

import bean.Student;
import bean.Teacher;
import dao.StudentDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class StudentListAction extends Action {

    @Override
    public String execute(
        HttpServletRequest request,
        HttpServletResponse response
    ) throws Exception {

        HttpSession session =
            request.getSession();

        Teacher teacher =
            (Teacher) session.getAttribute("teacher");

        if (teacher == null) {
            return "/auth/login.jsp";
        }

        String entYear =
            request.getParameter("entYear");

        String classNum =
            request.getParameter("classNum");

        boolean isAttend =
            request.getParameter("isAttend") != null;

        StudentDao dao = new StudentDao();

        List<Student> list =
            dao.filter(
                teacher.getSchool(),
                entYear,
                classNum,
                isAttend
            );

        request.setAttribute("student", list);

        return "/main/student_list.jsp";
    }
}