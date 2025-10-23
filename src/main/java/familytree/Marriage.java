package familytree;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public class Marriage {
    private final Person spouse;
    private final int marriageYear;
    private Integer divorceYear;

    public Marriage(Person spouse, int marriageYear) {
        if (spouse == null) {
            throw new IllegalArgumentException("Spouse cannot be null");
        }
        this.spouse = spouse;
        this.marriageYear = marriageYear;
    }

    public Person getSpouse() {
        return spouse;
    }

    public int getMarriageYear() {
        return marriageYear;
    }

    public Integer getDivorceYear() {
        return divorceYear;
    }

    public void setDivorceYear(Integer divorceYear) {
        this.divorceYear = divorceYear;
    }
}
