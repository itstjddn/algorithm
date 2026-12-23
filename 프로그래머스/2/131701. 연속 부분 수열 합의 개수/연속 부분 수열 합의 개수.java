class Solution {
    public int solution(int[] elements) {
        int n = elements.length;
        int k = 0;
        for(int i : elements) k += i;
        boolean[] seen = new boolean[k+1]; 
        int count = 0;

        for (int i = 0; i < n; i++) {          
            int sum = 0;
            
            for (int j = 0; j < n; j++) { 
                sum += elements[(i + j) % n];

                if (!seen[sum]) {   
                    seen[sum] = true;
                    count++;
                }
            }
        }

        return count;
    }
}