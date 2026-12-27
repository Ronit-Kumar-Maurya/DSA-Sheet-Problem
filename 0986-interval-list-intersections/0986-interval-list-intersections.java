class Solution {
    public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {
        int i=0; int j=0;
        int n = firstList.length;
        int m = secondList.length;
        int[][] res = new int[n + m][2];
        int idx=0;
        while(i<n && j<m){
            int start1 = firstList[i][0];
            int end1 = firstList[i][1];
            int start2 = secondList[j][0];
            int end2 = secondList[j][1];
            if(start1<=start2){
                if(end1>=start2){
                    int s = Math.max(start1, start2);
                    int e = Math.min(end1, end2);
                    res[idx]=new int[]{s,e};
                    idx++;
                }
            }else{
                if(end2>=start1){
                    int s = Math.max(start1, start2);
                    int e = Math.min(end1, end2);
                    res[idx]=new int[]{s,e};
                    idx++;
                }
            }
            if(end1<=end2)i++; else j++;
        }
        return Arrays.copyOf(res, idx);
    }
}