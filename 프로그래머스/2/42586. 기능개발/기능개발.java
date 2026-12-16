import java.util.*;

class Solution {
    public int[] solution(int[] progresses, int[] speeds) {
        List<Integer> list = new ArrayList<>();
        
        int[] days = new int[progresses.length];
        int count = 1;
        
        // 작업별 남은 day 구하기
        for(int i = 0; i < progresses.length; i++) {
            int progress = progresses[i];
            int day = 0;
            
            while(progress < 100) {
                progress += speeds[i];
                day++;
            }
            days[i] = day;
        }
        
        int current = days[0];   // 앞 기능부터 계산

        for (int i = 1; i < days.length; i++) {
            // 뒤에있는 날이 현재 작업보다 같거나 빠르면 count 늘려서 같이 계산
            if(days[i] <= current) {
                count++;
            }else{
                list.add(count);
                current = days[i];
                count = 1;
            }
        }
        list.add(count);
        
        int[] answer = new int[list.size()];
        for(int i = 0; i < list.size(); i++) {
            answer[i] = list.get(i);
        }
        
        return answer;
    }
}