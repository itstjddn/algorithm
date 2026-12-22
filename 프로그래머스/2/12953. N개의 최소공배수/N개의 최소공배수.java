class Solution {
    public int solution(int[] arr) {
        int max = 0; 
        for(int i = 0; i < arr.length; i++) {
            max = Math.max(max, arr[i]);
        }
        
        int answer = max;
        while(true) {
            boolean bl = true;
            for(int i = 0; i < arr.length; i++) {
                if(answer % arr[i] != 0) {
                    bl = false;
                    break;
                }
            }
            
            if(bl) {
                break;  
            }
            answer += max;
        }
        
        
        return answer;
    }
}