package io.github.cnxnc.sdk.folo.util;

import com.acanx.util.BoolUtil;

/**
 * ValueTransformer
 *
 * @author CNXNC
 * @since 20261206
 */
public class ValueTransformer {


    public static String booleanToStr(Boolean b) {
        return BoolUtil.booleanToStr(b);
    }

    public static Character booleanToChar(Boolean b) {
        return BoolUtil.booleanToChar(b);
    }


}
