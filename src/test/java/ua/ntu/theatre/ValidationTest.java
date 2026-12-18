package ua.ntu.theatre;
import org.junit.jupiter.api.Test;import static org.junit.jupiter.api.Assertions.*;import ua.ntu.theatre.web.InputRules;import org.mindrot.jbcrypt.BCrypt;
class ValidationTest {
 @Test void emailMustHaveValidShape(){assertTrue(InputRules.validEmail("viewer@example.org"));assertFalse(InputRules.validEmail("not-an-email"));}
 @Test void passwordMustMeetLengthBounds(){assertTrue(InputRules.validPassword("correct horse battery"));assertFalse(InputRules.validPassword("short"));assertFalse(InputRules.validPassword("x".repeat(73)));}
 @Test void playFieldsAreValidatedOnTheServer(){assertTrue(InputRules.validPlay("Лісова пісня","Леся Українка","Драма",120,12));assertFalse(InputRules.validPlay("","Автор","Драма",120,12));assertFalse(InputRules.validPlay("Назва","Автор","Драма",10,12));assertFalse(InputRules.validPlay("Назва","Автор","Драма",120,10));}
 @Test void demoAccountHashMatchesDocumentedPassword(){assertTrue(BCrypt.checkpw("demo123","$2a$10$EQ/ZyHZ6EPIuLgyCsp62SuBOcUZBdnHbhankj86UlwxaG70PYphJa"));}
}
