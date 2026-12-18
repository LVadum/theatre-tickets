package ua.ntu.theatre.web;
import jakarta.servlet.*;import jakarta.servlet.annotation.WebFilter;import jakarta.servlet.http.*;import ua.ntu.theatre.model.User;import java.io.IOException;
@WebFilter("/*") public class AuthFilter implements Filter {
 public void doFilter(ServletRequest rq,ServletResponse rs,FilterChain chain)throws IOException,ServletException{
  HttpServletRequest r=(HttpServletRequest)rq;HttpServletResponse s=(HttpServletResponse)rs;String path=r.getRequestURI().substring(r.getContextPath().length());
  s.setHeader("X-Content-Type-Options","nosniff");s.setHeader("X-Frame-Options","DENY");s.setHeader("Referrer-Policy","strict-origin-when-cross-origin");s.setHeader("Content-Security-Policy","default-src 'self'; style-src 'self' 'unsafe-inline'; form-action 'self'; frame-ancestors 'none'; base-uri 'self'");
  User u=(User)r.getSession().getAttribute("user");String role=null;
  if(path.startsWith("/admin/"))role="ADMIN";else if(path.startsWith("/cashier/"))role="CASHIER";else if(path.equals("/account/tickets")||path.equals("/booking")&&"POST".equalsIgnoreCase(r.getMethod()))role="AUTHENTICATED";
  if(role!=null&&(u==null||!(u.role().equals("ADMIN")||role.equals("AUTHENTICATED")||u.role().equals(role)))){if(u==null){s.sendRedirect(r.getContextPath()+"/login?next="+java.net.URLEncoder.encode(path,java.nio.charset.StandardCharsets.UTF_8));return;}s.sendError(403,"Недостатньо прав для цієї операції.");return;}
  if("POST".equalsIgnoreCase(r.getMethod())&&!Security.validCsrf(r)){s.sendError(403,"Токен форми недійсний. Оновіть сторінку.");return;}
  chain.doFilter(r,s);
 }
}
