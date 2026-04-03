package javaWeb.ss15.controller;

import javaWeb.ss15.dto.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/")
@RequiredArgsConstructor
public class TestController {
    @GetMapping("/admin/test")
    public ResponseEntity<ApiResponse<String>> testAdminOnly() {
        return ResponseEntity.ok(ApiResponse.success(200,
                "Admin truy cập thành công"
        ));
    }

    @GetMapping("/user/test")
    public ResponseEntity<ApiResponse<String>> testUserOnly() {
        return ResponseEntity.ok(ApiResponse.success(200,
                "User truy cập thành công"
        ));
    }

    @GetMapping("/test")
    public ResponseEntity<ApiResponse<String>> testLoginOnly() {
        return ResponseEntity.ok(ApiResponse.success(200,
                "Ồ, bạn đã đăng nhập"
        ));
    }
}
