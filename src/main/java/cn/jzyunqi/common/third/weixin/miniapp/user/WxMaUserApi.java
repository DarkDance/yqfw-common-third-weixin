package cn.jzyunqi.common.third.weixin.miniapp.user;

import cn.jzyunqi.common.exception.BusinessException;
import cn.jzyunqi.common.third.weixin.miniapp.WxMaAuth;
import cn.jzyunqi.common.third.weixin.miniapp.WxMaAuthHelper;
import cn.jzyunqi.common.third.weixin.open.user.model.UserTokenData;
import jakarta.annotation.Resource;

/**
 * @author wiiyaya
 * @since 2026/12/22
 */
public class WxMaUserApi {

    @Resource
    private WxMaUserApiProxy wxMaUserApiProxy;

    @Resource
    private WxMaAuthHelper wxMaAuthHelper;

    //小程序登录 - 获取会话（jscode2session）
    public UserTokenData jscode2Session(String wxMaAppId, String jsCode) throws BusinessException {
        WxMaAuth wxMaAuth = wxMaAuthHelper.chooseWxMaAuth(wxMaAppId);
        return wxMaUserApiProxy.jscode2Session(wxMaAuth.getAppId(), wxMaAuth.getAppSecret(), jsCode);
    }
}