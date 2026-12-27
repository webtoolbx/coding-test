package com.leetcode;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * 3894. Traffic Signal Color
 * timer 값의 구간(0 / 30 / 31~90 / 그 외)에 따라 신호 색을 반환한다.
 * 시간 O(1), 공간 O(1)
 */
public class Q3894_TrafficSignalColor {

    @Test
    void test() {
        assertThat(trafficSignal(0)).isEqualTo("Green");
        assertThat(trafficSignal(30)).isEqualTo("Orange");
        // 경계값 확인
        assertThat(trafficSignal(29)).isEqualTo("Invalid");
        assertThat(trafficSignal(31)).isEqualTo("Red");
        assertThat(trafficSignal(90)).isEqualTo("Red");
        assertThat(trafficSignal(91)).isEqualTo("Invalid");
    }

    public String trafficSignal(int timer) {
        if(timer == 0){
            return "Green";
        } else if(timer == 30){
            return "Orange";
        } else if(timer > 30 && timer <= 90){
            return "Red";
        } else {
            return "Invalid";
        }
    }
}
