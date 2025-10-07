// ****************************************************************
// Numbers.java
//
// Demonstrates selectionSort on an array of integers.
// ****************************************************************

public class Numbers
{
    public static void main (String[] args)
    {
        Integer[] numbers = {8, 3, 2, 9, 7, 1, 5, 4}; // Memperbaiki int menjadi Integer
        
        System.out.println ("Before sorting:");
        for (int num : numbers)
            System.out.print (num + " ");
        System.out.println();
        
        Sorting.insertionSort(numbers);
        
        System.out.println ("After sorting:");
        for (int num : numbers)
            System.out.print (num + " ");
        System.out.println();
    }
}
