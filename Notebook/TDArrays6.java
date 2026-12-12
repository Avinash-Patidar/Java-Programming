//linear search algorithm on 2-D array

import java.util.*;
public class TDArrays6{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the search value :");
        int search_value=sc.nextInt();

        int arr[][]={{1,2,3,4},{5,6,7,8},{9,10,11,12}};
        System.out.println("original array :");
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[i].length;j++)
            {
             System.out.print(arr[i][j]+"\t");
            }
            System.out.println();
        }
        linearSearch(arr,search_value);
    }

    public static boolean linearSearch(int arr[][],int search_value)
    {
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[i].length;j++)
            {
                if(search_value==arr[i][j]){
                    System.out.println(search_value+" found at cell("+i+","+j+")");
                    return true;
                }
            }
        }
        System.out.println(search_value+" not found!!");
        return false;
    }
}