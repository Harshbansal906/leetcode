class Solution {
    public String trafficSignal(int timer) {
        String s = "Green";
        String v = "Orange";
        String z = "Red";
        String m = "Invalid";
        if(timer==0){
            return s;
        }
        if(timer==30){
            return v;
        }
        if(timer>30 && timer<=90){
            return z;
        }
        return m;
    }
}