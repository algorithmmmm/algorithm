import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());

        int[][] arr = new int[N][2];
        for(int i = 0; i < N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int no = Integer.parseInt(st.nextToken());
            arr[i][0] = Integer.parseInt(st.nextToken());
            arr[i][1] = Integer.parseInt(st.nextToken());
        }

        // 시작 시간 기준 오름차순 정렬
        Arrays.sort(arr, (a, b) -> a[0] - b[0]);

        PriorityQueue<Integer> pq = new PriorityQueue<>(); // 최소힙
        for (int[] a : arr) {
            if (!pq.isEmpty() && pq.peek() <= a[0]) {
                pq.poll();
            }
            pq.offer(a[1]);
        }

        System.out.println(pq.size());

        // 2 14 -> 20 25
        // 3 8 -> 12 18
        // 6 20
        // 6 27
        // 7 13 -> 15 21

    }
}
