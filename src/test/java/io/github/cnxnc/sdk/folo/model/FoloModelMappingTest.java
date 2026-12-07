package io.github.cnxnc.sdk.folo.model;

import io.github.cnxnc.sdk.folo.rio.FeedInfoItemRo;
import io.github.cnxnc.sdk.folo.rio.ListInfoItemRo;
import io.github.cnxnc.sdk.folo.rio.SubscriptionRo;
import io.github.cnxnc.sdk.folo.util.ExtJSONUtil;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 模型层字段映射的单元测试
 *
 * <p>重点验证三类容易出错的结构：</p>
 * <ul>
 *   <li>用 {@code @JsonProperty} 固定为接口原始字段名的属性（如 {@code private}）；</li>
 *   <li>嵌套对象与集合的映射（如 Feed 详情中的 feed / entries / analytics）；</li>
 *   <li>Lombok 之外手工声明的访问器（如 {@code User#getAnonymous}）。</li>
 * </ul>
 *
 * @author CNXNC
 * @since 20261207
 */
class FoloModelMappingTest {

    @Test
    void subscriptionShouldMapPrivateFieldToPrivateValue() {
        String json = """
                {"userId":"u-1","feedId":"f-1","title":"订阅标题","listId":"l-1",
                 "category":"tech","private":true,"view":3}
                """;
        SubscriptionRo ro = ExtJSONUtil.parseObject(json, SubscriptionRo.class);

        assertNotNull(ro);
        assertEquals("u-1", ro.getUserId());
        assertEquals("f-1", ro.getFeedId());
        assertEquals("订阅标题", ro.getTitle());
        assertEquals("l-1", ro.getListId());
        assertEquals("tech", ro.getCategory());
        assertEquals(Boolean.TRUE, ro.getPrivateValue());
        assertEquals(Integer.valueOf(3), ro.getView());
    }

    @Test
    void subscriptionShouldDefaultPrivateToNullWhenAbsent() {
        SubscriptionRo ro = ExtJSONUtil.parseObject("{\"userId\":\"u-1\"}", SubscriptionRo.class);
        assertNotNull(ro);
        assertNull(ro.getPrivateValue());
    }

    @Test
    void feedInfoShouldMapNestedStructures() {
        String json = """
                {"feed":{"id":"f-1","title":"源标题","url":"https://feed.example/rss","type":"rss"},
                 "entries":[{"id":"e-1","title":"条目一","url":"https://feed.example/1","author":"ACANX"}],
                 "readCount":10,"subscriptionCount":2,
                 "analytics":{"view":99}}
                """;
        FeedInfoItemRo ro = ExtJSONUtil.parseObject(json, FeedInfoItemRo.class);

        assertNotNull(ro);
        assertNotNull(ro.getFeed());
        assertEquals("f-1", ro.getFeed().getId());
        assertEquals("源标题", ro.getFeed().getTitle());
        assertEquals("rss", ro.getFeed().getType());

        assertNotNull(ro.getEntries());
        assertEquals(1, ro.getEntries().size());
        assertEquals("e-1", ro.getEntries().get(0).getId());
        assertEquals("ACANX", ro.getEntries().get(0).getAuthor());

        assertEquals(Integer.valueOf(10), ro.getReadCount());
        assertEquals(Integer.valueOf(2), ro.getSubscriptionCount());
        assertNotNull(ro.getAnalytics());
        assertEquals(Integer.valueOf(99), ro.getAnalytics().getView());
    }

    @Test
    void listInfoShouldMapFeedListAndEntries() {
        String json = """
                {"list":{"id":"l-1","title":"列表标题","type":"list","view":7},
                 "entries":[{"id":"e-1","title":"条目一"}],
                 "feedCount":2,"readCount":5,"subscriptionCount":1}
                """;
        ListInfoItemRo ro = ExtJSONUtil.parseObject(json, ListInfoItemRo.class);

        assertNotNull(ro);
        assertNotNull(ro.getList());
        assertEquals("l-1", ro.getList().getId());
        assertEquals("列表标题", ro.getList().getTitle());
        assertEquals(7, ro.getList().getView());
        assertEquals(1, ro.getEntries().size());
        assertEquals(Integer.valueOf(2), ro.getFeedCount());
        assertEquals(Integer.valueOf(5), ro.getReadCount());
        assertEquals(Integer.valueOf(1), ro.getSubscriptionCount());
    }

    @Test
    void userShouldExposeAnonymousAccessors() {
        User user = new User();
        user.setAnonymous(Boolean.TRUE);
        assertEquals(Boolean.TRUE, user.getAnonymous());

        user.setAnonymous(Boolean.FALSE);
        assertEquals(Boolean.FALSE, user.getAnonymous());

        user.setAnonymous(null);
        assertNull(user.getAnonymous());
    }

    @Test
    void userShouldKeepOtherBasicFields() {
        User user = new User();
        user.setId("u-1");
        user.setName("ACANX");
        user.setHandle("acanx");
        user.setImage("https://cdn.example/u.png");

        assertEquals("u-1", user.getId());
        assertEquals("ACANX", user.getName());
        assertEquals("acanx", user.getHandle());
        assertEquals("https://cdn.example/u.png", user.getImage());
    }

    @Test
    void mediaShouldKeepPrimitiveFields() {
        Media media = new Media();
        media.setUrl("https://cdn.example/a.png");
        media.setType("photo");
        media.setWidth(640);
        media.setHeight(480);
        media.setBlurhash("LKO2");

        assertEquals("https://cdn.example/a.png", media.getUrl());
        assertEquals("photo", media.getType());
        assertEquals(Integer.valueOf(640), media.getWidth());
        assertEquals(Integer.valueOf(480), media.getHeight());
        assertEquals("LKO2", media.getBlurhash());
    }

    @Test
    void feedEntryShouldExposeTextFields() {
        FeedEntry entry = new FeedEntry();
        entry.setId("e-1");
        entry.setFeedId("f-1");
        entry.setTitle("条目");
        entry.setUrl("https://feed.example/1");
        entry.setReadCount(12);

        assertEquals("e-1", entry.getId());
        assertEquals("f-1", entry.getFeedId());
        assertEquals("条目", entry.getTitle());
        assertEquals("https://feed.example/1", entry.getUrl());
        assertEquals(Integer.valueOf(12), entry.getReadCount());

        // Lombok 生成的 equals / hashCode 至少应满足自反性
        assertEquals(entry, entry);
        assertTrue(entry.toString().startsWith("FeedEntry("));
    }
}
