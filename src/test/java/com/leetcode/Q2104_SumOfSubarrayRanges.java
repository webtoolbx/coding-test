package com.leetcode;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * 2104. Sum of Subarray Ranges
 * 시작점 i마다 j를 늘려가며 min/max를 갱신하고 (max - min)을 누적한다.
 * 길이 1 부분배열은 범위가 0이라 i는 n-2까지만 돈다.
 * 시간 O(n^2), 공간 O(1)
 */
public class Q2104_SumOfSubarrayRanges {

    @Test
    void test() {
        assertThat(subArrayRanges(new int[]{1, 2, 3})).isEqualTo(4);
        assertThat(subArrayRanges(new int[]{1, 3, 3})).isEqualTo(4);
        assertThat(subArrayRanges(new int[]{4, -2, -3, 4, 1})).isEqualTo(59);
        assertThat(subArrayRanges(new int[]{5})).isEqualTo(0);
        // int 오버플로우 확인: 범위 2e9인 부분배열들의 합
        assertThat(subArrayRanges(new int[]{-1_000_000_000, 1_000_000_000})).isEqualTo(2_000_000_000L);
    }

    public long subArrayRanges(int[] nums) {
        // 끝에서부터 sum 비교
        // 새로운거 하나 추가
        long result = 0;

        // two pointer?
        for(int i = 0; i < nums.length-1; i++){
            int min = nums[i];
            int max = nums[i];
            for(int j = i+1; j < nums.length; j++){
                min = Math.min(min, nums[j]);
                max = Math.max(max, nums[j]);
                result += (max - min);
            }
        }

        return result;
    }
}
