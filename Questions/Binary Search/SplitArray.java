public class SplitArray {
    static  int splitArray(int[] nums, int k) {
        long low = 0;
        long high = 0;
        for(int num: nums){
            low = Math.max(low,num);
            high+=num;
        }

        while(low<=high){
            long mid = low+(high-low)/2;

            if(isPossible(nums, k, mid)){
                high = mid-1;
            }
            else low = mid+1;

        }
        return (int)low;
    }

    static boolean isPossible(int[] nums, int k, long mid){
        int ct = 1;
        long sum = 0;

        for(int num: nums){
            if(sum+num>mid){
                ct++;
                sum = num;
            }
            else sum+=num;
        }
        if(ct<=k) return true;
        return false;
    }
    public static void main(String[] args) {
        int[] nums = {7,2,5,10,8};
        int k = 2;
        System.out.println("Output: "+splitArray(nums, k));
    }
}
