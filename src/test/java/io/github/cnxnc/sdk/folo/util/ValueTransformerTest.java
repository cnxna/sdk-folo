package io.github.cnxnc.sdk.folo.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * {@link ValueTransformer} 布尔值转换的单元测试
 *
 * <p>该工具类直接委托 AUtil 的 BoolUtil，测试用于锁定「真 → 1、假 → 0、空 → null」的外部契约。</p>
 *
 * @author CNXNC
 * @since 20261207
 */
class ValueTransformerTest {

    @Test
    void booleanToStrShouldReturnOneForTrue() {
        assertEquals("1", ValueTransformer.booleanToStr(Boolean.TRUE));
    }

    @Test
    void booleanToStrShouldReturnZeroForFalse() {
        assertEquals("0", ValueTransformer.booleanToStr(Boolean.FALSE));
    }

    @Test
    void booleanToStrShouldReturnNullForNull() {
        assertNull(ValueTransformer.booleanToStr(null));
    }

    @Test
    void booleanToCharShouldReturnOneForTrue() {
        assertEquals(Character.valueOf('1'), ValueTransformer.booleanToChar(Boolean.TRUE));
    }

    @Test
    void booleanToCharShouldReturnZeroForFalse() {
        assertEquals(Character.valueOf('0'), ValueTransformer.booleanToChar(Boolean.FALSE));
    }

    @Test
    void booleanToCharShouldReturnNullForNull() {
        assertNull(ValueTransformer.booleanToChar(null));
    }
}
