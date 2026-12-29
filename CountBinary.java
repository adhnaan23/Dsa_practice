public class CountBinary {
    public static void main(String[] args) {
        int[] num={5, 10, 20, 20, 20, 30, 40, 40, 50};
        int target = 20;
        int left=0;
        int right=num.length-1;
        int first=-1;
        int second=-1;
        boolean found=false;
        int mid;
        int count=0;
        while(left<=right){
            mid=left+(right-left)/2;
            if(num[mid]==target)
            {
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
        right=num.length-1;
        left=0;
        while(left<=right){
            mid=left+(right-left)/2;
            if(num[mid]==target)
            {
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
        
        if(found){
            System.out.println("First occurance :"+ first);
            System.out.println("Last occurance :"+ second);
        }
        
        if(first!=-1){
            count=(second-first)+1;
        System.out.println("Total occurrences:"+count);
            
        }
        else{
            System.out.println("Element not found");
        }
    }
    
}
