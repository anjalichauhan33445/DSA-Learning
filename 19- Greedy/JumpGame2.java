
public class JumpGame2 {
    static  int jump(int[] nums) {
        int jumps = 0, l = 0, r = 0;

        while(r<nums.length-1){
            int farthest = 0;
            for(int i = l; i<=r; i++){
                farthest = Math.max(farthest,nums[i]+i);
            }
            l = r+1;
            r = farthest;
            jumps++;
        }
        return jumps;
    }
public static void main(String[] args) {
        int[] nums = new int[]{2, 3, 1, 1, 4};
        System.out.println(jump(nums));
    }   
}
