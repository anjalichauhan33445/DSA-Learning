public class ShipWithinDays {
    static  int shipWithinDays(int[] nums, int days) {
        int low = 0;
        int high = 0;
        for(int num: nums){
            low = Math.max(low,num);
            high+=num;
        }

        int ans = -1;
        while(low<=high){
            int mid = low+(high-low)/2;

            if(isPossible(nums,days,mid)){
                ans = mid;
                high = mid-1;
            }
            else low= mid+1;
        }
        return ans;
    }
    static boolean isPossible(int[] nums, int days, int mid){
        int cap = 0;
        int d = 1;
        for(int num: nums){            
            if(cap+num>mid){
                d++;
                cap = num;
            }
            else cap+=num;
            
        }
        if(d<=days) return true;
        return false;
    }
    public static void main(String[] args) {
        int[] weights ={1,2,3,4,5,6,7,8,9,10};
        int  days = 5;
        System.out.println("Output: "+shipWithinDays(weights, days));
    }
}
