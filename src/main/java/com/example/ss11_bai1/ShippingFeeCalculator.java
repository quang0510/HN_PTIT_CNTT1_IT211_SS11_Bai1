package com.example.ss11_bai1;

public class ShippingFeeCalculator {

    public double calculateFee(double weightKg, double distanceKm) {

        if (weightKg <= 0 || distanceKm <= 0) {
            throw new IllegalArgumentException("Weight and distance must be positive");
        }

        double weightFee;

        if (weightKg <= 1) {
            weightFee = 50000;
        } else {

            // làm tròn lên phần vượt quá 1kg
            double extraKg = Math.ceil(weightKg - 1);

            weightFee = 50000 + (extraKg * 10000);
        }

        double distanceFee;

        if (distanceKm < 10) {

            distanceFee = 0;

        } else if (distanceKm < 50) {

            distanceFee = distanceKm * 5000;

        } else {

            // 10 -> 49 km
            double firstTier = 40 * 5000;

            // từ km thứ 50 trở đi
            double secondTier = (distanceKm - 50) * 4000;

            distanceFee = firstTier + secondTier + 4000;
        }

        return weightFee + distanceFee;
    }
}