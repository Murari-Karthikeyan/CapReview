import java.util.Scanner;
public class ArrayMerg{
    public static int[] mergarray(int arr1, int arr2){
        int m=0;
        int n=2;
        int[] result= new int[6];
        for (int i=0;i<6;i++){
            result[i]=arr1[m];
            m++;
            i++;
            result[i]=arr2[n];
            n--;
            i++;
        }
        return result;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int[] arr1= new int[3];
        int [] arr2= new int[3];
        int[] res= new int[6];
        System.out.println("Enter arr1 elements");
        for(int i=0;i<3;i++){
            arr1[i]= sc.nextInt();
        }
        System.out.println("Enter arr2 elements");
        for(int i=0;i<3;i++){
            arr2[i]= sc.nextInt();
        }
        res=mergarray(arr1,arr2);
        for(int i=0;i<5;i++){
            System.out.println(res[i]);
        }
    }


