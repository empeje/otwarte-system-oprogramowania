package io.mpj.core;

public class SingleXOREncryption {
    public static String decrypt(String encryptedHexString, char key) {
        // Convert key char to hex byte string (e.g., 'A' -> "41")
        String keyHex = String.format("%02x", (byte) key);
        // Pad/repeat keyHex to match the length of encryptedHexString
        int len = encryptedHexString.length();
        StringBuilder paddedKey = new StringBuilder();
        while (paddedKey.length() < len) {
            paddedKey.append(keyHex);
        }
        String paddedKeyHex = paddedKey.substring(0, len);
        System.out.println(paddedKeyHex);
        byte[] decryptedBytes = FixedXOR.xor(encryptedHexString, paddedKeyHex);
        return HexTobase64.bytesToHex(decryptedBytes);
    }
}
