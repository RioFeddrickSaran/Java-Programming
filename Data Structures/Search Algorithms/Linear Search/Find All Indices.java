import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        ArrayList<Integer> result=new ArrayList<>();
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();}
        int target=sc.nextInt();
        for(int i=0;i<n;i++){
            if(arr[i]==target) result.add(i);}
        System.out.print(result);}}
