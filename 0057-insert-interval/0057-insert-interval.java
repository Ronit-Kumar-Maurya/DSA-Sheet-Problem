class Solution {
    public int[][] merge(int[][] insertedIntervals){
        if(insertedIntervals.length == 0) return insertedIntervals;
        int[][] res = new int[insertedIntervals.length][2];
        int start1 = insertedIntervals[0][0];
        int end1 = insertedIntervals[0][1];
        int idx = 0;
        for(int i=1; i<insertedIntervals.length; i++){
            int start2 = insertedIntervals[i][0];
            int end2 = insertedIntervals[i][1];
            if(end1>=start2){
                start1 = start1;
                end1 = Math.max(end1, end2);
                continue;
            }
            res[idx] = new int[]{start1, end1};
            idx++;
            start1 = start2;
            end1 = end2;
        }
        res[idx] = new int[]{start1, end1};
        idx++;
        return Arrays.copyOf(res, idx);
    }
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int[][] res = new int[intervals.length+1][2];
        int idx = 0;
        boolean insert = false;
        for(int i=0; i<intervals.length; i++){
            if(!insert && newInterval[0] < intervals[i][0]){
                res[idx++] = newInterval;
                insert = true;
            }
            res[idx++] = intervals[i];
        }
        if(!insert){
            res[idx++] = newInterval;
        }
        return merge(Arrays.copyOf(res, idx));
    }
}