package main;

import bean.Subject;
import bean.Teacher;
import dao.SubjectDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class SubjectCreateExecuteAction extends Action {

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

        if (cd != null) cd = cd.trim();
        if (name != null) name = name.trim();

        request.setAttribute("cd", cd);
        request.setAttribute("name", name);

        if (cd == null || cd.length() != 3) {

            request.setAttribute(
                "error",
                "科目コードは3文字で入力してください"
            );

            return "/main/subject_create.jsp";
        }

        SubjectDao dao =
            new SubjectDao();

        Subject old =
            dao.get(cd, teacher.getSchool());

        if (old != null) {

            request.setAttribute(
                "error",
                "科目コードが重複しています"
            );

            return "/main/subject_create.jsp";
        }

        Subject s =
            new Subject();

        s.setCd(cd);
        s.setName(name);
        s.setSchoolCd(
            teacher.getSchool()
        );

        dao.save(s);

        return "/main/subject_create_done.jsp";
    }
}