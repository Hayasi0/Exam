package main;

import bean.Subject;
import bean.Teacher;
import dao.SubjectDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class SubjectUpdateAction extends Action {

    public String execute(
        HttpServletRequest request,
        HttpServletResponse response
    ) throws Exception {

        HttpSession session =
            request.getSession();

        Teacher teacher =
            (Teacher)session.getAttribute("teacher");

        if (teacher == null) {
            return "/auth/login.jsp";
        }

        String cd =
            request.getParameter("cd");

        SubjectDao dao =
            new SubjectDao();

        Subject subject =
            dao.get(
                cd,
                teacher.getSchool()
            );

        request.setAttribute(
            "subject",
            subject
        );

        return "/main/subject_update.jsp";
    }
}