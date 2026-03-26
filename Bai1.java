package javaapplication7;

public class Bai1 {
    
    public static <E> void printArray(E[] array) {
        for (E element : array) {
            System.out.print(element + " ");
        }
        System.out.println();
    }
    
    public static void main(String[] args) {
        Integer[] intArray = {1, 2, 3, 4, 5};
        System.out.println("Integer array:");
        printArray(intArray);
        
        String[] strArray = {"Hello", "World", "Java", "Generic"};
        System.out.println("\nString array:");
        printArray(strArray);
        
        Double[] doubleArray = {1.1, 2.2, 3.3, 4.4};
        System.out.println("\nDouble array:");
        printArray(doubleArray);
    }
}