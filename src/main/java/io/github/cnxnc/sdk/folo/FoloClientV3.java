package io.github.cnxnc.sdk.folo;


import com.acanx.util.StringUtil;
import com.acanx.util.http.BaseHTTP;
import com.acanx.util.http.HRequest;
import com.acanx.util.http.HResponse;
import io.github.cnxnc.sdk.folo.c.FoloConst;
import io.github.cnxnc.sdk.folo.model.FoloRestResult;
import io.github.cnxnc.sdk.folo.model.TypeReference;
import io.github.cnxnc.sdk.folo.rio.FeedInfoItemRo;
import io.github.cnxnc.sdk.folo.rio.ListInfoItemRo;
import io.github.cnxnc.sdk.folo.rio.RankingItemRo;
import io.github.cnxnc.sdk.folo.rio.SubscriptionRo;
import io.github.cnxnc.sdk.folo.rio.TransactionRo;
import io.github.cnxnc.sdk.folo.rio.UserInfoRo;
import io.github.cnxnc.sdk.folo.util.ExtJSONUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * FoloApiClientV3
 *
 * @author CNXNC
 * @since 20261128
 */
public class FoloClientV3 {
    private static final Logger logger = LoggerFactory.getLogger(FoloClientV3.class);
    /**
     * Cookie 示例（占位值，请替换为自己的登录 Cookie）
     *
     * <p>形如 {@code authjs.session-token=<token>; __Secure-better-auth.session_token=<token>}。</p>
     */
    public static final String COOKIE_SAMPLE = "authjs.session-token=<your-session-token>; __Secure-better-auth.session_token=<your-session-token>";

    public static final String USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/155.0.0.0 Safari/537.36";
    public static final String CONTENT_TYPE = "content-type";
    public static final String APPLICATION_JSON = "application/json";
    public static final String GET = "GET";


    private String cookie;

    public FoloClientV3() {
    }

    public FoloClientV3(String cookie) {
        this.cookie = cookie;
    }

    public void setBasicHttpContext(Map<String,String> header) {
        header.put("user-agent", USER_AGENT);
        header.put("cookie", cookie);
    }


    /**
     *   获取用户排名数据
     *
     * <p>语义与 {@link #getUserRanking()} 完全一致，保留该方法仅为兼容既有调用。
     * 新代码请使用 {@link #getUserRanking()}，待下游迁移完成后本方法将被移除。</p>
     *
     * @return 接口返回结构
     */
    public FoloRestResult<List<RankingItemRo>> getFoloRanking() {
        TypeReference<FoloRestResult<List<RankingItemRo>>> typeRef = new TypeReference<>() {};
        Map<String, String> header = new HashMap<>();
        setBasicHttpContext(header);
        header.put(CONTENT_TYPE, APPLICATION_JSON);
        HRequest request = HRequest.builder().url(FoloConst.URL_RANKING).build();
        HResponse response = BaseHTTP.getHttpResponse(request);
        FoloRestResult<List<RankingItemRo>> resp = ExtJSONUtil.parseObject(response.getBody(), typeRef.getType());
        // 判断请求结果
        logger.info(printErrorOrUnExpectRequestRecordInfo(GET, response.getStatusCode(), FoloConst.URL_RANKING, resp));
        return resp;
    }

    /**
     *   获取用户排名数据
     *
     * <p>本方法为 {@link #getFoloRanking()} 的别名，方法名与 SDK 命名习惯保持一致，
     * 作为新旧方法过渡期的推荐入口。两者行为完全一致，下游完成迁移后可移除旧方法。</p>
     *
     * @return 接口返回结构
     */
    public FoloRestResult<List<RankingItemRo>> getUserRanking() {
        return getFoloRanking();
    }

    /**
     *   获取用户基本信息
     *
     * @param userId 用户 ID
     * @param handle 用户句柄
     * @return 接口返回结构
     */
    public FoloRestResult<UserInfoRo> getUserInfo(String userId, String handle) {
        TypeReference<FoloRestResult<UserInfoRo>> typeRef = new TypeReference<>() {};
        Map<String, String> header = new HashMap<>();
        setBasicHttpContext(header);
        header.put(CONTENT_TYPE, APPLICATION_JSON);
        String url = FoloConst.FOLO_WEBSITE_PREFIX + "profiles?handle=" + userId + "&id=" + userId;
        HRequest request = HRequest.builder().url(url).build();
        HResponse response = BaseHTTP.getHttpResponse(request);
        FoloRestResult<UserInfoRo> resp = ExtJSONUtil.parseObject(response.getBody(), typeRef.getType());
        logger.info(printErrorOrUnExpectRequestRecordInfo(GET, response.getStatusCode(), url, resp));
        return resp;
    }

