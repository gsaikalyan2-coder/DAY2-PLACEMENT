public class Main {
    public static void main(String[] args) {
        int[] arr = {4000, 2000, 3000, 1000, 2500, 1500, 2000};
        int k = 3;
        int budget = 10000;
        int sum = 0;
        
        for(int i = 0; i<k; i++){
            sum = sum + arr[i];
            
        }
        int min = sum;
        
        for(int i = 3; i<arr.length; i++){
            sum = sum + arr[i] - arr[i-k];
        }
        
        if(sum<min){
            min = sum;
        }
        
        if(min <= budget){
            System.out.println(min);
            
        }
        else{
            System.out.println("Not Possible");
            
        }
    }

   
   
   
}