package io.github.cnxnc.sdk.folo.rio;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * 排名条目中的用户信息
 *
 * @author CNXNC
 * @since 20261128
 */
@Data
public class UserRo {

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
     * 头像地址
     */
    @JsonProperty("image")
    private String image;
}