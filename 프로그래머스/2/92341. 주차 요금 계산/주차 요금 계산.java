import java.util.*;

class Solution {
    public int[] solution(int[] fees, String[] records) {
        int[] inTime = new int[10000];
        int[] result = new int[10000];
        boolean[] inside = new boolean[10000]; // 지금 안에 있나
        boolean[] used = new boolean[10000];   // 한 번이라도 왔나
        
        // 배열 차량번호로 각각의 차 주차요금 계산처리
        for(int i = 0; i < records.length; i++){
            String[] parts = records[i].split(" ");   
            String[] times = parts[0].split(":");
            int time = Integer.parseInt(times[0]) * 60 + Integer.parseInt(times[1]);
            int car = Integer.parseInt(parts[1]);
            
            if(parts[2].equals("IN")) {     // in 일때 시간을 분으로 처리한걸 넣음.
                inTime[car] = time;
                inside[car] = true;
                used[car] = true;
            } else {                        // 나갈때 시간계산
                result[car] += time - inTime[car];
                inside[car] = false;
                }
            }
        for(int i = 0; i < 10000; i++) {   // 입차하고 출차 내역이 없을때 23:59로 출차
            if(inside[i]){
                result[i] += 23 * 60 + 59 - inTime[i];
            }
        }
            
        List<Integer> list = new ArrayList<>();
        for(int i = 0; i < 10000; i++) {
            if(!used[i]) {
                continue;
            }
            int fee = fees[1]; 
            if(result[i] > fees[0]) {
                int totalTime = result[i] - fees[0];  // 기본시간 빼고 계산할 시간만들기
                fee += (totalTime + fees[2] - 1) / fees[2] * fees[3];
            }
            list.add(fee);
        }
             
        int[] answer = new int[list.size()];
        for(int i = 0; i < list.size(); i++){
            answer[i] = list.get(i);
        }
        return answer;
    }
}