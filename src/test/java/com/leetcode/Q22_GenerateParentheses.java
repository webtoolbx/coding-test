package com.leetcode;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * 22. Generate Parentheses
 * 백트래킹: '(' 는 n 개까지, ')' 는 아직 안 닫힌 '(' 가 있을 때(left > right)만 추가한다.
 * 시간 O(4^n / √n), 공간 O(n) (결과 제외)
 */
public class Q22_GenerateParentheses {

    @Test
    void test() {
        assertThat(generateParenthesis(3))
                .containsExactlyInAnyOrder("((()))", "(()())", "(())()", "()(())", "()()()");
        assertThat(generateParenthesis(1)).containsExactly("()");
        // 결과 개수는 카탈란 수
        assertThat(generateParenthesis(8)).hasSize(1430).doesNotHaveDuplicates();
    }

    public List<String> generateParenthesis(int n) {
        // 언제 열리고 언제 닫히냐
        // 왼쪽에 '(' 가 몇개 있느냐에 따라 닫을 수 있느냐 없느냐가 정해짐
        List<String> result = new ArrayList<>();
        tracking(n, 0, 0, new StringBuilder(), result);
        return result;
    }

    private void tracking(int n, int left, int right, StringBuilder cur, List<String> result){
        if(cur.length() == n * 2){
            result.add(cur.toString());
            return;
        }

        // ( 추가가능하면 추가
        if(left < n){
            cur.append("(");
            tracking(n, left+1, right, cur, result);
            cur.deleteCharAt(cur.length()-1);
        }

        if(left > right && right < n){
            cur.append(")");
            tracking(n, left, right+1, cur, result);
            cur.deleteCharAt(cur.length()-1);
        }
    }
}
