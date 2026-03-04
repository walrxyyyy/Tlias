package com.itheima.pojo;


import lombok.Data;

@Data
public class Result {
    private Integer code;// 响应码 1为成功，0为失败
    private String msg;// 响应信息
    private Object data;// 数据

    private Result() {
    }

    public static Result success() {
        Result result = new Result();
        result.setCode(1);
        result.setMsg("success");
        return result;
    }
    public static Result success(Object data) {
        Result result = new Result();
        result.setCode(1);
        result.setMsg("success");
        result.setData(data);
        return result;
    }
    public static Result error(String msg) {
        Result result = new Result();
        result.setCode(0);
        result.setMsg(msg);
        return result;
    }
}
