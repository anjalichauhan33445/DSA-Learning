import java.util.Arrays;

public class SJF {
    static int solve(int bt[]) {
        // code here
        Arrays.sort(bt);
        int time = 0;
        int wt = 0;
        
        for(int t: bt){
            wt+=time;
            time+=t;
        }
        return wt/bt.length;
        
    }
    public static void main(String[] args) {
        int[] bt = {4,3,7,1,2};
        System.out.println("Average Waiting Time: "+solve(bt));
    }
}

