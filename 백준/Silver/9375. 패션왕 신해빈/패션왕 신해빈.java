// 패션왕 신해빈
// https://acmicpc.net/problem/9375
import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());
        for (int i=0; i<T; i++) {
            int n = Integer.parseInt(br.readLine());
            HashMap<String, Integer> map = new HashMap<>();
            for (int j=0; j<n; j++) {
                StringTokenizer st = new StringTokenizer(br.readLine());
                String a = st.nextToken();
                String b = st.nextToken();
                Integer c = map.getOrDefault(b, 0);
                map.put(b, c+1);
            }
            int answer = 1;
            for (String s: map.keySet()) {
                answer *= (map.get(s)+1);
            }
            System.out.println(answer-1);
            
        }
        
    }
}
