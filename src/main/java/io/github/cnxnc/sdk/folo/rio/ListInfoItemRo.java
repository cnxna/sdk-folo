package io.github.cnxnc.sdk.folo.rio;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.cnxnc.sdk.folo.model.FeedEntry;
import io.github.cnxnc.sdk.folo.model.FeedList;
import lombok.Data;

import java.util.List;

/**
 * 列表详情（Follow 接口返回结构）
 *
 * @author CNXNC
 * @since 20261128
 */
@Data
public class ListInfoItemRo {

    /**
     * 条目列表
     */
    @JsonProperty("entries")
    private List<FeedEntry> entries;

    /**
     * Feed 数量
     */
    @JsonProperty("feedCount")
    private Integer feedCount;

    /**
     * 阅读数
     */
    @JsonProperty("readCount")
    private Integer readCount;

    /**
     * 列表信息
     */
    @JsonProperty("list")
    private FeedList list;

    /**
     * 订阅数
     */
    @JsonProperty("subscriptionCount")
    private Integer subscriptionCount;
}