package io.github.cnxnc.sdk.folo.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link FoloRestResult} 的单元测试
 *
 * <p>覆盖构造器默认码值、读写访问器、{@code equals} / {@code hashCode} / {@code toString}。
 * 该类是所有接口返回的统一包装结构，行为变更会直接影响全部调用方。</p>
 *
 * @author CNXNC
 * @since 20261207
 */
class FoloRestResultTest {

    @Test
    void dataOnlyConstructorShouldUseZeroCode() {
        FoloRestResult<String> result = new FoloRestResult<>("data");
        assertEquals(Integer.valueOf(0), result.getCode());
        assertEquals("data", result.getData());
    }

    @Test
    void noArgsConstructorShouldSupportJsonDeserialization() {
        FoloRestResult<String> result = new FoloRestResult<>();
        assertNull(result.getCode());
        assertNull(result.getData());

        result.setCode(0);
        result.setData("data");
        assertEquals(new FoloRestResult<>("data"), result);
    }

    @Test
    void fullConstructorShouldKeepGivenCode() {
        FoloRestResult<String> result = new FoloRestResult<>(500, "error");
        assertEquals(Integer.valueOf(500), result.getCode());
        assertEquals("error", result.getData());
    }

    @Test
    void settersShouldReplaceValues() {
        FoloRestResult<String> result = new FoloRestResult<>("old");
        result.setCode(1);
        result.setData("new");
        assertEquals(Integer.valueOf(1), result.getCode());
        assertEquals("new", result.getData());
    }

    @Test
    void nullableDataShouldBeAllowed() {
        FoloRestResult<String> result = new FoloRestResult<>(0, null);
        assertNull(result.getData());
    }

    @Test
    void equalsShouldCompareCodeAndData() {
        assertEquals(new FoloRestResult<>("x"), new FoloRestResult<>(0, "x"));
        assertNotEquals(new FoloRestResult<>("x"), new FoloRestResult<>(1, "x"));
        assertNotEquals(new FoloRestResult<>("x"), new FoloRestResult<>("y"));
        assertFalse(new FoloRestResult<>("x").equals(null));
        assertFalse(new FoloRestResult<>("x").equals("x"));
    }

    @Test
    void hashCodeShouldBeConsistentWithEquals() {
        FoloRestResult<String> left = new FoloRestResult<>("x");
        FoloRestResult<String> right = new FoloRestResult<>(0, "x");
        assertEquals(left, right);
        assertEquals(left.hashCode(), right.hashCode());
    }

    @Test
    void toStringShouldExposeCodeAndData() {
        String text = new FoloRestResult<>("payload").toString();
        assertTrue(text.startsWith("FoloRestResult{"));
        assertTrue(text.contains("code=0"));
        assertTrue(text.contains("data=payload"));
    }
}
