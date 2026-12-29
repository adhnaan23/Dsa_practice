public class BinarySearch {
    public static void main(String[] args) {
        int[] num={5, 10, 20, 20, 20, 30, 40, 40, 50};
        int target=40;
        int left=0;
        int right=num.length-1;
        int mid=0;
        boolean found=false;
        int first =0;
        int second=0;
        while(left<=right){
            mid=left+(right-left)/2;
            if(num[mid]==target){ 
                first=mid;
                right=mid-1;
                found=true;  
            }
            else if(num[mid]<target){
                left=mid+1;
            
            }
            else{
                right=mid-1;
            }
        }
        left=0;
        right=num.length-1;
        while ((left<=right)) {
            mid=left+(right-left)/2;
            
           
            if(num[mid]==target){ 
                second=mid;
                left=mid+1;
                found=true;   
            }
        

            else if(num[mid]<target){
                left=mid+1;
            
            }
            else{
                right=mid-1;
            }
        
            
        }    
        if (found) {
    System.out.println("First occurrence: " +first );
    System.out.println("last  occurrence: " + second);

} else {
    System.out.println("Element not found");
}  
        

    }
    
}
