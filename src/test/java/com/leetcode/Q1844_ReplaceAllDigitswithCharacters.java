package com.leetcode;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * 1844. Replace All Digits with Characters
 * 홀수 인덱스의 숫자 n을 바로 앞 문자에서 n만큼 민 문자(shift)로 바꾼다.
 * 시간 O(n), 공간 O(n)
 */
public class Q1844_ReplaceAllDigitswithCharacters {

    @Test
    void test() {
        assertThat(replaceDigits("a1c1e1")).isEqualTo("abcdef");
        assertThat(replaceDigits("a1b2c3d4e")).isEqualTo("abbdcfdhe");
        assertThat(replaceDigits("z")).isEqualTo("z");
    }

    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        int size = s.length();

        for(int i = 0; i < size; i++){
            if(i % 2 == 0){
                // 짝수 인덱스: 문자 그대로
                char ch = s.charAt(i);
                sb.append(ch);
            } else {
                // 홀수 인덱스: 앞 문자 + 숫자만큼 shift
                char ch = s.charAt(i-1);
                int n = s.charAt(i) - '0';
                sb.append((char) (ch + n));
            }
        }

        return sb.toString();
    }
}
