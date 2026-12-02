import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Calendar;
import static org.junit.jupiter.api.Assertions.*;

class PersonTest
{
    Person p1;
    Person p2;

    @BeforeEach
    void setUp()
    {
        p1 = new Person("000001", "Bob", "Smith", "Dr.", 1980);
        p2 = new Person("000002", "Sally", "Jones", 1995);
    }


    @Test
    void fullConstructor()
    {
        assertEquals("000001", p1.getID());
        assertEquals("Bob", p1.getFirstName());
        assertEquals("Smith", p1.getLastName());
        assertEquals("Dr.", p1.getTitle());
        assertEquals(1980, p1.getYOB());
    }

    @Test
    void noTitleConstructor()
    {
        assertEquals("000002", p2.getID());
        assertEquals("Sally", p2.getFirstName());
        assertEquals("Jones", p2.getLastName());
        assertEquals("", p2.getTitle());
        assertEquals(1995, p2.getYOB());
    }

    @Test
    void constructorRejectsBadYOB()
    {
        assertThrows(IllegalArgumentException.class,
                () -> new Person("000003", "Old", "Timer", "Mr.", 1939));
        assertThrows(IllegalArgumentException.class,
                () -> new Person("000004", "Too", "Young", "Ms.", 2011));
    }


    @Test
    void setFirstName()
    {
        p1.setFirstName("Robert");
        assertEquals("Robert", p1.getFirstName());
    }

    @Test
    void setLastName()
    {
        p1.setLastName("Smythe");
        assertEquals("Smythe", p1.getLastName());
    }

    @Test
    void setTitle()
    {
        p1.setTitle("Prof.");
        assertEquals("Prof.", p1.getTitle());
    }

    @Test
    void setYOB()
    {
        p1.setYOB(1940);
        assertEquals(1940, p1.getYOB());
        p1.setYOB(2010);
        assertEquals(2010, p1.getYOB());
    }

    @Test
    void setYOBRejectsOutOfRange()
    {
        assertThrows(IllegalArgumentException.class, () -> p1.setYOB(1939));
        assertThrows(IllegalArgumentException.class, () -> p1.setYOB(2011));
        assertEquals(1980, p1.getYOB());
    }


    @Test
    void fullName()
    {
        assertEquals("Bob Smith", p1.fullName());
    }

    @Test
    void formalName()
    {
        assertEquals("Dr. Bob Smith", p1.formalName());
    }

    @Test
    void getAge()
    {
        int thisYear = Calendar.getInstance().get(Calendar.YEAR);
        String expected = String.valueOf(thisYear - 1980);
        assertEquals(expected, p1.getAge());
    }

    @Test
    void getAgeForYear()
    {
        assertEquals("20", p1.getAge(2000));
        assertEquals("45", p1.getAge(2025));
    }

    @Test
    void toCSV()
    {
        assertEquals("000001,Bob,Smith,Dr.,1980", p1.toCSV());
    }

    @Test
    void toJSON()
    {
        String expected = "{\"ID\":\"000001\",\"firstName\":\"Bob\",\"lastName\":\"Smith\","
                + "\"title\":\"Dr.\",\"YOB\":1980}";
        assertEquals(expected, p1.toJSON());
    }

    @Test
    void toXML()
    {
        String expected = "<Person><ID>000001</ID><firstName>Bob</firstName>"
                + "<lastName>Smith</lastName><title>Dr.</title><YOB>1980</YOB></Person>";
        assertEquals(expected, p1.toXML());
    }

    @Test
    void testToString()
    {
        String expected = "Person{ID='000001', firstName='Bob', lastName='Smith', "
                + "title='Dr.', YOB=1980}";
        assertEquals(expected, p1.toString());
    }

    @Test
    void testEquals()
    {
        Person same = new Person("000001", "Bob", "Smith", "Dr.", 1980);
        assertEquals(p1, same);
        assertNotEquals(p1, p2);
        assertFalse(p1.equals(null));
    }
}