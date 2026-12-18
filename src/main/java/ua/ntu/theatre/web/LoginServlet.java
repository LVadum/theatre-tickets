package ua.ntu.theatre.web;
import jakarta.servlet.annotation.WebServlet;import jakarta.servlet.http.*;import ua.ntu.theatre.dao.UserDao;import ua.ntu.theatre.model.User;import org.mindrot.jbcrypt.BCrypt;import java.io.IOException;
@WebServlet("/login") public class LoginServlet extends BaseServlet {
 private final UserDao dao=new UserDao();
 protected void doGet(HttpServletRequest r,HttpServletResponse s)throws IOException,jakarta.servlet.ServletException{r.setAttribute("error",take(r,"error"));view(r,s,"login");}
 protected void doPost(HttpServletRequest r,HttpServletResponse s)throws IOException,jakarta.servlet.ServletException{String email=r.getParameter("email")==null?"":r.getParameter("email").trim().toLowerCase(),pass=r.getParameter("password");try{String hash=dao.passwordHash(email);if(hash==null||pass==null||!BCrypt.checkpw(pass,hash)){r.setAttribute("error","Неправильна електронна пошта або пароль.");view(r,s,"login");return;}User u=dao.byEmail(email).orElseThrow();r.getSession().invalidate();r.getSession(true).setAttribute("user",u);String next=r.getParameter("next");s.sendRedirect(r.getContextPath()+(next!=null&&next.startsWith("/")&&!next.startsWith("//")?next:"/shows"));}catch(Exception e){fail(r,s,e);}}
}
