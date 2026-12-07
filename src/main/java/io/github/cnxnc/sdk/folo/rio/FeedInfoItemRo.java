package io.github.cnxnc.sdk.folo.rio;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.cnxnc.sdk.folo.model.Analytics;
import io.github.cnxnc.sdk.folo.model.Feed;
import io.github.cnxnc.sdk.folo.model.FeedEntry;
import lombok.Data;

import java.util.List;

/**
 * Feed 详情（Follow 接口返回结构）
 *
 * @author CNXNC
 * @since 20261128
 */
@Data
public class FeedInfoItemRo {

    /**
     * 统计数据
     */
    @JsonProperty("analytics")
    private Analytics analytics;

    /**
     * 条目列表
     */
    @JsonProperty("entries")
    private List<FeedEntry> entries;

    /**
     * Feed 信息
     */
    @JsonProperty("feed")
    private Feed feed;

    /**
     * 阅读数
     */
    @JsonProperty("readCount")
    private Integer readCount;

    /**
     * 订阅数
     */
    @JsonProperty("subscriptionCount")
    private Integer subscriptionCount;
}