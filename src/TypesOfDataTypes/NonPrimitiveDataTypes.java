/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package TypesOfDataTypes;

import java.util.Arrays;

/**
 *
 * @author pc
 */
public class NonPrimitiveDataTypes {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        String str = "test";
        System.out.println("String is: "+str);
        
        String str1;
        str1 = "test";
        System.out.println("Another string "+str1);
        
        int arr[];
        arr = new int[3];
        arr[0] = 0;
        arr[1] = 1;
        arr[2] = 2;
        System.out.println(arr[0]);
        System.out.println(arr[1]);
        System.out.println(arr[2]);
    }
    
}
