package io.github.cnxnc.sdk.folo.rio;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * 排名条目（Follow 接口返回结构）
 *
 * @author CNXNC
 * @since 20261128
 */
@Data
public class RankingItemRo {

    /**
     * 用户 ID
     */
    @JsonProperty("userId")
    private String userId;

    /**
     * 地址
     */
    @JsonProperty("address")
    private String address;

    /**
     * 排名
     */
    @JsonProperty("rank")
    private Integer rank;

    /**
     * 活跃度
     */
    @JsonProperty("activityPoints")
    private Integer activityPoints;

    /**
     * 上一周期活跃度
     */
    @JsonProperty("prevActivityPoints")
    private Integer prevActivityPoints;

    /**
     * 积分
     */
    @JsonProperty("score")
    private Integer score;

    /**
     * 电力值
     */
    @JsonProperty("powerToken")
    private String powerToken;

    /**
     * 等级
     */
    @JsonProperty("level")
    private Integer level;

    /**
     * 用户信息
     */
    @JsonProperty("user")
    private UserRo user;
}