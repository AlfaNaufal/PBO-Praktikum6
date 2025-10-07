// ****************************************************************
// Salesperson.java
//
// Represents a sales person who has a first name, last name, and
// total number of sales.
// ****************************************************************

public class Salesperson implements Comparable
{
    private String firstName, lastName;
    private int totalSales;

    //--------------------------------------------------------------
    //  Constructor:  Sets up the sales person object with
    //  the given data.
    //--------------------------------------------------------------
    public Salesperson (String first, String last, int sales)
    {
        firstName = first;
        lastName = last;
        totalSales = sales;
    }

    //--------------------------------------------------------------
    //  Returns the sales person as a string.
    //--------------------------------------------------------------
    public String toString()
    {
        return lastName + ", " + firstName + ":  " + totalSales;
    }

    //--------------------------------------------------------------
    //  Returns true if the sales people have the same name.
    //--------------------------------------------------------------
    public boolean equals (Object other)
    {
        return (lastName.equals(((Salesperson)other).getLastName()) &&
                firstName.equals(((Salesperson)other).getFirstName()));
    }

    //--------------------------------------------------------------
    //  Order is based on total sales (descending),
    //  with ties broken by last name in reverse alphabetical order.
    //--------------------------------------------------------------
    public int compareTo (Object other)
    {
        Salesperson otherPerson = (Salesperson) other;

        if (this.totalSales > otherPerson.totalSales)
            return -1; // lebih besar = ranking lebih tinggi
        else if (this.totalSales < otherPerson.totalSales)
            return 1;  // lebih kecil = ranking lebih rendah
        else
            // jika sama, bandingkan lastName secara terbalik
            return otherPerson.lastName.compareTo(this.lastName);
    }

    //--------------------------------------------------------------
    //  First name accessor.
    //--------------------------------------------------------------
    public String getFirstName()
    {
        return firstName;
    }

    //--------------------------------------------------------------
    //  Last name accessor.
    //--------------------------------------------------------------
    public String getLastName()
    {
        return lastName;
    }

    //--------------------------------------------------------------
    //  Total sales accessor.
    //--------------------------------------------------------------
    public int getSales()
    {
        return totalSales;
    }
}
