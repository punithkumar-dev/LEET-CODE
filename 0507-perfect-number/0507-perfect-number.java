class Solution {
    public boolean checkPerfectNumber(int num) {
        int original = num;
        int sum = 1;
        if( num <=1) return false;
        for(int i = 2; i*2 <=num; i++){
            int temp = num % i;
            if ( temp == 0){
                sum += i;
            }
        }
        return original == sum;
        
    }
}