package com.desafio.matheuslf.demo.exception;

import java.time.LocalDateTime;

public record ErrorMessage(LocalDateTime date, int code, String name, String message) {

}
