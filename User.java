import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.regex.Pattern;

public class User {
   private  String UserName ;
    private String PassWord;
    private String Role;
    private boolean InLogged;

    public User(String userName, String passWord, String role) {
        this.UserName = userName;
       this.PassWord = encrypted(passWord);
        this.Role = role;
       this.InLogged = false;
    }

    public String getUserName() {
        return UserName;
    }

    public void setUserName(String userName) {
        UserName = userName;
    }

    public String getPassWord() {
        return PassWord;
    }

    public void setPassWord(String passWord) {
        PassWord = passWord;
    }

    public String getRole() {
        return Role;
    }

    public void setRole(String role) {
        Role = role;
    }

    public boolean isInLogged() {
        return InLogged;
    }

    public void setInLogged(boolean inLogged) {
        InLogged = inLogged;
    }

    public String encrypted(String passWord){
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] hash =messageDigest.digest(passWord.getBytes());
            StringBuilder hexaString = new StringBuilder();

            for(byte b : hash){
                String hex =Integer.toHexString(0xff & b);
                if(hex.length()==1)hexaString.append('0');
                hexaString.append(hex);
            }
            return hexaString.toString();
        }catch(NoSuchAlgorithmException e){
            e.printStackTrace();
            return null;
        }

    }
    public  boolean validatePassword(String inputPassword){
        String password = encrypted(inputPassword);
        return password!=null && password.equals(this.PassWord);
    }
    public static  boolean vaildPassword(String inputPassword){
        // Password must be at least 8 characters long and contain at least one number,
        // one uppercase letter, one lowercase letter, and one special character
        String passwordRegex = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=])(?=\\S+$).{8,}$";
        return Pattern.matches(passwordRegex,inputPassword);
    }

    @Override
    public String toString() {
        return "User{" +
                "UserName='" + UserName + '\'' +
                ", PassWord='" + PassWord + '\'' +
                ", Role='" + Role + '\'' +
                ", InLogged=" + InLogged +
                '}';
    }
}
