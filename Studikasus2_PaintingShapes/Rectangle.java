//********************************************************************
//  Rectangle.java       Author: Naufal Alfa
//
//  Merepresentasikan sebuah Persegi.
//********************************************************************

public class Rectangle extends Shape
{
   private double length;
   private double width;

   //  Mempersiapkan Persegi dengan mendefinisikan panjang dan lebarnya.
   public Rectangle(double l, double w)
   {
      length = l;
      width = w;
      shapeName = "Rectangle";
   }

   //  Mengembalikan area dari sebuah persegi.
   public double area()
   {
      return length * width;
   }
}
