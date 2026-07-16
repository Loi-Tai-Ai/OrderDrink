# Order Nước 🧋

App demo đặt nước viết bằng Kotlin + Jetpack Compose, giao diện tối giản.

## Tính năng
- Xem menu 8 loại nước với giá (dữ liệu mẫu cứng, không cần server/database)
- Thêm/bớt số lượng từng món
- Xem giỏ hàng, chỉnh số lượng hoặc xóa món
- Đặt hàng → hiện thông báo thành công và làm trống giỏ hàng

## Cách mở trong Android Studio
1. Mở Android Studio → **File > Open** → chọn thư mục `OrderDrink` (thư mục gốc chứa file `settings.gradle.kts`).
2. Đợi Gradle sync xong (lần đầu có thể mất vài phút để tải dependencies).
3. Nhấn nút **Run ▶** để chạy trên máy ảo (emulator) hoặc điện thoại thật.

## Cấu trúc project
```
OrderDrink/
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/example/orderdrink/
│       │   ├── MainActivity.kt   (toàn bộ UI: menu, giỏ hàng)
│       │   ├── Drink.kt          (data model + danh sách nước mẫu)
│       │   └── Theme.kt          (theme màu tối giản)
│       └── res/values/           (strings, colors, themes)
├── build.gradle.kts
└── settings.gradle.kts
```

## Tùy chỉnh thêm
- Sửa danh sách nước: mở `Drink.kt`, chỉnh `sampleDrinks`.
- Đổi màu chủ đạo: sửa `Theme.kt` (đang dùng tông xanh ngọc `#2E7D6B`).
- Muốn lưu dữ liệu thật (Room DB hoặc Firebase) thay vì dữ liệu mẫu: nói mình biết, mình sẽ nâng cấp thêm.
