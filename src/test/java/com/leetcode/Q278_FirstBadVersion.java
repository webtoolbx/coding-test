package com.leetcode;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * 278. First Bad Version
 * 이진 탐색: mid 가 불량이면 mid 를 포함한 왼쪽, 정상이면 mid 다음부터 오른쪽으로 좁힌다.
 * 시간 O(log n), 공간 O(1)
 */
public class Q278_FirstBadVersion {

    // LeetCode 가 제공하는 VersionControl.isBadVersion 대체용
    private int bad;

    private boolean isBadVersion(int version) {
        return version >= bad;
    }

    @Test
    void test() {
        bad = 4;
        assertThat(firstBadVersion(5)).isEqualTo(4);
        bad = 1;
        assertThat(firstBadVersion(1)).isEqualTo(1);
        assertThat(firstBadVersion(10)).isEqualTo(1);
        // mid 계산 오버플로 확인
        bad = Integer.MAX_VALUE;
        assertThat(firstBadVersion(Integer.MAX_VALUE)).isEqualTo(Integer.MAX_VALUE);
    }

    public int firstBadVersion(int n) {
        // 이진 탐색
        int left = 1;
        int right = n;

        // 불량이면 왼쪽으로
        // 불량이 아니면 오른쪽으로
        while(left < right){
            int mid = left + (right - left) / 2;
            if(isBadVersion(mid)){
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }
}
