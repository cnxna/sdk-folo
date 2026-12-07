package io.github.cnxnc.sdk.folo.model;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Folo 列表（Feed List）
 *
 * <p>对应 Folo API 返回的 {@code lists} 元素结构。</p>
 *
 * @author CNXNC
 * @since 20261128
 */
@Data
public class FeedList {

    /**
     * 描述
     */
    private String description;

    /**
     * 订阅费用
     */
    private Integer fee;

    /**
     * 包含的 Feed 标识列表
     */
    private List<String> feedIds;

    /**
     * 包含的 Feed 列表
     */
    private List<Feed> feeds;

    /**
     * 列表标识
     */
    private String id;

    /**
     * 封面图
     */
    private String image;

    /**
     * 创建者
     */
    private User owner;

    /**
     * 创建者用户标识
     */
    private String ownerUserId;

    /**
     * 时间线更新时间
     */
    private LocalDateTime timelineUpdatedAt;

    /**
     * 标题
     */
    private String title;

    /**
     * 列表类型
     */
    private String type;

    /**
     * 浏览量
     */
    private int view;

    /**
     * 订阅数
     */
    private Integer subscriberCount;
}
