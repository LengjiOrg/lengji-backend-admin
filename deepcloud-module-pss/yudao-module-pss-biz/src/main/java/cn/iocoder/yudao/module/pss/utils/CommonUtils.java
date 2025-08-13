package cn.iocoder.yudao.module.pss.utils;

import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import io.swagger.v3.oas.annotations.media.Schema;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author Administrator
 */
public class CommonUtils {

    public static final String YES = "是";
    public static final String NO = "否";

    /**
     * 想boolean 转化成是or否
     *
     * @param type
     * @return
     */
    public static String convertBooleanToString(boolean type) {
        return type ? YES : NO;
    }

    /**
     * 将 List<T> 转换为 List<Map<String, Object>>
     *
     * @param list 原始对象列表
     * @return 转换后的 Map 列表
     */
    public static <T> List<Map<String, Object>> convertToMapList(List<T> list) {
        List<Map<String, Object>> mapList = new ArrayList<>();
        if (list == null || list.isEmpty()) {
            return mapList;
        }

        for (T bean : list) {
            Map<String, Object> map = new HashMap<>();
            BeanUtils.copyProperties(bean, map);
            mapList.add(map);
        }

        return mapList;
    }

    /**
     * 将 List<T> 转换为 List<Map<String, Object>>，key 为字段上的 @Schema 注解的 description 值
     *
     * @param list 原始对象列表
     * @return 转换后的 Map 列表
     */
    public static <T> List<Map<String, Object>> convertToMapListWithSchemaDescription(List<T> list) {
        List<Map<String, Object>> mapList = new ArrayList<>();
        if (list == null || list.isEmpty()) {
            return mapList;
        }

        for (T bean : list) {
            Map<String, Object> map = new HashMap<>();

            Field[] fields = bean.getClass().getDeclaredFields();
            for (Field field : fields) {
                // 检查是否有 @Schema 注解
                if (field.isAnnotationPresent(Schema.class)) {
                    Schema schema = field.getAnnotation(Schema.class);
                    String key = schema.description();

                    try {
                        field.setAccessible(true);
                        Object value = field.get(bean);
                        map.put(key, value);
                    } catch (IllegalAccessException e) {
                        throw new RuntimeException("无法访问字段：" + field.getName(), e);
                    }
                }
            }

            mapList.add(map);
        }

        return mapList;
    }
}

