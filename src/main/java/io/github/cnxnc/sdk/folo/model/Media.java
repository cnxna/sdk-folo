package io.github.cnxnc.sdk.folo.model;

import lombok.Getter;
import lombok.Setter;

/**
 * Folo 媒体资源
 *
 * <p>对应 Folo API 条目中的 {@code media} 元素结构。</p>
 *
 * <p>{@code preview_image_url} 与 {@code blurhash} 保持 Folo 接口返回的原始字段名，
 * 避免改变 JSON 反序列化行为。</p>
 *
 * @author CNXNC
 * @since 20261128
 */
@Getter
@Setter
public class Media {

    /**
     * 资源链接
     */
    private String url;

    /**
     * 资源类型
     */
    private String type;

    /**
     * 宽度
     */
    private Integer width;

    /**
     * 高度
     */
    private Integer height;

    /**
     * 预览图链接（字段名与接口返回保持一致）
     */
    private String preview_image_url;

    /**
     * 模糊占位图哈希
     */
    private String blurhash;
}
