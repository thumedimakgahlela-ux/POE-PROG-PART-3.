/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 *
 * @author Thumedi
 */
public class UnitTest {
    
    private Module module;
    
    
       @BeforeEach
  public void setUp() {
        module = new Module();
        module.setFirstName = "Test";
        module.surname = "User";
    }

   public void setValidDefaults() {
        module.Username = "kyl_1";
        module.Password = "Ch&&sec@ke99!";
        module.Cellphone = "+27838968976";
    }

    @Test
   public void testLoginStatus_Success(String Username , String Password) {
    return Username.equals("user") && Password.equals("pass");

       
    }

    @Test
   public void testLoginStatus_Failure() {
        String expected = "A failed login\nUsername or Password incorrect, please try again.";
        assertEquals(expected, module.returnLoginStatus());
    }

    @Test
   public void testUsernameValid() {
     Module module = new Module ();
     module.Username = "ab_c";
     assertTrue(module.checkUsername());
     
     }
      
    }

    @Test
   public void testUsernameInvalid_NoUnderscore() {
        module.Username = "abcde";
        assertFalse(module.checkUsername());
    }

    @Test
 public void testUsernameInvalid_TooLong() {
        module.Username = "abcdef";
        assertFalse(module.checkUsername());
    }

    @Test
   public void testPasswordValidComplexity() {
        module.Password = "Abc@1234";
        assertTrue(module.checkPasswordComplexity());
    }

    @Test
   public void testPasswordInvalid_MissingUpper() {
        module.Password = "abc@1234";
        assertFalse(module.checkPasswordComplexity());
    }

    @Test
  public  void testPasswordInvalid_MissingDigit() {
        module.Password = "Abc@defg";
        assertFalse(module.checkPasswordComplexity());
    }

    @Test
   public void testPasswordInvalid_MissingSpecial() {
        module.Password = "Abc12345";
        assertFalse(methods.checkPasswordComplexity());
    }

    @Test
  public void testCellPhoneValid() {
        module.cellPhone = "+27838968976";
        assertTrue(module.checkCellPhone());
    }

    @Test
   public void testCellPhoneInvalid_MissingPlus() {
        module.cellPhone = "27838968976";
        assertFalse(module.checkCellPhone());
    }

    @Test
  public void testRegisterUser_AllValid() {
        setValidDefaults();
        String result = module.registerUser();
        assertTrue(result.contains("Username successfully captured"));
        assertTrue(result.contains("Password successfully captured"));
        assertTrue(result.contains("Cell phone number successfully added"));
    }

    @Test
  public void testRegisterUser_InvalidUsername() {
        module.Username = "kyle";
        module.Password = "Ch&&sec@ke99!";
        module.cellPhone = "+27838968976";
        String result = module.registerUser();
        assertEquals("Username is not correctly formatted, please ensure that your username contains an underscore and is no more than 5 characters in length.", result);
    }

    @Test
   public void testRegisterUser_InvalidPassword() {
        module.userName = "kyl_1";
        module.password = "password";
        module.cellPhone = "+27838968976";
        String result = module.registerUser();
        assertEquals("Password is not correctly formatted, please ensure that the password contains at least 8 characters, a capital letter, a number, and a special character.", result);
    }

    @Test
   public void testRegisterUser_InvalidPhone() {
        module.userName = "kyl_1";
        module.password = "Ch&&sec@ke99!";
        module.cellPhone = "0831234567";
        String result = module.registerUser();
        assertTrue(result.contains("Cell phone number incorrectly formatted"));
    }

    @Test
   public void testLoginFailsDueToWrongCellPhone() {
        setValidDefaults();
        module.enteredUserName = "kyl_1";
        module.enteredPassword = "Ch&&sec@ke99!";
        module.enteredCell = "+27831111111"; // Mismatch
        assertFalse(module.loginUser());
    }
}
