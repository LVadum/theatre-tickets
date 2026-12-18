package ua.ntu.theatre.web;
import jakarta.servlet.*;import java.io.IOException;
public class EncodingFilter implements Filter {public void doFilter(ServletRequest q,ServletResponse s,FilterChain c)throws IOException,ServletException{q.setCharacterEncoding("UTF-8");s.setCharacterEncoding("UTF-8");c.doFilter(q,s);}}
