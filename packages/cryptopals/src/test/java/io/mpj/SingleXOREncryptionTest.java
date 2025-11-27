package io.mpj;

import io.mpj.core.HexTobase64;
import io.mpj.core.SingleXOREncryption;
import org.junit.Test;

public class SingleXOREncryptionTest {
    @Test
    public void bruteForce() {
        // Problem URL: https://cryptopals.com/sets/1/challenges/3
        String encryptedHexString = "1b37373331363f78151b7f2b783431333d78397828372d363c78373e783a393b3736";
        for (int key = 0; key < 256; key++) {
            String decryptedString = SingleXOREncryption.decrypt(encryptedHexString, (char) key);
            System.out.printf("Key: %02X | Decrypted: %s%n", key, decryptedString);
        }
    }
}
