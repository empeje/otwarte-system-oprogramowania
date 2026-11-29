package io.mpj.core;

import java.util.Base64;

public class HexTobase64 {
    public String convertToBase64(String inputHexString) {
        byte[] decodedHex = hexToBytes(inputHexString);

        return Base64.getEncoder().encodeToString(decodedHex);
    }

    public static byte[] hexToBytes(String s) {
        /*
         * While each character of hexstring is one number (4 bits), two characters represent
         * a full byte (8 bits). Therefore, the length of the byte array is half the length of the
         * hex string.
         *
         * It is also called nibble (4 bits).
         *
         * Example: For hex pair "49" (4 = 0100, 9 = 1001):
         * - High nibble (4) shifted left by 4: 0100 << 4 = 01000000 (64 in decimal)
         * - Add low nibble (9): 01000000 + 1001 = 01001001 (73 in decimal)
         */
        int len = s.length();
        byte[] data = new byte[len / 2];
        for (int i = 0; i < len; i += 2) {
            int lowerNibble = Character.digit(s.charAt(i), 16);
            int higherNibble = Character.digit(s.charAt(i + 1), 16);
            data[i / 2] = (byte) ((lowerNibble << 4) + higherNibble);
        }
        return data;
    }

    public static String bytesToHex(byte[] bytes) {
        return bytesToHex(bytes, false);
    }

    /**
     * Converts a byte array to a hexadecimal string.
     * Each byte (8 bits) is represented by two hex digits (4 bits each).
     * The 0xff & b masks the byte to treat it as unsigned (0-255).
     * If formatted is true, single-digit hex values get a leading '0' for consistent 2-character output.
     */
    public static String bytesToHex(byte[] bytes, boolean formatted) {
        StringBuilder hexString = new StringBuilder();
        for (byte b : bytes) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1 && formatted) hexString.append('0');
            hexString.append(hex);
        }
        return hexString.toString();
    }
}
