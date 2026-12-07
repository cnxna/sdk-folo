package io.github.cnxnc.sdk.folo.util;

import io.github.cnxnc.sdk.folo.model.FoloRestResult;
import io.github.cnxnc.sdk.folo.model.TypeReference;
import io.github.cnxnc.sdk.folo.rio.RankingItemRo;
import io.github.cnxnc.sdk.folo.rio.UserInfoRo;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * {@link ExtJSONUtil} 的单元测试
 *
 * <p>覆盖两条解析入口：{@code parseObject(json, Class)} 与 {@code parseObject(json, Type)}。
 * 后者是 {@code FoloClientV3} 的实际调用路径，用于验证泛型结构能被正确还原。</p>
 *
 * <p>断言只使用带 {@code @JsonProperty} 固定字段名的结构，避免受 JSON 库全局命名策略
 * （小驼峰 / 下划线）的影响。</p>
 *
 * @author CNXNC
 * @since 20261207
 */
class ExtJSONUtilTest {

    private static final String USER_JSON = """
            {"id":"u-1","name":"ACANX","handle":"acanx","image":"https://cdn.example/u.png",
             "createdAt":"2026-12-07T10:00:00","updatedAt":"2026-12-07T11:00:00","emailVerified":true}
            """;

    private static final String RANKING_JSON = """
            {"code":0,"data":[
              {"userId":"u-1","address":"addr-1","rank":1,"activityPoints":100,
               "prevActivityPoints":90,"score":95,"powerToken":"1000","level":3,
               "user":{"name":"ACANX","handle":"acanx","image":"https://cdn.example/u.png"}}
            ]}
            """;

    @Test
    void parseObjectByClassShouldMapFields() {
        UserInfoRo ro = ExtJSONUtil.parseObject(USER_JSON, UserInfoRo.class);
        assertNotNull(ro);
        assertEquals("u-1", ro.getId());
        assertEquals("ACANX", ro.getName());
        assertEquals("acanx", ro.getHandle());
        assertEquals("https://cdn.example/u.png", ro.getImage());
        assertEquals("2026-12-07T10:00:00", ro.getCreatedAt());
        assertEquals("2026-12-07T11:00:00", ro.getUpdatedAt());
        assertEquals(Boolean.TRUE, ro.getEmailVerified());
    }

    @Test
    void parseObjectByTypeShouldResolveGenericResult() {
        TypeReference<FoloRestResult<List<RankingItemRo>>> reference = new TypeReference<>() {
        };
        FoloRestResult<List<RankingItemRo>> result = ExtJSONUtil.parseObject(RANKING_JSON, reference.getType());

        assertNotNull(result);
        assertEquals(0, result.getCode().intValue());
        assertNotNull(result.getData());
        assertEquals(1, result.getData().size());

        RankingItemRo item = result.getData().get(0);
        assertEquals("u-1", item.getUserId());
        assertEquals(Integer.valueOf(1), item.getRank());
        assertEquals(Integer.valueOf(100), item.getActivityPoints());
        assertEquals("1000", item.getPowerToken());
        assertNotNull(item.getUser());
        assertEquals("ACANX", item.getUser().getName());
        assertEquals("acanx", item.getUser().getHandle());
    }

    @Test
    void parseObjectShouldRejectMalformedJson() {
        assertThrows(RuntimeException.class, () -> ExtJSONUtil.parseObject("{not-a-json", UserInfoRo.class));
    }

    @Test
    void parseObjectByTypeShouldRejectMalformedJson() {
        TypeReference<FoloRestResult<UserInfoRo>> reference = new TypeReference<>() {
        };
        assertThrows(RuntimeException.class,
                () -> ExtJSONUtil.parseObject("{\"code\":", reference.getType()));
    }
}
