class Solution {
    public int findMirrorException(int[] nums) {
        List<Integer> ls=new ArrayList<>(); 
        for(int n:nums){
            if(!ls.contains(n)){
                ls.add(n);
            }
        }
        for(int i:ls){
            int rev=rev(i);
        
            if(!ls.contains(rev))return i;
        }
        return -1;
    }
    int rev(int n){
        int rev=0;
        while(n>0){
            int d=n%10;
            rev=rev*10+d;
            n=n/10;
        }
        return rev;
    }
}