package auth;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tool.Action;

public class LoginAction extends Action {

    @Override
    public String execute(
        HttpServletRequest req,
        HttpServletResponse res
    ) throws Exception {

        return "/auth/login.jsp";
    }
}