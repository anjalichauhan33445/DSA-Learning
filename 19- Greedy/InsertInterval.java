import java.util.ArrayList;
import java.util.Arrays;

class InsertInterval {
    static  int[][] insert(int[][] intervals, int[] newInterval) {
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

        int n = intervals.length;
        int i = 0;
        while(i<n && intervals[i][1]<newInterval[0]){
            ans.add(new ArrayList<>(Arrays.asList(intervals[i][0],intervals[i][1])));
            i++;
        }

        while(i<n && intervals[i][0]<=newInterval[1]){
            newInterval[0] = Math.min(newInterval[0],intervals[i][0]);
            newInterval[1] = Math.max(newInterval[1],intervals[i][1]);
            i++;
        }
        ans.add(new ArrayList<>(Arrays.asList(newInterval[0],newInterval[1])));

        while(i<n){
            ans.add(new ArrayList<>(Arrays.asList(intervals[i][0],intervals[i][1])));
            i++;
        }

        int[][] res = ans.stream().map(row ->row.stream().mapToInt(Integer::intValue).toArray())
        .toArray(int[][]::new);

        return res;
    }
    public static void main(String[] args) {
        int[][] intervals = new int[][]{{1, 3}, {6, 9}};
        int[] newInterval = new int[]{2, 5};

        int[][] ans = insert(intervals, newInterval);
        for(int[] arr: ans){
            System.out.println(Arrays.toString(arr));
        }
    }
}