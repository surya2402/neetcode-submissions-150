class Solution {
    class Pair{
        int index;
        double dist;
        Pair(int index,double dist){
            this.index=index;
            this.dist=dist;
        }
    }
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<Pair> pq=new PriorityQueue<>((a,b)->Double.compare(a.dist,b.dist));
        for(int i=0;i<points.length;i++){
            double dist=Math.sqrt((Math.pow(points[i][0],2)+Math.pow(points[i][1],2)));
            pq.offer(new Pair(i,dist));
        }
        int[][] result=new int[k][2];
        int i=0;
        while(k>0){
            result[i++]=points[pq.poll().index];
            k--;
        }
        return result;

    }
}
