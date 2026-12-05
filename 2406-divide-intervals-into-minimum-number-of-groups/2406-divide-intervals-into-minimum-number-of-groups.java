class Solution {
    public int minGroups(int[][] intervals) {
        int endPoint = 0;
        int count = 0;
        
        int start[] = new int[intervals.length];
        int end[] = new int[intervals.length];

        for (int i=0; i<intervals.length; i++){
            start[i] = intervals[i][0];
            end[i] = intervals[i][1];
        }

        Arrays.sort(start);
        Arrays.sort(end);

        

        for (int s : start ){
            if (s > end[endPoint]){
                endPoint++;
            }
            else{
                count++;
            }
        }
        return count;
    }
}