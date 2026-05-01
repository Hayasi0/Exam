package main;

import bean.Subject;
import bean.Teacher;
import dao.SubjectDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class SubjectUpdateExecuteAction extends Action {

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

        String name =
            request.getParameter("name");

        if (name == null || name.trim().isEmpty()) {

            Subject subject =
                new Subject();

            subject.setCd(cd);
            subject.setName(name);
            subject.setSchoolCd(
                teacher.getSchool()
            );

            request.setAttribute(
                "subject",
                subject
            );

            request.setAttribute(
                "error",
                "このフィールドを入力してください"
            );

            return "/main/subject_update.jsp";
        }

        Subject subject =
            new Subject();

        subject.setCd(cd);
        subject.setName(name);
        subject.setSchoolCd(
            teacher.getSchool()
        );

        SubjectDao dao =
            new SubjectDao();

        dao.update(subject);

        return "/main/subject_update_done.jsp";
    }
}
