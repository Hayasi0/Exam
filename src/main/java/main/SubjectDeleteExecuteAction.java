package main;

import bean.Subject;
import bean.Teacher;
import dao.SubjectDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class SubjectDeleteExecuteAction extends Action {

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

        Subject subject =
            new Subject();

        subject.setCd(cd);
        subject.setSchoolCd(
            teacher.getSchool()
        );

        SubjectDao dao =
            new SubjectDao();

        dao.delete(subject);

        return "/main/subject_delete_done.jsp";
    }
}