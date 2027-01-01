class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        while(x<100){
            while(x<70 && t>=fastRate){
                t=t-fastRate;
                x++;
            }
            while(x>=70 && x<100 && t>=slowRate){
                t=t-slowRate;
                x++;
            }
            break;
        }
        return x;
    }
}