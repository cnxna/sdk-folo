package io.github.cnxnc.sdk.folo.model;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * Folo 统计数据
 *
 * <p>对应 Folo API 返回的 {@code analytics} 结构。</p>
 *
 * @author CNXNC
 * @since 20261128
 */
@Data
public class Analytics {

    /**
     * Feed 标识
     */
    private String feedId;

    /**
     * 最新条目发布时间
     */
    private LocalDateTime latestEntryPublishedAt;

    /**
     * 订阅数
     */
    private Integer subscriptionCount;

    /**
     * 每周更新次数
     */
    private Integer updatesPerWeek;

    /**
     * 浏览量
     */
    private Integer view;
}
