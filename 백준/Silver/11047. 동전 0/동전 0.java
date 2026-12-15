// 동전 0
// https://acmicpc.net/problem/11047
import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        Stack<Integer> s = new Stack<>();
        for (int i=0; i<N; i++) {
            s.push(Integer.parseInt(br.readLine()));
        }

        int answer = 0;
        while (K > 0) {
            Integer coin = s.pop();
            if (coin > K) {
                continue;
            }
            answer += (K/coin);
            K = K % coin;
        }
        System.out.println(answer);
    }
}
