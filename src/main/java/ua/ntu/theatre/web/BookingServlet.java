package ua.ntu.theatre.web;
import jakarta.servlet.annotation.WebServlet;import jakarta.servlet.http.*;import ua.ntu.theatre.dao.*;import ua.ntu.theatre.model.User;import java.io.IOException;
@WebServlet("/booking") public class BookingServlet extends BaseServlet {
 private final ShowDao shows=new ShowDao();private final TicketDao tickets=new TicketDao();
 protected void doGet(HttpServletRequest r,HttpServletResponse s)throws IOException,jakarta.servlet.ServletException{try{long id=Long.parseLong(r.getParameter("show"));r.setAttribute("show",shows.all().stream().filter(x->x.id()==id).findFirst().orElseThrow());r.setAttribute("seats",shows.seats(id));view(r,s,"seats");}catch(Exception e){s.sendError(404,"Сеанс не знайдено.");}}
 protected void doPost(HttpServletRequest r,HttpServletResponse s)throws IOException,jakarta.servlet.ServletException{try{long show=Long.parseLong(r.getParameter("show")),seat=Long.parseLong(r.getParameter("seat"));User u=(User)r.getSession().getAttribute("user");tickets.book(show,seat,u.id());flash(r,"success","Місце заброньовано. Перегляньте квиток у розділі «Мої квитки».");s.sendRedirect(r.getContextPath()+"/account/tickets");}catch(java.sql.SQLException e){r.setAttribute("error","Місце щойно зайняли або сеанс недоступний. Оновіть схему залу.");doGet(r,s);}catch(Exception e){s.sendError(400,"Перевірте вибраний сеанс і місце.");}}
}
