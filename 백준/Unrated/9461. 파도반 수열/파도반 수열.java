// 파도반 수열
// https://acmicpc.net/problem/9461
import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());
        long[] arr = new long[100];
        arr[0] = 1L;
        arr[1] = 1L;
        arr[2] = 1L;
        arr[3] = 2L;
        arr[4] = 2L;
        for (int i = 5; i<100; i++) {
            arr[i] = arr[i-1] + arr[i-5];
        }
        for (int j=0; j<T; j++) {
            System.out.println(arr[Integer.parseInt(br.readLine())-1]);
        }
    }
}
