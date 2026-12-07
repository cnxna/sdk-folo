package io.github.cnxnc.sdk.folo.c;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link FoloConst} 常量定义的单元测试
 *
 * <p>锁定接口地址的拼接规则与交易类型列表的取值，防止常量被误改导致请求地址漂移。</p>
 *
 * @author CNXNC
 * @since 20261207
 */
class FoloConstTest {

    @Test
    void domainConstantsShouldBeExact() {
        assertEquals("https://app.folo.is/", FoloConst.FOLO_WEBSITE_PREFIX);
        assertEquals("https://api.folo.is/", FoloConst.FOLO_API_DOMAIN);
    }

    @Test
    void apiUrlsShouldBeBuiltOnApiDomain() {
        assertEquals(FoloConst.FOLO_API_DOMAIN + "wallets/ranking", FoloConst.URL_RANKING);
        assertEquals(FoloConst.FOLO_API_DOMAIN + "subscriptions?", FoloConst.URL_SUBSCRIPTION);
        assertEquals(FoloConst.FOLO_API_DOMAIN + "profiles?handle=", FoloConst.URL_USER_INFO);
        assertEquals(FoloConst.FOLO_API_DOMAIN + "wallets/transactions?fromOrToUserId=", FoloConst.URL_TRANSACTION);
        assertEquals(FoloConst.FOLO_API_DOMAIN + "feeds?id=", FoloConst.URL_FEED_INFO);
        assertEquals(FoloConst.FOLO_API_DOMAIN + "lists?listId=", FoloConst.URL_LIST_INFO);
    }

    @Test
    void allApiUrlsShouldStartWithApiDomain() {
        List<String> urls = List.of(
                FoloConst.URL_RANKING,
                FoloConst.URL_SUBSCRIPTION,
                FoloConst.URL_USER_INFO,
                FoloConst.URL_USER_PROFILE_BATCH,
                FoloConst.URL_TRANSACTION_BASE,
                FoloConst.URL_TRANSACTION,
                FoloConst.URL_FEED_INFO,
                FoloConst.URL_LIST_INFO,
                FoloConst.URL_FEED_ENTRY_INFO,
                FoloConst.URL_FEED_ENTRY_READ_HISTORY,
                FoloConst.URL_READ_ENTRY,
                FoloConst.URL_GET_STATUS_CONFIGS,
                FoloConst.URL_GET_SETTINGS,
                FoloConst.URL_GET_SESSION,
                FoloConst.URL_GET_WALLET,
                FoloConst.URL_CLAIM_CHECK,
                FoloConst.URL_CLAIM_DAILY,
                FoloConst.URL_TRENDING,
                FoloConst.URL_TRENDING_FEEDS
        );
        for (String url : urls) {
            assertNotNull(url);
            assertTrue(url.startsWith(FoloConst.FOLO_API_DOMAIN), "接口地址必须以 API 域名开头：" + url);
            assertFalse(url.isBlank(), "接口地址不能为空白");
        }
    }

    @Test
    void transactionTypesShouldKeepDeclaredOrder() {
        assertEquals(List.of("mint", "purchase", "tip", "airdrop", "withdraw"), FoloConst.TRANSACTION_TYPE);
        assertEquals(5, FoloConst.TRANSACTION_TYPE.size());
    }

    @Test
    void typeKeysShouldBeExact() {
        assertEquals("FOLLOW", FoloConst.FOLLOW);
        assertEquals("User", FoloConst.USER);
        assertEquals("Feed", FoloConst.FEED);
        assertEquals("List", FoloConst.LIST);
        assertEquals("PowerToken", FoloConst.POWER_TOKEN);
        assertEquals("FeedEntry", FoloConst.KEY_FEED_ENTRY);
        assertEquals("Done", FoloConst.KEY_DONE);
    }

    @Test
    void requestHeadersShouldBeExact() {
        assertEquals("Cookie", FoloConst.COOKIE);
        assertEquals("User-Agent", FoloConst.USER_AGENT);
        assertNotNull(FoloConst.USER_AGENT_VAL);
        assertTrue(FoloConst.USER_AGENT_VAL.startsWith("Mozilla/5.0"));
    }
}
