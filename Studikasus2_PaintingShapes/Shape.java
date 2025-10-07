//********************************************************************
//  Shape.java       Author: Naufal Alfa
//
//  Representasi sebuah shape
//********************************************************************

public abstract class Shape
{
   protected String shapeName;

   //  Mengermbalikan area dari sebuah shape
   public abstract double area();

   //  Mengembalikan nama dari sebuah shape.
   public String toString()
   {
      return shapeName;
   }
}