    /**
     *   获取用户订阅信息
     *
     * <p>语义与 {@link #getFoloSubscription(String)} 完全一致，保留该方法仅为兼容既有调用。
     * 新代码请使用 {@link #getFoloSubscription(String)}，待下游迁移完成后本方法将被移除。</p>
     *
     * @param userId 用户 ID，为空时查询全部
     * @return 接口返回结构
     */
    public FoloRestResult<List<SubscriptionRo>> getFollowSubscription(String userId) {
        TypeReference<FoloRestResult<List<SubscriptionRo>>> typeRef = new TypeReference<>() {};
        Map<String, String> header = new HashMap<>();
        setBasicHttpContext(header);
        header.put(CONTENT_TYPE, APPLICATION_JSON);
        String url = FoloConst.URL_SUBSCRIPTION;
        if (StringUtil.isNotBlank(userId)) {
            url = FoloConst.URL_SUBSCRIPTION + "userId=" + userId;
        }
        HRequest request = HRequest.builder().url(url).build();
        HResponse response = BaseHTTP.getHttpResponse(request);
        FoloRestResult<List<SubscriptionRo>> resp = ExtJSONUtil.parseObject(response.getBody(), typeRef.getType());
        logger.info(printErrorOrUnExpectRequestRecordInfo(GET, response.getStatusCode(), url, resp));
        return resp;
    }

    /**
     *   获取用户订阅信息
     *
     * <p>本方法为 {@link #getFollowSubscription(String)} 的别名，方法名与 SDK 命名习惯保持一致，
     * 作为新旧方法过渡期的推荐入口。两者行为完全一致，下游完成迁移后可移除旧方法。</p>
     *
     * @param userId 用户 ID，为空时查询全部
     * @return 接口返回结构
     */
    public FoloRestResult<List<SubscriptionRo>> getFoloSubscription(String userId) {
        return getFollowSubscription(userId);
    }

    /**
     *   获取用户交易记录
     *
     * @param userId 用户 ID
     * @param type   交易类型
     * @return 接口返回结构
     */
    public FoloRestResult<List<TransactionRo>> getUserTransaction(String userId, String type) {
        TypeReference<FoloRestResult<List<TransactionRo>>> typeRef = new TypeReference<>() {};
        Map<String, String> header = new HashMap<>();
        setBasicHttpContext(header);
        header.put(CONTENT_TYPE, APPLICATION_JSON);
        String url = FoloConst.URL_TRANSACTION + userId + "&type=" + type;
        HRequest request = HRequest.builder().url(url).build();
        HResponse response = BaseHTTP.getHttpResponse(request);
        FoloRestResult<List<TransactionRo>> resp = ExtJSONUtil.parseObject(response.getBody(), typeRef.getType());
        logger.info(printErrorOrUnExpectRequestRecordInfo(GET, response.getStatusCode(), url, resp));
        return resp;
    }

    /**
     *   获取 Feed 详情
     *
     * @param feedId Feed ID
     * @return 接口返回结构
     */
    public FoloRestResult<FeedInfoItemRo> getFeedInfo(String feedId) {
        TypeReference<FoloRestResult<FeedInfoItemRo>> typeRef = new TypeReference<>() {};
        Map<String, String> header = new HashMap<>();
        setBasicHttpContext(header);
        header.put(CONTENT_TYPE, APPLICATION_JSON);
        String url = FoloConst.URL_FEED_INFO + feedId;
        HRequest request = HRequest.builder().url(url).build();
        HResponse response = BaseHTTP.getHttpResponse(request);
        FoloRestResult<FeedInfoItemRo> resp = ExtJSONUtil.parseObject(response.getBody(), typeRef.getType());
        logger.info(printErrorOrUnExpectRequestRecordInfo(GET, response.getStatusCode(), url, resp));
        return resp;
    }

    /**
     *   获取列表详情
     *
     * @param listId 列表 ID
     * @return 接口返回结构
     */
    public FoloRestResult<ListInfoItemRo> getListInfo(String listId) {
        TypeReference<FoloRestResult<ListInfoItemRo>> typeRef = new TypeReference<>() {};
        Map<String, String> header = new HashMap<>();
        setBasicHttpContext(header);
        header.put(CONTENT_TYPE, APPLICATION_JSON);
        String url = FoloConst.URL_LIST_INFO + listId;
        HRequest request = HRequest.builder().url(url).build();
        HResponse response = BaseHTTP.getHttpResponse(request);
        FoloRestResult<ListInfoItemRo> resp = ExtJSONUtil.parseObject(response.getBody(), typeRef.getType());
        // boolean result = resp.getCode() <= 1;
        // logger.info("{} 请求成功 {} ", url, result);
        logger.info(printErrorOrUnExpectRequestRecordInfo(GET, response.getStatusCode(), url, resp));
        return resp;
    }


    private static String printErrorOrUnExpectRequestRecordInfo(String method, int statusCode, String url, FoloRestResult<?> resp) {
        String format = "【HTTP_%s_RequestResult】【数据获取失败】[StatusCode:%d][URL:%s][Code:%d]【ResponseBody|%s】";
        Integer code = resp == null ? null : resp.getCode();
        Object data = resp == null ? null : resp.getData();
        String body = data == null ? "NULL" : data.toString();
        if (StringUtil.isBlank(body)) {
            body = "NULL";
        }
        return String.format(format, method, statusCode, url, code == null ? -1 : code, body);
    }

}
