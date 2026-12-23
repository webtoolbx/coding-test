package com.leetcode;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * 39. Combination Sum
 * 백트래킹: start 부터만 골라 중복 조합을 막고, 같은 숫자를 다시 쓸 수 있도록 재귀에 i 를 그대로 넘긴다.
 * 시간 O(n^(target/min) * target/min) 상한, 공간 O(target/min) (결과 제외)
 */
public class Q39_CombinationSum {

    @Test
    void test() {
        assertThat(combinationSum(new int[]{2, 3, 6, 7}, 7))
                .containsExactlyInAnyOrder(List.of(2, 2, 3), List.of(7));
        assertThat(combinationSum(new int[]{2, 3, 5}, 8))
                .containsExactlyInAnyOrder(List.of(2, 2, 2, 2), List.of(2, 3, 3), List.of(3, 5));
        assertThat(combinationSum(new int[]{2}, 1)).isEmpty();
    }

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        dfs(candidates, 0, target, new ArrayList<>(), result);
        return result;
    }

    private void dfs(int[] c, int start, int remain, List<Integer> path, List<List<Integer>> result){
        if(remain == 0){
            result.add(new ArrayList<>(path));
            return;
        }
        for(int i = start; i < c.length; i++){
            if(c[i] > remain) continue;
            path.add(c[i]);
            dfs(c, i, remain - c[i], path, result);
            path.removeLast();
        }
    }
}
