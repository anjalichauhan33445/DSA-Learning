
public class JumpGame {
    static boolean canJump(int[] nums) {
        int maxm = 0;

        for(int i =0; i<nums.length; i++){
            if(i>maxm) return false;
            maxm = Math.max(maxm, nums[i]+i);
        }
        return true;
    }

    public static void main(String[] args) {
        int[] nums = new int[]{2, 3, 1, 1, 4};
        System.out.println(canJump(nums));
    }
}
