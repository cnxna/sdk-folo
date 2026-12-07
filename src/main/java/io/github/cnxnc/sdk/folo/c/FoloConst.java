package io.github.cnxnc.sdk.folo.c;

import java.util.Arrays;
import java.util.List;

/**
 * FoloConst
 *
 * @author CNXNC
 * @since 20261128
 */
public class FoloConst {
    public static final  String FOLO_WEBSITE_PREFIX = "https://app.folo.is/";

    public static final  String FOLO_API_DOMAIN = "https://api.folo.is/";
    public static final  String URL_RANKING = FOLO_API_DOMAIN + "wallets/ranking";
    public static final  String URL_SUBSCRIPTION = FOLO_API_DOMAIN + "subscriptions?";
    public static final  String URL_USER_INFO = FOLO_API_DOMAIN + "profiles?handle=";
    public static final  String URL_USER_PROFILE_BATCH = FOLO_API_DOMAIN + "profiles/batch";
    public static final  String URL_TRANSACTION_BASE = FOLO_API_DOMAIN + "wallets/transactions?";
    public static final  String URL_TRANSACTION = FOLO_API_DOMAIN + "wallets/transactions?fromOrToUserId=";
    public static final  String URL_FEED_INFO = FOLO_API_DOMAIN + "feeds?id=";
    public static final  String URL_LIST_INFO = FOLO_API_DOMAIN + "lists?listId=";
    public static final  String URL_FEED_ENTRY_INFO = FOLO_API_DOMAIN + "entries";
    public static final  String URL_FEED_ENTRY_READ_HISTORY = FOLO_API_DOMAIN + "entries/read-histories/";
    public static final  String URL_READ_ENTRY = FOLO_API_DOMAIN + "reads";
    public static final  String URL_GET_STATUS_CONFIGS = FOLO_API_DOMAIN + "status/configs";
    public static final  String URL_GET_SETTINGS = FOLO_API_DOMAIN + "settings?";
    public static final  String URL_GET_SESSION = FOLO_API_DOMAIN + "better-auth/get-session";
    public static final  String URL_GET_WALLET = FOLO_API_DOMAIN + "wallets?";
    public static final  String URL_CLAIM_CHECK = FOLO_API_DOMAIN + "wallets/transactions/claim-check";
    public static final  String URL_CLAIM_DAILY = FOLO_API_DOMAIN + "wallets/transactions/claim_daily";
    public static final  String URL_TRENDING = FOLO_API_DOMAIN + "v1/trendings";
    public static final  String URL_TRENDING_FEEDS = FOLO_API_DOMAIN + "trending/feeds";

    public static final String FOLLOW = "FOLLOW";
    public static final String USER = "User";
    public static final String TOKEN = "token";
    public static final String FEED = "Feed";
    public static final String LIST = "List";
    public static final String UNKNOWN = "UNKNOWN";
    public static final String POWER_TOKEN = "PowerToken";
    public static final String PHOTO = "photo";

    public static final String  KEY_SUBSCRIPTION = "Subscription";
    public static final String  KEY_USER = "User";
    public static final String  KEY_TRANSACTION = "Transaction";
    public static final String  KEY_FEED = "Feed";
    public static final String  KEY_LIST = "List";
    public static final String  KEY_FEED_ENTRY = "FeedEntry";
    public static final String  KEY_DONE = "Done";


    /**
     *   mint     铸造  0
     *   purchase 购买  1
     *   tip      打赏  2
     *   airdrop  空投  3
     *   withdraw 提现  4
     */
    public static final List<String> TRANSACTION_TYPE = Arrays.asList("mint", "purchase", "tip", "airdrop", "withdraw");


    public static final String USER_AGENT_VAL = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/156.0.0.0 Safari/537.36";
    public static final String COOKIE = "Cookie";
    public static final String USER_AGENT = "User-Agent";





    public static final String KEY_UID = "uid";
    public static final String KEY_FEED_ID = "feed_id";
    public static final String KEY_LIST_ID = "list_id";



}
