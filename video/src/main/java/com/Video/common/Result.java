package com.Video.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class Result {
    private int code;
    private String msg;
    private Object data;
    private String requestId;


    public static Result error(String msg) {

    	return new Result(500, msg, null, null);
    }

    public static Result success() {

    	return new Result(200,null,null,null);
    }

    public static Result success(Object data) {

    	return new Result(200, "success", data, null);
    }

}
