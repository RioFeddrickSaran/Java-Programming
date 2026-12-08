import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int ans=-1;
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();}
            int target=sc.nextInt();
        for(int i=0;i<n;i++){
            if(arr[i]==target) ans=i;}
        System.out.print(ans);}}
