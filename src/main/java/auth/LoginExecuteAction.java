package auth;

import bean.Teacher;
import dao.TeacherDAO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tool.Action;

public class LoginExecuteAction extends Action {

    @Override
    public String execute(
        HttpServletRequest req,
        HttpServletResponse res
    ) throws Exception {

        String id = req.getParameter("id");
        String password = req.getParameter("password");

        TeacherDAO dao = new TeacherDAO();
        Teacher teacher =
            dao.findByIdAndPassword(id, password);

        if (teacher != null) {

            req.getSession()
               .setAttribute("teacher", teacher);

            return "Menu.action";

        } else {

            req.setAttribute(
                "error",
                "IDまたはパスワードが正しくありません"
            );

            return "login.jsp";
        }
    }
}