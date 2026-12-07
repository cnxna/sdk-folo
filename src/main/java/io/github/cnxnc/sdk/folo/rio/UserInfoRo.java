package io.github.cnxnc.sdk.folo.rio;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * 用户基本信息（Follow 接口返回结构）
 *
 * <p>字段名通过 {@link JsonProperty} 固定，避免全局 SNAKE_CASE 策略把
 * {@code createdAt} 之类字段改写成 {@code created_at} 导致解析失败。</p>
 *
 * @author CNXNC
 * @since 20261128
 */
@Data
public class UserInfoRo {

    /**
     * 用户 ID
     */
    @JsonProperty("id")
    private String id;

    /**
     * 用户名称
     */
    @JsonProperty("name")
    private String name;

    /**
     * 用户句柄
     */
    @JsonProperty("handle")
    private String handle;

    /**
     * 创建时间（接口原始字符串）
     */
    @JsonProperty("createdAt")
    private String createdAt;

    /**
     * 更新时间（接口原始字符串）
     */
    @JsonProperty("updatedAt")
    private String updatedAt;

    /**
     * 头像地址
     */
    @JsonProperty("image")
    private String image;

    /**
     * 邮箱是否已验证
     */
    @JsonProperty("emailVerified")
    private Boolean emailVerified;
}