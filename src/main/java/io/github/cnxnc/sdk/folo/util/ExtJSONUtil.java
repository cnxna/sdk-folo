package io.github.cnxnc.sdk.folo.util;

import com.acanx.util.json.JSONUtil;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;

/**
 * ExtJSONUtil
 *
 * @author CNXNC
 * @since 20261128
 */
public class ExtJSONUtil {

    public static <T> T parseObject(String newJsonStr, Class<T> clazz) {
        T obj = null;
        try {
            obj = JSONUtil.parseObject(newJsonStr, clazz);
        } catch (InvocationTargetException | NoSuchMethodException | InstantiationException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
        return obj;
    }

    /**
     * 解析 JSON 字符串为泛型对象
     *
     * @param newJsonStr JSON 字符串
     * @param typeReference 泛型类型引用
     * @return 泛型对象
     */
    public static <T> T parseObject(String newJsonStr, Type typeReference) {
        return JSONUtil.parseObject(newJsonStr, typeReference);
    }



}
