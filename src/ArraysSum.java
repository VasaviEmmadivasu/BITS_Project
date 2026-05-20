//Find sum of two arrays
public class ArraysSum {
    public static void main(String[] args) {
        int arr1[]={1,2,3,4,5};
        int arr2[]={6,7,8,9,10};
        int sumArr[]=new int[arr1.length];
        for(int i=0;i<arr1.length;i++){
            sumArr[i]=arr1[i]+arr2[i];
        }
        System.out.println("Sum of the two arrays is:");
        for(int i=0;i<sumArr.length;i++){
            System.out.print(sumArr[i] + " ");
        }
    }
}
