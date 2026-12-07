package io.github.cnxnc.sdk.folo.rio;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * 交易记录（Follow 接口返回结构）
 *
 * @author CNXNC
 * @since 20261128
 */
@Data
public class TransactionRo {

    /**
     * 交易哈希
     */
    @JsonProperty("hash")
    private String hash;

    /**
     * 交易类型
     */
    @JsonProperty("type")
    private String type;

    /**
     * 来源用户 ID
     */
    @JsonProperty("fromUserId")
    private String fromUserId;

    /**
     * 目标用户 ID
     */
    @JsonProperty("toUserId")
    private String toUserId;

    /**
     * 目标 Feed ID
     */
    @JsonProperty("toFeedId")
    private String toFeedId;

    /**
     * 目标条目 ID
     */
    @JsonProperty("toEntryId")
    private String toEntryId;

    /**
     * 目标 RSSHub ID
     */
    @JsonProperty("toRSSHubId")
    private String toRSSHubId;

    /**
     * 电力值
     */
    @JsonProperty("powerToken")
    private String powerToken;

    /**
     * 税费
     */
    @JsonProperty("tax")
    private String tax;

    /**
     * 备注
     */
    @JsonProperty("comment")
    private String comment;

    /**
     * 创建时间（接口原始字符串）
     */
    @JsonProperty("createdAt")
    private String createdAt;
}