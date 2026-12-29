public class Array{
    public static void main(String[] args) {
        int[] salary={80000, 55000, -90000, 45000,-20000};
        int highest=0;
        int lowest=salary[0];
        int totalsalary=0;
        int count=0;
        for(int i=0;i<salary.length;i++){
            totalsalary+=salary[i];

            
            if(salary[i]>highest){
                   highest=salary[i];   
                }
            if(salary[i]<lowest){
                lowest=salary[i];
            }
            if(salary[i]>50000)
                count++;    

        }
        System.out.println("Highest salary : "+highest);
        System.out.println("Lowest salary : "+lowest);
        System.out.println("Average salary :"+(totalsalary/salary.length));
        System.out.println("Salary above 50000 :"+count);
        
    }
}