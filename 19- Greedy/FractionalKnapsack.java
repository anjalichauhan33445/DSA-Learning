import java.util.Arrays;

class Item{
    int val;
    int wt;
    
    Item(int val, int wt){
        this.val =val;
        this.wt = wt;
    }
}

public class FractionalKnapsack {
    static  double fractionalKnapsack(int[] val, int[] wt, int capacity) {
        
        Item[] arr = new Item[val.length];
        for(int i = 0; i<val.length; i++){
            arr[i] = new Item(val[i],wt[i]);
        }
        Arrays.sort(arr,(a,b)->Double.compare((double)b.val/b.wt, (double) a.val/a.wt));
        
        double totalPf = 0;
        for(int i = 0; i<val.length; i++){
            if(arr[i].wt<=capacity){
                totalPf+=arr[i].val;
                capacity-=arr[i].wt;
            }
            else{
                totalPf += ((double)capacity/arr[i].wt)*arr[i].val;
                break;
            }
        }
        return totalPf;
        
        
        
    }
    public static void main(String[] args) {
        int val[] = {60, 100, 120};
        int wt[] = {10, 20, 30};
        int capacity = 50;
        System.out.println(fractionalKnapsack(val, wt, capacity));
    }
}
