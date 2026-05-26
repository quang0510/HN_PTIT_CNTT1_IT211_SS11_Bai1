package com.example.ss11_bai1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class ShippingFeeCalculatorTest {
    private ShippingFeeCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new ShippingFeeCalculator();
    }

    @Test
    void shouldCalculateFee_WhenWeightLessThanOrEqual1Kg_AndDistanceLessThan10Km() {
        double fee = calculator.calculateFee(1, 5);

        assertThat(fee).isEqualTo(50000);
    }

    @Test
    void shouldCalculateFee_WhenWeightGreaterThan1Kg_AndDistanceBetween10And50() {
        double fee = calculator.calculateFee(3, 20);

        assertThat(fee).isEqualTo(170000);
    }

    @Test
    void shouldCalculateFee_WhenWeightIsDecimal_AndDistanceGreaterThan50() {
        double fee = calculator.calculateFee(1.5, 60);

        assertThat(fee).isEqualTo(304000);
    }

    @Test
    void shouldCalculateCorrectly_WhenDistanceEquals10Km() {
        double fee = calculator.calculateFee(1, 10);

        assertThat(fee).isEqualTo(100000);
    }

    @Test
    void shouldCalculateCorrectly_WhenDistanceEquals50Km() {
        double fee = calculator.calculateFee(1, 50);

        assertThat(fee).isEqualTo(254000);
    }

    @Test
    void shouldThrowException_WhenWeightInvalid() {
        assertThatThrownBy(() -> calculator.calculateFee(0, 10))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Weight and distance must be positive");
    }

    @Test
    void shouldThrowException_WhenDistanceInvalid() {
        assertThatThrownBy(() -> calculator.calculateFee(1, -5))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Weight and distance must be positive");
    }
}