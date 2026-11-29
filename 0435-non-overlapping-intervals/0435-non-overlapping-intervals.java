class Solution {
    public int eraseOverlapIntervals(int[][] interval) {
       // [[s, e],[s, e],...[]]
       Arrays.sort(interval, (a,b)->  a[1]-b[1]);
       int removed = 0;
       int lastEnd = interval[0][1];
       for(int i=1; i< interval.length;  i++){
        if(interval[i][0]  <  lastEnd ){
            removed++;
        } else {
            lastEnd = interval[i][1];
        }
       }
       return removed;
    }
}