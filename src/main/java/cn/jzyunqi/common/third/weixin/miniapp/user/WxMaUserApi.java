package cn.jzyunqi.common.third.weixin.miniapp.user;

import cn.jzyunqi.common.exception.BusinessException;
import cn.jzyunqi.common.third.weixin.miniapp.WxMaAuth;
import cn.jzyunqi.common.third.weixin.miniapp.WxMaAuthHelper;
import cn.jzyunqi.common.third.weixin.open.user.model.UserTokenData;
import cn.jzyunqi.common.utils.DigestUtilPlus;
import cn.jzyunqi.common.utils.StringUtilPlus;
import jakarta.annotation.Resource;

/**
 * @author wiiyaya
 * @since 2026/12/22
 */
public class WxMaUserApi {

    private static final String SIG_METHOD = "hmac_sha256";

    @Resource
    private WxMaUserApiProxy wxMaUserApiProxy;

    @Resource
    private WxMaAuthHelper wxMaAuthHelper;

    //小程序登录 - 获取会话（jscode2session）
    public UserTokenData jscode2Session(String wxMaAppId, String jsCode) throws BusinessException {
        WxMaAuth wxMaAuth = wxMaAuthHelper.chooseWxMaAuth(wxMaAppId);
        return wxMaUserApiProxy.jscode2Session(wxMaAuth.getAppId(), wxMaAuth.getAppSecret(), jsCode);
    }

    //小程序登录 - 检验登录态
    public void checkSessionKey(String access_token, String openId, String sessionKey) throws BusinessException {
        wxMaUserApiProxy.checkSessionKey(access_token, openId, genSessionSignature(sessionKey), SIG_METHOD);
    }

    //小程序登录 - 重置登录态
    public UserTokenData resetUserSessionKey(String access_token, String openId, String sessionKey) throws BusinessException {
        return wxMaUserApiProxy.resetUserSessionKey(access_token, openId, genSessionSignature(sessionKey), SIG_METHOD);
    }

    //登录态签名：signature = hmac_sha256(session_key, "")
    private String genSessionSignature(String sessionKey) throws BusinessException {
        try {
            return DigestUtilPlus.Mac.sign(StringUtilPlus.EMPTY, sessionKey, DigestUtilPlus.MacAlgo.H_SHA256, Boolean.FALSE);
        } catch (Exception e) {
            throw new BusinessException(e, "common_error_wx_http_exchange_error");
        }
    }
}