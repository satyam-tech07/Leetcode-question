class Solution {
    public int numRescueBoats(int[] people, int limit) {
     
        // public int numRescueBoats(int[] people, int limit) {
        // int sum=0;
        // int count=0;

        // for(int i=0;i<people.length;i++){
        //     sum=sum+people[i];
        //      if(sum==limit){
        //         count++;
        //         sum=0;
        //      }else if(sum>limit){
        //         count++;
        //         sum=0;
        //      }
        // }
        // return count;
        
    Arrays.sort(people);
    int count =0;
    int i=0;
    int j=people.length-1;
    while(i<=j){
        if(people[i]+people[j]<=limit){
            i++;
        }
        j--;
        count++;
    }

      return count;  
    }
}