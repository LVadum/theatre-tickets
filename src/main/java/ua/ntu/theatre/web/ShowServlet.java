package ua.ntu.theatre.web;
import jakarta.servlet.annotation.WebServlet;import jakarta.servlet.http.*;import ua.ntu.theatre.dao.*;import java.io.IOException;
@WebServlet("/shows") public class ShowServlet extends BaseServlet {
 private final ShowDao shows=new ShowDao();private final PlayDao plays=new PlayDao();
 protected void doGet(HttpServletRequest r,HttpServletResponse s)throws IOException,jakarta.servlet.ServletException{try{String q=r.getParameter("q"),d=r.getParameter("date");r.setAttribute("q",q==null?"":q);r.setAttribute("date",d==null?"":d);r.setAttribute("shows",shows.search(q,d));r.setAttribute("plays",plays.search(q));r.setAttribute("success",take(r,"success"));view(r,s,"shows");}catch(Exception e){fail(r,s,e);}}
}
