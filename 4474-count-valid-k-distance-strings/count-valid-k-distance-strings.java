class Solution {
    public int countValidStrings(int n, int k) {
        long ans=(pow(26,k)*pow(25,n-k))%1000000007;
        return (int)ans;    
    }
      long pow(long x,long n){
        if(n==0){return 1;}
        if(n==1){return x%1000000007;}
        if(n%2==0){return pow((x*x)%1000000007,n/2);}
        return (x*pow(x,n-1))%1000000007;
    }
}