package com.sysco.cdm.eiresolver.util;

/**
 * Resolver utility function
 *
 * @author : ralw0871
 * date : 5/12/26
 */
public class ResolverUtil {

    /**
     * PURCHASING_ENTITY
     * SUVC
     * VENDOR
     * HOUSE
     * WHSE
     * ITEM
     */
    private ResolverUtil() {
    }

    /**
     * Convert binary to decimal
     *
     * @param value : [String] Binary value
     * @return : [Integer] Converted decimal value
     */
    public static int binaryToDecimal(String value) {
        return Integer.parseUnsignedInt(value, 2);
    }

    /**
     * Convert decimal to binary
     *
     * @param value : [Integer] Decimal value
     * @return : [String] Converted binary value
     */
    public static String decimalToBinary(int value) {
        return String.format("%6s", Integer.toBinaryString(value)).replace(' ', '0');
    }
}
