package io.github.cnxnc.sdk.folo.model;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Folo 条目（Feed Entry）
 *
 * <p>对应 Folo API 返回的 {@code entries} 元素结构。</p>
 *
 * @author CNXNC
 * @since 20261128
 */
@Data
public class FeedEntry {

    /**
     * 附件（JSON 字符串）
     */
    private String attachments;

    /**
     * 作者
     */
    private String author;

    /**
     * 作者头像
     */
    private String authorAvatar;

    /**
     * 作者主页
     */
    private String authorUrl;

    /**
     * 分类
     */
    private List<String> categories;

    /**
     * 正文
     */
    private String content;

    /**
     * 描述
     */
    private String description;

    /**
     * 所属 Feed 标识
     */
    private String feedId;

    /**
     * 全局唯一标识
     */
    private String guid;

    /**
     * 条目标识
     */
    private String id;

    /**
     * 语言
     */
    private String language;

    /**
     * 媒体列表
     */
    private List<Media> media;

    /**
     * 入库时间
     */
    private LocalDateTime insertedAt;

    /**
     * 发布时间
     */
    private LocalDateTime publishedAt;

    /**
     * 标题
     */
    private String title;

    /**
     * 链接
     */
    private String url;

    /**
     * 阅读数
     */
    private Integer readCount;
}
