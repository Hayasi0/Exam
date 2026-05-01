package main;

import java.util.List;

import bean.Subject;
import bean.Teacher;
import dao.SubjectDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class SubjectListAction extends Action {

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

        System.out.println(
            "teacher school = "
            + teacher.getSchool()
        );

        SubjectDao dao =
            new SubjectDao();

        List<Subject> list =
            dao.filter(
                teacher.getSchool()
            );

        System.out.println(
            "subject size = "
            + list.size()
        );

        request.setAttribute(
            "subject",
            list
        );

        return "/main/subject_list.jsp";
    }
}