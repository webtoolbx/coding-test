package com.leetcode;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * 46. Permutations
 * 백트래킹: visited 로 사용한 숫자를 표시하고, 넣고 → 재귀 → 빼기(원상복구).
 * 시간 O(n * n!), 공간 O(n) (결과 제외)
 * 다른 방법: swap 백트래킹 (permuteSwap) - visited 배열 없이 배열 자체를 바꿔가며 자리를 확정.
 */
public class Q46_Permutations {

    @Test
    void test() {
        assertThat(new Q46_Permutations().permute(new int[]{1, 2, 3})).containsExactlyInAnyOrder(
                List.of(1, 2, 3), List.of(1, 3, 2), List.of(2, 1, 3),
                List.of(2, 3, 1), List.of(3, 1, 2), List.of(3, 2, 1));
        assertThat(new Q46_Permutations().permute(new int[]{0, 1}))
                .containsExactlyInAnyOrder(List.of(0, 1), List.of(1, 0));
        assertThat(new Q46_Permutations().permute(new int[]{1})).containsExactly(List.of(1));

        assertThat(permuteSwap(new int[]{1, 2, 3}))
                .containsExactlyInAnyOrderElementsOf(new Q46_Permutations().permute(new int[]{1, 2, 3}));
    }

    List<List<Integer>> result = new ArrayList<>();

    public List<List<Integer>> permute(int[] nums) {
        boolean[] visited = new boolean[nums.length];
        permutation(nums, visited, new ArrayList<>());
        return result;
    }

    private void permutation(int[] nums, boolean[] visited, List<Integer> list) {
        if (list.size() == nums.length) {
            result.add(new ArrayList<>(list)); // 복사본 저장 (list 는 계속 바뀜)
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (!visited[i]) {
                // 방문하지 않았다면 넣고 다음 → 돌아오면 원상복구
                visited[i] = true;
                list.add(nums[i]);
                permutation(nums, visited, list);
                list.removeLast();
                visited[i] = false;
            }
        }
    }

    // swap 방식: start 자리에 올 숫자를 하나씩 골라 고정하고 나머지를 재귀
    public List<List<Integer>> permuteSwap(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        swapPermute(nums, 0, res);
        return res;
    }

    private void swapPermute(int[] nums, int start, List<List<Integer>> res) {
        if (start == nums.length) {
            List<Integer> perm = new ArrayList<>(nums.length);
            for (int n : nums) perm.add(n);
            res.add(perm);
            return;
        }
        for (int i = start; i < nums.length; i++) {
            swap(nums, start, i);
            swapPermute(nums, start + 1, res);
            swap(nums, start, i); // 원상복구
        }
    }

    private void swap(int[] nums, int a, int b) {
        int t = nums[a];
        nums[a] = nums[b];
        nums[b] = t;
    }
}
