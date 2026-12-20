import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());

        StringTokenizer st = new StringTokenizer(br.readLine());
        int[] arr = new int[N + 1];
        for(int i = 1; i <= N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        Stack<Integer> stack = new Stack<>(); // 번호 스택
        int[] count = new int[N + 1]; // 보이는 건물 개수
        int[] num = new int[N + 1]; // 보이는 건물

        // 왼쪽
        for(int i = 1; i <= N; i++) {
            // 작은 건물 pop
            while(!stack.isEmpty() && arr[stack.peek()] <= arr[i]) {
                stack.pop();
            }
            // 왼쪽으로 보이는 건물 수
            count[i] += stack.size();
            if (!stack.isEmpty()) {
                num[i] = stack.peek();
            }
            stack.push(i);
        }

        // 오른쪽
        stack = new Stack<>();
        for (int i = N; i >= 1; i--) {
            while (!stack.isEmpty() && arr[stack.peek()] <= arr[i]) {
                stack.pop();
            }
            count[i] += stack.size();
            if (!stack.isEmpty()){
                int r = stack.peek();
                // 왼쪽에 없음 or 더 빠른 번호
                if (num[i] == 0 || r - i < i - num[i]) {
                    num[i] = r;
                }
            }
            stack.push(i);
        }

        // 출력
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= N; i++) {
            if (count[i] == 0)  {
                sb.append("0" + "\n");
            } else {
                sb.append(count[i]).append(" ").append(num[i]).append("\n");
            }
        }
        System.out.print(sb);
    }
}
