package cn.jzyunqi.common.third.weixin.miniapp;

import cn.jzyunqi.common.third.weixin.miniapp.qrcode.WxMaQrcodeApi;
import cn.jzyunqi.common.third.weixin.miniapp.user.WxMaUserApi;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;

/**
 * @author wiiyaya
 * @since 2024/9/25
 */
@Slf4j
public class WxMaClient {

    @Resource
    public WxMaUserApi user;

    @Resource
    public WxMaQrcodeApi qrcode;
}