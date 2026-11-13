import java.util.Arrays;

public class MinPlatforms {
    static  int minPlatform(int arr[], int dep[]) {        
        Arrays.sort(arr);
        Arrays.sort(dep);
        int i = 0; 
        int j = 0;
        int maxm = 0;
        int ct = 0;
        while(i<arr.length){
            if(arr[i]<=dep[j]){
                i++;
                ct++;
               
            }
            else{
                j++;
                ct--;
            }
            maxm = Math.max(maxm,ct);
        }
        return maxm;
    }
    public static void main(String[] args) {
        int[] arr = {900, 940, 950, 1100, 1500, 1800};
        int[] dep = {910, 1200, 1120, 1130, 1900, 2000};
        System.out.println(minPlatform(arr, dep));
    }
}
