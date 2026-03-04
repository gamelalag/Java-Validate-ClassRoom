import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ClassRoom {
    private static Pattern pattern;
    private Matcher matcher;
    private static final String CLASS_VALIDATE = "^[CAP]\\d{4}[GHIK]$";
    public ClassRoom(){
        pattern = Pattern.compile(CLASS_VALIDATE);
    }
    public boolean valid(String regex){
            matcher = pattern.matcher(regex);
            return matcher.matches();
    }
}
