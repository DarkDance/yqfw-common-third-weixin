package cn.jzyunqi.common.third.weixin.miniapp;

import lombok.Getter;
import lombok.Setter;

/**
 * @author wiiyaya
 * @since 2024/9/25
 */
@Getter
@Setter
public class WxMaAuth {

    /**
     * 应用唯一标识
     */
    private String appId;

    /**
     * 应用密钥
     */
    private String appSecret;
}