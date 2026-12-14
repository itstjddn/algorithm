import java.util.*;

class Solution {
    int solution(int[][] land) {
        int answer = 0;
        
        for(int i = 1; i < land.length; i++){ 
            for(int j = 0; j < land[i].length; j++){
                int best = 0;
                
                for(int k = 0; k < 4; k++) {
                    if(k != j){
                        best = Math.max(best, land[i-1][k]);
                    }
                }
                land[i][j] += best;
            }
        }
        
        for(int j = 0; j < 4; j++){
            answer = Math.max(answer, land[land.length-1][j]);
        }
        return answer;
    }
}