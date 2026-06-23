package com.game.common.result;

import lombok.Getter;

@Getter
public enum ResultCode {

    SUCCESS(200, "success"),
    FAIL(400, "fail"),
    UNAUTHORIZED(401, "unauthorized"),
    FORBIDDEN(403, "forbidden"),
    NOT_FOUND(404, "not found"),
    SERVER_ERROR(500, "server error"),

    // 业务码 1xxx
    USER_NOT_FOUND(1001, "user not found"),
    USER_DISABLED(1002, "user disabled"),
    PASSWORD_ERROR(1003, "wrong password"),
    TOKEN_EXPIRED(1004, "token expired"),

    // 支付 2xxx
    PAY_ORDER_NOT_FOUND(2001, "pay order not found"),
    PAY_ORDER_EXPIRED(2002, "pay order expired"),
    BALANCE_NOT_ENOUGH(2003, "balance not enough"),

    // 游戏 3xxx
    GAME_NOT_FOUND(3001, "game not found"),
    GAME_ROUND_CLOSED(3002, "game round closed");

    private final int code;
    private final String msg;

    ResultCode(int code, String msg) {
        this.code = code;
        this.msg = msg;
    }
}
