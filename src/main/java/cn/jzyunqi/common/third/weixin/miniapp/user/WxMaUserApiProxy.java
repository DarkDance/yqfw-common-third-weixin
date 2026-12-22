package cn.jzyunqi.common.third.weixin.miniapp.user;

import cn.jzyunqi.common.exception.BusinessException;
import cn.jzyunqi.common.third.weixin.common.WxHttpExchange;
import cn.jzyunqi.common.third.weixin.open.user.model.UserTokenData;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

/**
 * @author wiiyaya
 * @since 2026/12/22
 */
@WxHttpExchange
@HttpExchange(url = "https://api.weixin.qq.com", accept = {"application/json"})
public interface WxMaUserApiProxy {

    //小程序登录 - 获取会话（jscode2session）
    @GetExchange(url = "/sns/jscode2session?grant_type=authorization_code")
    UserTokenData jscode2Session(@RequestParam String appid, @RequestParam String secret, @RequestParam("js_code") String jsCode) throws BusinessException;

}