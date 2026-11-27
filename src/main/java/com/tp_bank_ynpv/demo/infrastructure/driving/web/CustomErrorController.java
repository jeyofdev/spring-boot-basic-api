package com.tp_bank_ynpv.demo.infrastructure.driving.web;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.boot.webmvc.error.ErrorController;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class CustomErrorController implements ErrorController {

    @RequestMapping("/error")
    public String handleError(HttpServletRequest request, HttpServletResponse response) {

        Object status = request.getAttribute(
                RequestDispatcher.ERROR_STATUS_CODE
        );

        int statusCode = status instanceof Integer
                ? (Integer) status
                : 500;

        response.setStatus(statusCode);

        return switch (statusCode) {
            case 400 -> "error/400";
            case 401 -> "error/401";
            case 403 -> "error/403";
            case 404 -> "error/404";
            default -> "error/500";
        };
    }
}
