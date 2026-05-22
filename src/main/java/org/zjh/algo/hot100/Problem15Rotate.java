package org.zjh.algo.hot100;

/**
 * 给定一个整数数组 nums，将数组中的元素向右轮转 k 个位置，其中 k 是非负数。
 *
 * @author kayson
 * @date 2026/5/20
 */
public class Problem15Rotate {

    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k = k % n;
        int[] res = new int[n];
        int index = 0;
        for (int i = n - k; i < n; i++) {
            res[index++] = nums[i];
        }
        for (int i = 0; i < n - k; i++) {
            res[index++] = nums[i];
        }
        System.arraycopy(res, 0, nums, 0, n);
    }
}
