public class Consecutive {
    public static void main(String[]args){
        int [] arr={5,5,3,4,4,4,8,9};
        int n=arr.length;
        int count=0;
        for(int i=0;i<n-1;i++){
            if (arr[i]==arr[i+1]){
            count++;
        }
    }
        System.out.println(count);
}
}