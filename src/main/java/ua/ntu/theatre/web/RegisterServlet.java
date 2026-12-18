package ua.ntu.theatre.web;
import jakarta.servlet.annotation.WebServlet;import jakarta.servlet.http.*;import ua.ntu.theatre.dao.UserDao;import org.mindrot.jbcrypt.BCrypt;import java.io.IOException;
@WebServlet("/register") public class RegisterServlet extends BaseServlet {
 private final UserDao dao=new UserDao();
 protected void doGet(HttpServletRequest r,HttpServletResponse s)throws IOException,jakarta.servlet.ServletException{view(r,s,"register");}
 protected void doPost(HttpServletRequest r,HttpServletResponse s)throws IOException,jakarta.servlet.ServletException{String name=trim(r.getParameter("name")),email=trim(r.getParameter("email")).toLowerCase(),p=r.getParameter("password");if(name.length()<2||name.length()>120||!InputRules.validEmail(email)||!InputRules.validPassword(p)){r.setAttribute("error","Перевірте ім’я, email та пароль (10–72 символи).");view(r,s,"register");return;}try{dao.create(name,email,BCrypt.hashpw(p,BCrypt.gensalt(12)));flash(r,"success","Обліковий запис створено. Увійдіть у систему.");s.sendRedirect(r.getContextPath()+"/login");}catch(java.sql.SQLIntegrityConstraintViolationException e){r.setAttribute("error","Ця електронна пошта вже зареєстрована.");view(r,s,"register");}catch(Exception e){fail(r,s,e);}}
 private String trim(String s){return s==null?"":s.trim();}
}
