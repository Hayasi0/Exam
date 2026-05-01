package main;

import bean.Student;
import dao.StudentDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tool.Action;

public class StudentUpdateExecuteAction extends Action {

    public String execute(
        HttpServletRequest request,
        HttpServletResponse response
    ) throws Exception {

        String no = request.getParameter("no");
        String name = request.getParameter("name");
        String entYear = request.getParameter("entYear");
        String classNum = request.getParameter("classNum");

        boolean attend =
            request.getParameter("attend") != null;

        Student s = new Student();

        s.setNo(no);
        s.setName(name);
        s.setEntYear(Integer.parseInt(entYear));
        s.setClassNum(classNum);
        s.setAttend(attend);

        StudentDao dao = new StudentDao();
        dao.update(s);

        return "/main/student_update_done.jsp";
    }
}