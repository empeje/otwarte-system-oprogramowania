package io.mpj;

import io.mpj.core.HexTobase64;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class HexToBase64Test {
    private final HexTobase64 hexTobase64 = new HexTobase64();

    @Test
    public void shouldBeAbleToConvertHexTobase64() {
        // Problem URL: https://cryptopals.com/sets/1/challenges/1
        String inputHexString = "49276d206b696c6c696e6720796f757220627261696e206c696b65206120706f69736f6e6f7573206d757368726f6f6d";
        String expectedOutput = "SSdtIGtpbGxpbmcgeW91ciBicmFpbiBsaWtlIGEgcG9pc29ub3VzIG11c2hyb29t";
        assertEquals(expectedOutput, hexTobase64.convertToBase64(inputHexString));
    }
}
