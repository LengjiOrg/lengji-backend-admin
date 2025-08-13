package cn.iocoder.yudao.module.erp.framework.rpc.config;

import cn.iocoder.yudao.module.pss.api.productinfo.ProductInfoApi;
import cn.iocoder.yudao.module.pss.api.storeinfo.StoreInfoApi;
import cn.iocoder.yudao.module.system.api.dept.DeptApi;
import cn.iocoder.yudao.module.system.api.dept.PostApi;
import cn.iocoder.yudao.module.system.api.dict.DictDataApi;
import cn.iocoder.yudao.module.system.api.logger.OperateLogApi;
import cn.iocoder.yudao.module.system.api.permission.RoleApi;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration(value = "erpRpcConfiguration", proxyBeanMethods = false)
@EnableFeignClients(clients = {AdminUserApi.class, DeptApi.class, PostApi.class,
    OperateLogApi.class, DictDataApi.class, RoleApi.class, ProductInfoApi.class, StoreInfoApi.class})
public class RpcConfiguration {

}
