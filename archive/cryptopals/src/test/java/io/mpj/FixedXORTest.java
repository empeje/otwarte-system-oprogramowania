package io.mpj;

import io.mpj.core.FixedXOR;
import org.junit.Test;

import static io.mpj.core.HexTobase64.bytesToHex;
import static org.junit.Assert.assertEquals;

public class FixedXORTest {

    @Test
    public void shouldBeAbleToXORTwoHexStrings() {
        // Problem URL: https://cryptopals.com/sets/1/challenges/2
        String inputHexString1 = "1c0111001f010100061a024b53535009181c";
        String inputHexString2 = "686974207468652062756c6c277320657965";
        String expectedOutputHexString = "746865206b696420646f6e277420706c6179";

        assertEquals(
                expectedOutputHexString,
                bytesToHex(
                        FixedXOR.xor(
                                inputHexString1,
                                inputHexString2
                        )
                )
        );
    }
}
