package org.zjh.algo.hot100;

import java.util.HashMap;
import java.util.Map;

/**
 * 给定两个字符串 s 和 t，长度分别是 m 和 n，返回 s 中的 最短窗口 子串，使得该子串包含 t 中的每一个字符（包括重复字符）。如果没有这样的子串，返回空字符串 ""。
 * 测试用例保证答案唯一。
 *
 * @author kayson
 * @date 2026/5/20
 */
public class Problem12MinWindow {

    private Map<Character, Integer> origin = new HashMap<>();
    private Map<Character, Integer> count = new HashMap<>();

    public String minWindow(String s, String t) {
        for (int i = 0; i < t.length(); i++) {
            origin.put(t.charAt(i), origin.getOrDefault(t.charAt(i), 0) + 1);
        }

        int left = 0;
        int right = 0;
        int sLen = s.length();
        int len = Integer.MAX_VALUE;
        int i = 0;
        int j = 0;
        while (right < sLen) {
            if (origin.containsKey(s.charAt(right))) {
                count.put(s.charAt(right), count.getOrDefault(s.charAt(right), 0) + 1);
            }
            while (check() && left <= right) {
                if (len > right - left + 1) {
                    len = right - left + 1;
                    i = left;
                    j = left + len;
                }
                if (origin.containsKey(s.charAt(left))) {
                    count.put(s.charAt(left), count.getOrDefault(s.charAt(left), 0) - 1);
                }
                left++;
            }
            right++;
        }
        return len > 0 ? s.substring(i, j) : "";
    }

    private boolean check() {
        for (Map.Entry<Character, Integer> entry : origin.entrySet()) {
            Character key = entry.getKey();
            Integer value = entry.getValue();
            if (count.getOrDefault(key, 0) < value) {
                return false;
            }
        }
        return true;
    }
}
