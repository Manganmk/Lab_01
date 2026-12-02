import java.util.Calendar;
import java.util.Objects;


public class Person
{

    public static final int MIN_YOB = 1940;
    public static final int MAX_YOB = 2010;
    private String ID;
    private String firstName;
    private String lastName;
    private String title;
    private int YOB;

    public Person(String ID, String firstName, String lastName, String title, int YOB)
    {
        this.ID = ID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.title = title;
        setYOB(YOB);
    }


    public Person(String ID, String firstName, String lastName, int YOB)
    {
        this(ID, firstName, lastName, "", YOB);
    }


    public String getID()
    {
        return ID;
    }


    public String getFirstName()
    {
        return firstName;
    }


    public String getLastName()
    {
        return lastName;
    }


    public String getTitle()
    {
        return title;
    }


    public int getYOB()
    {
        return YOB;
    }


    public void setFirstName(String firstName)
    {
        this.firstName = firstName;
    }


    public void setLastName(String lastName)
    {
        this.lastName = lastName;
    }


    public void setTitle(String title)
    {
        this.title = title;
    }


    public void setYOB(int YOB)
    {
        if (YOB < MIN_YOB || YOB > MAX_YOB)
        {
            throw new IllegalArgumentException(
                    "YOB must be between " + MIN_YOB + " and " + MAX_YOB + ": " + YOB);
        }
        this.YOB = YOB;
    }


    public String fullName()
    {
        return firstName + " " + lastName;
    }


    public String formalName()
    {
        return title + " " + fullName();
    }


    public String getAge()
    {
        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
        return getAge(currentYear);
    }


    public String getAge(int year)
    {
        return String.valueOf(year - YOB);
    }


    public String toCSV()
    {
        return ID + "," + firstName + "," + lastName + "," + title + "," + YOB;
    }


    public String toJSON()
    {
        return "{"
                + "\"ID\":\"" + ID + "\","
                + "\"firstName\":\"" + firstName + "\","
                + "\"lastName\":\"" + lastName + "\","
                + "\"title\":\"" + title + "\","
                + "\"YOB\":" + YOB
                + "}";
    }

    public String toXML()
    {
        return "<Person>"
                + "<ID>" + ID + "</ID>"
                + "<firstName>" + firstName + "</firstName>"
                + "<lastName>" + lastName + "</lastName>"
                + "<title>" + title + "</title>"
                + "<YOB>" + YOB + "</YOB>"
                + "</Person>";
    }

    public String toString()
    {
        return "Person{" +
                "ID='" + ID + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", title='" + title + '\'' +
                ", YOB=" + YOB +
                '}';
    }

    public boolean equals(Object o)
    {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return YOB == person.YOB &&
                Objects.equals(ID, person.ID) &&
                Objects.equals(firstName, person.firstName) &&
                Objects.equals(lastName, person.lastName) &&
                Objects.equals(title, person.title);
    }

    public int hashCode()
    {
        return Objects.hash(ID, firstName, lastName, title, YOB);
    }
}