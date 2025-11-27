package io.mpj.core;

public class FixedXOR {
    public static byte[] xor(String hexString1, String hexString2) {
        byte[] a = HexTobase64.hexToBytes(hexString1);
        byte[] b = HexTobase64.hexToBytes(hexString2);
        if (a.length != b.length) {
            throw new IllegalArgumentException("Input byte arrays must have the same length");
        }
        byte[] result = new byte[a.length];
        for (int i = 0; i < a.length; i++) {
            result[i] = (byte) (a[i] ^ b[i]);
        }
        return result;
    }
}
