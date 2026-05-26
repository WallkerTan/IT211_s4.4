Lỗi thứ nhất là dùng @PostMapping thay vì @PutMapping. 
POST dùng để tạo mới tài nguyên, còn ở đây mục đích là 
cập nhật một sản phẩm đã tồn tại, phải dùng PUT. 
Dùng sai HTTP method là sai ngữ nghĩa REST và có thể gây 
nhầm lẫn cho cả client lẫn các dev khác trong team.

Lỗi thứ hai là dùng Product làm cả kiểu nhận vào lẫn kiểu trả về
mà không tách request/response riêng. Khi nhận @RequestBody Product p,
client có thể gửi lên cả productId trong body trong khi productId
đã có trên URL rồi, dễ gây conflict nếu hai giá trị không khớp nhau.
Nên dùng một class request riêng không chứa ID, còn ID thì chỉ lấy từ @PathVariable.