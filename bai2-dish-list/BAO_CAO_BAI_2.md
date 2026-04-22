# Bài 2: Thiết kế trang danh sách món ăn động

## Cấu trúc model Dish

`Dish` nằm trong package `com.restaurant.common`.

| Thuộc tính | Kiểu dữ liệu | Ý nghĩa |
| --- | --- | --- |
| `id` | `Integer` | Mã món ăn |
| `name` | `String` | Tên món ăn |
| `price` | `double` | Giá món ăn |
| `available` | `boolean` | Trạng thái còn hàng |

## Sơ đồ Input/Output

```text
GET /bai2/dishes
        |
        v
DishController
        |
        v
DishService.findAll()
        |
        v
List<Dish>
        |
        v
model.addAttribute("dishes", dishes)
        |
        v
bai2/dish-list.html
        |
        v
HTML table danh sách món ăn
```

## Thymeleaf sử dụng

| Biểu thức | Chức năng |
| --- | --- |
| `th:each` | Lặp danh sách món ăn |
| `th:text` | Hiển thị dữ liệu |
| `th:if` | Hiển thị trạng thái còn hàng |
| `th:unless` | Hiển thị trạng thái hết hàng hoặc xử lý bảng rỗng |
| `#lists.isEmpty(...)` | Kiểm tra danh sách rỗng |

Nếu danh sách null hoặc rỗng, màn hình hiển thị:

```text
Hiện tại nhà hàng đang cập nhật thực đơn, vui lòng quay lại sau
```

Đường dẫn chính:

```text
/bai2/dishes
```
