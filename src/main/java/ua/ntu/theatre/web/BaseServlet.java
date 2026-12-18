package ua.ntu.theatre.web;
import jakarta.servlet.*;import jakarta.servlet.http.*;import java.io.IOException;import org.slf4j.Logger;import org.slf4j.LoggerFactory;
public abstract class BaseServlet extends HttpServlet {
 protected final Logger log=LoggerFactory.getLogger(getClass());
 protected void view(HttpServletRequest r,HttpServletResponse s,String name)throws ServletException,IOException{r.setAttribute("csrf",Security.csrf(r.getSession()));r.getRequestDispatcher("/WEB-INF/views/"+name+".jsp").forward(r,s);}
 protected void flash(HttpServletRequest r,String key,String value){r.getSession().setAttribute(key,value);}
 protected String take(HttpServletRequest r,String key){Object x=r.getSession().getAttribute(key);if(x!=null)r.getSession().removeAttribute(key);return x==null?null:x.toString();}
 protected void fail(HttpServletRequest r,HttpServletResponse s,Exception e)throws IOException{log.error("Request failed",e);s.sendError(500,"Не вдалося виконати запит. Перевірте підключення до бази даних.");}
}
