import java.util.Scanner;
class SelectionSort{
    void sort(int[] arr){
        int n=arr.length;
        for(int i=0;i<n-1;i++){
            int min=i;
            for(int j=i+1;j<n;j++){
                if(arr[j]<arr[min]) min=j;}
            int temp=arr[i];
            arr[i]=arr[min];
            arr[min]=temp;}}}
public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        SelectionSort sort=new SelectionSort();
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();}
        sort.sort(arr);
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");}}}
