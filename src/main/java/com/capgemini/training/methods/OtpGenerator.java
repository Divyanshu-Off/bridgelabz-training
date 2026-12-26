package com.capgemini.training.methods;

/**
 * Generates 10 six-digit OTP numbers using Math.random() and verifies their uniqueness.
 *
 * @author Divyanshu
 * @since 26-12-2026
 */
public class OtpGenerator {

    private static final int OTP_COUNT = 10;

    public static int generateSixDigitOtp() {
        return (int) (Math.random() * 900000) + 100000;
    }

    public static boolean areOtpsUnique(int[] otps) {
        for (int i = 0; i < otps.length; i++) {
            for (int j = i + 1; j < otps.length; j++) {
                if (otps[i] == otps[j]) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[] otps = new int[OTP_COUNT];
        System.out.println("Generated OTPs:");
        for (int i = 0; i < otps.length; i++) {
            otps[i] = generateSixDigitOtp();
            System.out.println(otps[i]);
        }

        System.out.println("All OTPs unique: " + areOtpsUnique(otps));
    }
}
