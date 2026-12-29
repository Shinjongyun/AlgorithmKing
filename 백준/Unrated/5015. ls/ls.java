import java.util.*;
import java.io.*;

class Main {

    static int n;
    static boolean[] answer;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String pattern = br.readLine();
        n = Integer.parseInt(br.readLine());

        answer = new boolean[n];
        String[] arr = new String[n];

        String[] split = pattern.split("\\*", -1);

        for (int idx = 0; idx < n; idx++) {
            String cur = br.readLine();
            arr[idx] = cur;

            String prefix = split[0];
            String suffix = split[split.length - 1];

            // 전처리
            if (!cur.startsWith(prefix)) continue;
            if (!cur.endsWith(suffix)) continue;
            if (cur.length() < prefix.length() + suffix.length()) continue;

            int start = prefix.length();
            int end = cur.length() - suffix.length();

            boolean flag = true;

            // 중간 문자열 탐색
            for (int i = 1; i < split.length - 1; i++) {
                String now = split[i];
                int length = now.length();

                boolean found = false;

                for (int j = start; j <= end - length; j++) {

                    if (cur.substring(j, j + length).equals(now)) {
                        start = j + length;
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    flag = false;
                    break;
                }
            }

            answer[idx] = flag;
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n; i++) {
            if (answer[i]) {
                sb.append(arr[i]);
                sb.append("\n");
            }
        }

        System.out.print(sb.toString());
    }
}