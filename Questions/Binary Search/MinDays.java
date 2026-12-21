public class MinDays {
    static int minDays(int[] nums, int m, int k) {
        int low = 0;
        int high = 0;
        int ans = -1;
        for(int num: nums){
            low = Math.min(low,num);
            high = Math.max(high,num);
        }

        while(low<=high){
            int mid = low+(high-low)/2;

            if(isPossible(nums, mid, m, k)){
                ans = mid;
                high = mid-1;
            }
            else low = mid+1;
        }
        return ans;
    }

    static boolean isPossible(int[] nums, int mid, int m, int k){
        int nb = 0;
        int ct = 0;

        for(int num: nums){
            if(num<=mid){
                ct++;
            }
            else{
                nb+=ct/k;
                ct = 0;
            }
        }
        nb+=ct/k;

        if(nb>=m) return true;
        return false;
    }
    public static void main(String[] args) {
        int[] bloomDay = {1,10,3,10,2};
        int m = 3, k = 1;
        System.out.println("Output: "+minDays(bloomDay, m, k));

    }
}
