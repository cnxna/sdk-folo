package io.github.cnxnc.sdk.folo.model;

import java.util.Objects;

/**
 * FoloRestResult
 *
 * @author CNXNC
 * @since 20261128
 */
public class FoloRestResult<T> {


    private Integer code;


    private T data;

    public FoloRestResult(Integer code, T data) {
        this.code = code;
        this.data = data;
    }

    public FoloRestResult(T data) {
        this.code = 0;
        this.data = data;
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }


    @Override
    public boolean equals(Object object) {
        if (!(object instanceof FoloRestResult<?> that)) return false;
        return Objects.equals(getCode(), that.getCode()) && Objects.equals(getData(), that.getData());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getCode(), getData());
    }


    @Override
    public String toString() {
        return "FoloRestResult{" +
                "code=" + code +
                ", data=" + data +
                '}';
    }
}
