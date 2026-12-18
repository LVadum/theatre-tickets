package ua.ntu.theatre.web;
import java.util.Set;
public final class InputRules {
 private InputRules(){}
 public static boolean validEmail(String email){return email!=null&&email.length()<=190&&email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");}
 public static boolean validPassword(String value){return value!=null&&value.length()>=10&&value.length()<=72;}
 public static boolean validPlay(String title,String author,String genre,int duration,int age){return title!=null&&!title.isBlank()&&title.length()<=180&&author!=null&&!author.isBlank()&&author.length()<=150&&genre!=null&&!genre.isBlank()&&genre.length()<=80&&duration>=20&&duration<=360&&Set.of(0,6,12,16,18).contains(age);}
}
