import java.util.*;
public class Main{
    static int binarySearch(int[] arr,int left,int right,int target){
        while(left<=right){
            int mid=left+(right-left)/2;
            if(arr[mid]==target) return mid;
            else if(arr[mid]>target) right=mid-1;
            else left=mid+1;}
        return -1;}
    static int exponentialSearch(int[] arr,int target){
        int n=arr.length;
        if(n==0) return -1;
        if(arr[0]==target) return 0;
        int i=1;
        while(i<n&&arr[i]<target) i*=2;
        return binarySearch(arr,i/2,Math.min(i,n-1),target);}
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();}
        int target=sc.nextInt();
        System.out.print(exponentialSearch(arr,target));}}
