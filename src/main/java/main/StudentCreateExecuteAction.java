package main;

import bean.Student;
import bean.Teacher;
import dao.StudentDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class StudentCreateExecuteAction extends Action {

    @Override
    public String execute(
        HttpServletRequest request,
        HttpServletResponse response
    ) throws Exception {

        String no =
            request.getParameter("no");

        String name =
            request.getParameter("name");

        String entYear =
            request.getParameter("entYear");

        String classNum =
            request.getParameter("classNum");

        HttpSession session =
            request.getSession();

        Teacher teacher =
            (Teacher) session.getAttribute("teacher");

        if (teacher == null) {
            return "/auth/login.jsp";
        }

        if (no == null || no.equals("")
         || name == null || name.equals("")
         || entYear == null || entYear.equals("")) {

            request.setAttribute(
                "error",
                "入力内容を確認してください"
            );

            return "/main/student_create.jsp";
        }

        StudentDao dao =
            new StudentDao();

        if (dao.get(no) != null) {

            request.setAttribute(
                "error",
                "学生番号が重複しています"
            );

            return "/main/student_create.jsp";
        }

        Student s = new Student();

        s.setNo(no);
        s.setName(name);
        s.setEntYear(
            Integer.parseInt(entYear)
        );
        s.setClassNum(classNum);
        s.setAttend(true);
        s.setSchoolCd(
            teacher.getSchool()
        );

        dao.save(s);

        return "/main/student_create_done.jsp";
    }
}