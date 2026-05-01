package auth;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tool.Action;

public class MenuAction extends Action {

    @Override
    public String execute(
        HttpServletRequest request,
        HttpServletResponse response
    ) throws Exception {

        return "/auth/menu.jsp";
    }
}