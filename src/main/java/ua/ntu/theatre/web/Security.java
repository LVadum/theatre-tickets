package ua.ntu.theatre.web;
import jakarta.servlet.http.*;import java.security.SecureRandom;import java.util.Base64;
public final class Security {private static final SecureRandom R=new SecureRandom();private Security(){}
 public static String csrf(HttpSession s){String x=(String)s.getAttribute("csrf");if(x==null){byte[]b=new byte[32];R.nextBytes(b);x=Base64.getUrlEncoder().withoutPadding().encodeToString(b);s.setAttribute("csrf",x);}return x;}
 public static boolean validCsrf(HttpServletRequest r){HttpSession s=r.getSession(false);String a=s==null?null:(String)s.getAttribute("csrf"),b=r.getParameter("_csrf");return a!=null&&a.equals(b);}
}
