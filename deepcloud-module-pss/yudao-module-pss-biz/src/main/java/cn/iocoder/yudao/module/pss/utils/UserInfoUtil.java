package cn.iocoder.yudao.module.pss.utils;

import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import cn.iocoder.yudao.module.system.api.user.dto.AdminUserRespDTO;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * @author Administrator
 */
public class UserInfoUtil {

    public static <T> Map<Long, String> fetchUserInfoMap(Collection<T> records, 
                                                       Function<T, String> creatorExtractor,
                                                       Function<T, String> updaterExtractor,
                                                       AdminUserApi adminUserApi) {
        Set<Long> userIdSet = records.stream()
                .flatMap(item -> Stream.of(creatorExtractor.apply(item), updaterExtractor.apply(item)))
                .filter(Objects::nonNull)
                .map(Long::valueOf)
                .collect(Collectors.toSet());

        return adminUserApi.getUserList(new ArrayList<>(userIdSet)).getCheckedData().stream()
                .collect(Collectors.toMap(AdminUserRespDTO::getId, AdminUserRespDTO::getNickname));
    }
}
