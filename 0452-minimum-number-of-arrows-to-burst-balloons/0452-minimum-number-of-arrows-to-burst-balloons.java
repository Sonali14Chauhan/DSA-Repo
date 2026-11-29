class Solution {
    public int findMinArrowShots(int[][] points) {
        Arrays.sort(points, (a,b)->  (a[1] <=  b[1])? -1:  1);
        int arrow = 1;
        int lastEnd = points[0][1];
        for(int[] point : points){
            if(point[0] > lastEnd){
                arrow++;
                lastEnd = point[1];
            }
        }
        return arrow;
    }
}