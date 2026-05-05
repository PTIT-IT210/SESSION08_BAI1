package com.ecommercesystem.re.controller;
import com.ecommercesystem.re.model.AddressDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/address")
public class UserController {

    @PostMapping("/update")
    public ResponseEntity<String> updateAddress(
            @Valid @RequestBody AddressDto addressDto) {

        System.out.println("Receiver: " + addressDto.getReceiverName());
        System.out.println("Address: " + addressDto.getDetailedAddress());

        return ResponseEntity.ok("Cập nhật địa chỉ thành công!");
    }
//    (1) Lọt khoảng trắng vào Database
//    đang dùng @NotNull, nhưng annotation này chỉ kiểm tra null, không kiểm tra:
//    Chuỗi rỗng ""
//    Chuỗi toàn khoảng trắng " "
//
//      Vì vậy khi user nhập " " thì:
//
//    Không phải null → validate pass
//    DB vẫn lưu → sinh ra địa chỉ trắng
//
//    (2) Không chặn được request từ Postman → lỗi 500
//
//    Trong Controller:
//
//    public ResponseEntity<String> updateAddress(@RequestBody AddressDto addressDto)
//
//    Bạn chưa dùng @Valid, nên:
//
//    Bean Validation không hề được kích hoạt
//    Dữ liệu bẩn (null, rỗng, sai format…) đi thẳng vào business logic
//    Khi xử lý DB hoặc logic → có thể phát sinh Exception
}