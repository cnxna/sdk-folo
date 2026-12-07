package io.github.cnxnc.sdk.folo.rio;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 订阅信息（Follow 接口返回结构）
 *
 * @author CNXNC
 * @since 20261128
 */
@Data
public class SubscriptionRo {

    /**
     * 用户 ID
     */
    @JsonProperty("userId")
    private String userId;

    /**
     * Feed ID
     */
    @JsonProperty("feedId")
    private String feedId;

    /**
     * 标题
     */
    @JsonProperty("title")
    private String title;

    /**
     * 创建时间
     */
    @JsonProperty("createdAt")
    private LocalDateTime createdAt;

    /**
     * 最后查看时间
     */
    @JsonProperty("lastViewedAt")
    private LocalDateTime lastViewedAt;

    /**
     * 列表 ID
     */
    @JsonProperty("listId")
    private String listId;

    /**
     * 分类名称
     */
    @JsonProperty("category")
    private String category;

    /**
     * 是否私密
     */
    @JsonProperty("private")
    private Boolean privateValue;

    /**
     * 视图类型
     */
    @JsonProperty("view")
    private Integer view;
}