package io.github.cnxnc.sdk.folo.model;

import lombok.AccessLevel;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * Folo 用户
 *
 * <p>对应 Folo API 返回的 {@code owner} 等用户结构。</p>
 *
 * <p>{@code isAnonymous} 的读写方法固定为 {@code getAnonymous / setAnonymous}
 * （与原始模型一致），因此该字段关闭 lombok 自动生成，手工声明。</p>
 *
 * @author CNXNC
 * @since 20261128
 */
@Data
public class User {

    /**
     * 用户标识
     */
    private String id;

    /**
     * 用户名称
     */
    private String name;

    /**
     * 邮箱是否已验证
     */
    private Boolean emailVerified;

    /**
     * 头像
     */
    private String image;

    /**
     * 用户句柄
     */
    private String handle;

    /**
     * 创建时间
     */
    private LocalDateTime createdAt;

    /**
     * 更新时间
     */
    private LocalDateTime updatedAt;

    /**
     * 是否开启两步验证
     */
    private Boolean twoFactorEnabled;

    /**
     * 是否被封禁
     */
    private Boolean suspended;

    /**
     * 是否匿名
     */
    @Getter(AccessLevel.NONE)
    @Setter(AccessLevel.NONE)
    private Boolean isAnonymous;

    public Boolean getAnonymous() {
        return isAnonymous;
    }

    public void setAnonymous(Boolean anonymous) {
        this.isAnonymous = anonymous;
    }
}
