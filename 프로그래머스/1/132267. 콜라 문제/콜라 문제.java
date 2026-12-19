import java.util.*;

class Solution {
    public int solution(int a, int b, int n) {
        int answer = 0;
        
        while(n >= a) {
            int drink = (n / a) * b;
            answer += drink;
            n = (n % a) + drink;
        }
        
        
        return answer;
    }
}