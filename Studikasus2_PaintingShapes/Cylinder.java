//********************************************************************
//  Cylinder.java       Author: Naufal Alfa
//
//  Merepresentasikan sebuah Silinder.
//********************************************************************

public class Cylinder extends Shape
{
   private double radius;
   private double height;

   //  Menyiapkan silinder dengan mendefinisikan radius dan tingginya.
   public Cylinder(double r, double h)
   {
      radius = r;
      height = h;
      shapeName = "Cylinder";
   }

   //  Mengembalikan area permukaa silinder.
   public double area()
   {
      return Math.PI * radius * radius * height;
   }
}
