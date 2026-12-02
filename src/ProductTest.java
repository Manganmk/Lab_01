import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductTest
{
    static final double DELTA = 0.001;

    Product p1;
    Product p2;

    @BeforeEach
    void setUp()
    {
        p1 = new Product("000001", "Laptop", "15 inch student laptop", 899.99);
        p2 = new Product("000002", "Mouse", 25.5);
    }

    @Test
    void fullConstructor()
    {
        assertEquals("000001", p1.getID());
        assertEquals("Laptop", p1.getName());
        assertEquals("15 inch student laptop", p1.getDescription());
        assertEquals(899.99, p1.getCost(), DELTA);
    }

    @Test
    void noDescriptionConstructor()
    {
        assertEquals("000002", p2.getID());
        assertEquals("Mouse", p2.getName());
        assertEquals("", p2.getDescription());
        assertEquals(25.5, p2.getCost(), DELTA);
    }

    @Test
    void constructorRejectsNegativeCost()
    {
        assertThrows(IllegalArgumentException.class,
                () -> new Product("000003", "Bad", "Negative price", -1.0));
    }

    @Test
    void setName()
    {
        p1.setName("Notebook PC");
        assertEquals("Notebook PC", p1.getName());
    }

    @Test
    void setDescription()
    {
        p1.setDescription("Lightweight laptop with long battery");
        assertEquals("Lightweight laptop with long battery", p1.getDescription());
    }

    @Test
    void setCost()
    {
        p1.setCost(19.99);
        assertEquals(19.99, p1.getCost(), DELTA);
        p1.setCost(0.0);
        assertEquals(0.0, p1.getCost(), DELTA);
    }

    @Test
    void setCostRejectsNegative()
    {
        assertThrows(IllegalArgumentException.class, () -> p1.setCost(-0.01));
        assertEquals(899.99, p1.getCost(), DELTA);
    }

    @Test
    void toCSV()
    {
        assertEquals("000001,Laptop,15 inch student laptop,899.99", p1.toCSV());
    }

    @Test
    void toJSON()
    {
        String expected = "{\"ID\":\"000001\",\"name\":\"Laptop\","
                + "\"description\":\"15 inch student laptop\",\"cost\":899.99}";
        assertEquals(expected, p1.toJSON());
    }

    @Test
    void toXML()
    {
        String expected = "<Product><ID>000001</ID><name>Laptop</name>"
                + "<description>15 inch student laptop</description><cost>899.99</cost></Product>";
        assertEquals(expected, p1.toXML());
    }

    @Test
    void testToString()
    {
        String expected = "Product{ID='000001', name='Laptop', "
                + "description='15 inch student laptop', cost=899.99}";
        assertEquals(expected, p1.toString());
    }

    @Test
    void testEquals()
    {
        Product same = new Product("000001", "Laptop", "15 inch student laptop", 899.99);
        assertEquals(p1, same);
        assertNotEquals(p1, p2);
        assertFalse(p1.equals(null));
    }
}