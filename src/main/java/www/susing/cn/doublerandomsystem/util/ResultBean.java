package www.susing.cn.doublerandomsystem.util;

import com.alibaba.excel.util.StringUtils;
import lombok.Data;

/**
 * 输出结果
 *
 * @author czq
 */
@Data
public class ResultBean<T> {
    /**
     * 请求结果代码，200代表成功
     */
    private int code;
    /**
     * 请求结果说明信息
     */
    private String message;
    /**
     * 请求结果信息
     */
    private T data;

    /**
     * 请求成功
     *
     * @param data    数据源
     * @param message 提示信息，可以为空
     */
    public ResultBean success(T data, String message) {
        this.code = 200;
        this.message = StringUtils.isEmpty(message) ? "操作成功" : message;
        this.data = data;
        return this;
    }

    /**
     * 请求失败
     *
     * @param code    错误码
     * @param message 提示信息，可以为空
     */
    public ResultBean error(int code, String message) {
        this.code = code;
        this.message = StringUtils.isEmpty(message) ? "操作失败" : message;
        return this;
    }

    /**
     * 请求失败
     *
     * @param message 提示信息，可以为空
     */
    public ResultBean error(String message) {
        return error(201, message);
    }

}
