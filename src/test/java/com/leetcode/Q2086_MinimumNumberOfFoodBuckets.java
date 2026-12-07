package com.leetcode;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * 2086. Minimum Number of Food Buckets to Feed the Hamsters
 * 오른쪽 우선 그리디: 오른쪽 통은 i+2 햄스터까지 먹일 수 있어 왼쪽보다 손해가 없다.
 * 시간 O(n), 공간 O(1)
 */
public class Q2086_MinimumNumberOfFoodBuckets {

    @Test
    void test() {
        assertThat(minimumBuckets("H..H")).isEqualTo(2);
        assertThat(minimumBuckets(".H.H.")).isEqualTo(1);
        assertThat(minimumBuckets(".HHH.")).isEqualTo(-1);
        assertThat(minimumBuckets("H")).isEqualTo(-1);
    }

    public int minimumBuckets(String hamsters) {
        // 1. 오른쪽을 채웠다면 +3 (i = i+2 와 루프의 i++ 합산)
        // 2. 비어있지 않다면 왼쪽이라도 배정
        // 3. 양쪽 다 없다면 -1 리턴

        int size = hamsters.length();
        int result = 0;

        for(int i = 0; i < size; i++){
            if(hamsters.charAt(i) != 'H'){
                continue;
            }
            if(i + 1 < size && hamsters.charAt(i+1) == '.'){
                // 1. 오른쪽 비었다면 오른쪽 배정
                result++;
                i = i+2;
            } else if (i-1 >= 0 && hamsters.charAt(i-1) == '.'){
                // 2. 비어있지 않다면 왼쪽이라도 배정
                result++;
            } else {
                // 3. 양쪽 다 없다면 -1 리턴
                return -1;
            }
        }

        return result;
    }
}
