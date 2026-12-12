public class Arrays2{
    public static void main(String args[]){
        int arr[]={1,2,3,4,4};

        System.out.println("original array :");
        for(int i=0;i<arr.length;i++)
        {
            System.out.print(arr[i]+" ");//1 2 3 4 5
        }
       System.out.println();
    
       printArray(arr);

        System.out.println("changed array :");
        for(int i=0;i<arr.length;i++)
        {
            System.out.print(arr[i]+" ");//2 4 6 8 10
        }
       System.out.println();
    }

    public static void printArray(int arr[])
    {
        for(int i=0;i<arr.length;i++)
        {
            arr[i]=2*arr[i];
        }
    }
}
