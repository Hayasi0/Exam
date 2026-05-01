package auth;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class LogoutAction extends Action {

    public String execute(
        HttpServletRequest request,
        HttpServletResponse response
    ) throws Exception {

        if(request.getMethod().equals("POST")){

            HttpSession session =
                request.getSession(false);

            if(session != null){
                session.invalidate();
            }

            request.setAttribute("done", "yes");
        }

        return "/auth/logout.jsp";
    }
}