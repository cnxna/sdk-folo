package io.github.cnxnc.sdk.folo;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link FoloClientV3} 的单元测试
 *
 * <p>该类的实例方法会发起真实 HTTP 请求，因此这里只覆盖不触网的部分：
 * 请求头装配、常量定义与凭据脱敏约束。</p>
 *
 * @author CNXNC
 * @since 20261207
 */
class FoloClientV3Test {

    @Test
    void setBasicHttpContextShouldPutUserAgentAndCookie() {
        FoloClientV3 client = new FoloClientV3("authjs.session-token=test-token");
        Map<String, String> header = new HashMap<>();

        client.setBasicHttpContext(header);

        assertEquals(FoloClientV3.USER_AGENT, header.get("user-agent"));
        assertEquals("authjs.session-token=test-token", header.get("cookie"));
    }

    @Test
    void defaultConstructorShouldProduceNullCookie() {
        FoloClientV3 client = new FoloClientV3();
        Map<String, String> header = new HashMap<>();

        client.setBasicHttpContext(header);

        assertEquals(FoloClientV3.USER_AGENT, header.get("user-agent"));
        assertTrue(header.containsKey("cookie"));
        assertNull(header.get("cookie"));
    }

    @Test
    void cookieShouldOverrideExistingHeaderValue() {
        FoloClientV3 client = new FoloClientV3("new-cookie");
        Map<String, String> header = new HashMap<>();
        header.put("cookie", "old-cookie");

        client.setBasicHttpContext(header);

        assertEquals("new-cookie", header.get("cookie"));
    }

    @Test
    void cookieSampleShouldNotContainRealCredential() {
        assertFalse(FoloClientV3.COOKIE_SAMPLE.isBlank());
        assertTrue(FoloClientV3.COOKIE_SAMPLE.contains("authjs.session-token="));
        assertTrue(FoloClientV3.COOKIE_SAMPLE.contains("<your-session-token>"),
                "COOKIE_SAMPLE 必须是占位值，不得内嵌真实登录凭据");
    }

    @Test
    void requestConstantsShouldBeExact() {
        assertEquals("GET", FoloClientV3.GET);
        assertEquals("content-type", FoloClientV3.CONTENT_TYPE);
        assertEquals("application/json", FoloClientV3.APPLICATION_JSON);
        assertTrue(FoloClientV3.USER_AGENT.startsWith("Mozilla/5.0"));
    }
}
