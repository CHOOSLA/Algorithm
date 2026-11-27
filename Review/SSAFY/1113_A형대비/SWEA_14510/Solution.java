import java.io.*;
import java.util.*;

public class Solution {
	public static int n;
	
	public static int cal(int day) {
		// odd = 짝수
		int oddCal = (day / 2) * 2;
		int evenCal = day - (day / 2);
		
		
		return oddCal + evenCal;
	}
	
    public static void main(String[] args) throws Exception {
    	System.setIn(new FileInputStream("input.txt"));
    	
    	Scanner sc = new Scanner(System.in);
    	
    	int tt = sc.nextInt();
        // 홀수와 짝수가 다름
    	for (int test_case = 1; test_case <= tt; test_case++) {
    		n = sc.nextInt();
    		
    		System.out.print("#" + test_case + " ");
			
    		int maxTree = 0;
    		int minTree = 120;
    		
    		for (int i = 0; i < n; i++) {
				int nowTree = sc.nextInt();
				maxTree = Math.max(maxTree, nowTree);
				minTree = Math.min(minTree, nowTree);
				
			}
    		
    		int result = -1;
    		// 나무 높이가 되나 안되나를 판단
    		for(int day = 1; day <= 80; ++day) {
    			// 제일 적은 나무가 최고 높이의 나무를 넘어버리는 최소일수
    			if(maxTree <= minTree + cal(day)) {
    				result = day;
    				break;
    			}
    		}
    		
    		
    		System.out.println(result);
		}
    	
    	sc.close();
    }
}
