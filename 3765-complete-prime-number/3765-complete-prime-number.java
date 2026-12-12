class Solution {
    public boolean isPrime(int num){
        if (num <= 1){
            return false;
        }

        for (int i = 2; i*i <= num; i++){
            if (num%i == 0){
                return false;
            }
        }

        return true;
    }
    public boolean completePrime(int num) {
        int temp = num;
        int mod = 10;
        while(temp != 0){
            if(!isPrime(temp)) return false;
            temp = temp/10;
            int x = num%mod;
            if(!isPrime(x)) return false;
            mod = mod*10;
        }
        return true;
        
    }
}