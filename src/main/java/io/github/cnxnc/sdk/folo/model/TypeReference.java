package io.github.cnxnc.sdk.folo.model;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/**
 * 通用类型引用
 *
 * <p>用于在运行时保留泛型信息，例如
 * {@code TypeReference<FoloRestResult<List<MdbFoloRanking>>>}，
 * 从而把 {@link Type} 传给任意 JSON 解析实现，不绑定具体 JSON 库。</p>
 *
 * <p>使用限制：必须创建匿名子类，例如 {@code new TypeReference<>() {}}。</p>
 *
 * @param <T> 目标类型
 * @author CNXNC
 * @since 20261128
 */
public abstract class TypeReference<T> {

    /**
     * 捕获到的泛型类型
     */
    private final Type type;

    /**
     * 构造类型引用
     *
     * <p>由匿名子类触发，通过反射读取泛型父类中的实际类型参数。</p>
     */
    protected TypeReference() {
        Type superClass = getClass().getGenericSuperclass();
        if (superClass instanceof ParameterizedType parameterizedType) {
            this.type = parameterizedType.getActualTypeArguments()[0];
        } else {
            throw new IllegalArgumentException("TypeReference 必须由匿名子类创建");
        }
    }

    /**
     * 获取捕获到的泛型类型
     *
     * @return 泛型类型
     */
    public Type getType() {
        return type;
    }
}