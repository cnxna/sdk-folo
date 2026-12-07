package io.github.cnxnc.sdk.folo.model;

import io.github.cnxnc.sdk.folo.rio.RankingItemRo;
import org.junit.jupiter.api.Test;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * {@link TypeReference} 的单元测试
 *
 * <p>该类是客户端泛型反序列化的关键：必须在运行期保留泛型实参。
 * 测试覆盖简单泛型、多层嵌套泛型，以及未指定类型参数时应抛出的异常。</p>
 *
 * @author CNXNC
 * @since 20261207
 */
class TypeReferenceTest {

    @Test
    void shouldCaptureSimpleGenericArgument() {
        TypeReference<List<String>> reference = new TypeReference<>() {
        };
        Type type = reference.getType();
        assertNotNull(type);
        assertInstanceOf(ParameterizedType.class, type);

        ParameterizedType parameterizedType = (ParameterizedType) type;
        assertEquals(List.class, parameterizedType.getRawType());
        assertArrayEquals(new Type[]{String.class}, parameterizedType.getActualTypeArguments());
    }

    @Test
    void shouldCaptureNestedGenericArgument() {
        TypeReference<FoloRestResult<List<RankingItemRo>>> reference = new TypeReference<>() {
        };
        Type type = reference.getType();
        assertNotNull(type);
        assertInstanceOf(ParameterizedType.class, type);

        ParameterizedType parameterizedType = (ParameterizedType) type;
        assertEquals(FoloRestResult.class, parameterizedType.getRawType());

        Type firstArgument = parameterizedType.getActualTypeArguments()[0];
        assertInstanceOf(ParameterizedType.class, firstArgument);
        assertEquals(List.class, ((ParameterizedType) firstArgument).getRawType());
        assertArrayEquals(
                new Type[]{RankingItemRo.class},
                ((ParameterizedType) firstArgument).getActualTypeArguments());
    }

    @Test
    void shouldFailWhenConstructedWithoutTypeArgument() {
        assertThrows(IllegalArgumentException.class, RawTypeReference::new);
    }

    /**
     * 故意以原始类型继承，用于验证构造期的防御逻辑
     */
    @SuppressWarnings("rawtypes")
    private static final class RawTypeReference extends TypeReference {
    }
}
