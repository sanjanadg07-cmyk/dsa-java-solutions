public class LinearSearch{
    public static void main(String[] args){
        int[]arr={5,8,12,20,30};
        int target=20;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                System.out.println("Element found at index"+i);
                break;
            }
        }
    }
}