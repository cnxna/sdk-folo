package io.github.cnxnc.sdk.folo.model;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * Folo 订阅源（Feed）
 *
 * <p>对应 Folo API 返回的 {@code feeds} 元素结构。</p>
 *
 * @author CNXNC
 * @since 20261128
 */
@Data
public class Feed {

    /**
     * 描述
     */
    private String description;

    /**
     * 出错时间
     */
    private LocalDateTime errorAt;

    /**
     * 错误信息
     */
    private String errorMessage;

    /**
     * Feed 标识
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
     * 站点链接
     */
    private String siteUrl;

    /**
     * 标题
     */
    private String title;

    /**
     * Feed 类型
     */
    private String type;

    /**
     * 订阅链接
     */
    private String url;

    /**
     * 订阅数
     */
    private Integer subscriberCount;
}
