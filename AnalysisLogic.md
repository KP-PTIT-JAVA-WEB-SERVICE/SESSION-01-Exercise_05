# BÁO CÁO PHẦN 1: PHÂN TÍCH LOGIC WEB SERVICE THẦN ĐÈN

## 1. Thiết kế các API Endpoints và HTTP Methods

Web Service cung cấp 3 điều ước qua 3 API Endpoint và 1 API xem lịch sử:

1. **Điều ước 1: Ước có một công việc tốt**
   - HTTP Method: POST
   - Path: `/api/wishes/job`
   - Request Body: `{"wisherName": "String", "desiredJob": "String"}`
   - Phản hồi thành công: HTTP 200 OK kèm thông điệp chúc mừng.

2. **Điều ước 2: Ước giàu có (Điều ước bị cấm)**
   - HTTP Method: POST
   - Path: `/api/wishes/wealth`
   - Request Body: `{"wisherName": "String", "amount": Long}`
   - Phản hồi: Luôn bị từ chối với HTTP 400 Bad Request kèm thông báo: "Ước rằng bạn giàu có là một điều ước không hợp lệ, thần đèn chỉ có thể giúp bạn tìm việc tốt hơn."

3. **Điều ước 3: Ước nhận bảo bối thần kỳ**
   - HTTP Method: POST
   - Path: `/api/wishes/item`
   - Request Body: `{"wisherName": "String", "itemName": "String"}`
   - Phản hồi thành công: HTTP 200 OK kèm thông điệp tạo bảo bối thành công.

4. **Xem lịch sử điều ước**
   - HTTP Method: GET
   - Path: `/api/wishes/history`
   - Request Body: Không có.
   - Phản hồi: HTTP 200 OK trả về danh sách lịch sử các điều ước đã gửi.

---

## 2. Lựa chọn HTTP Status Code cho các trường hợp

- **Điều ước thành công**:
  - Mã trạng thái: `200 OK`
  - Lý do: Yêu cầu xử lý thành công và trả về thông tin kết quả tương ứng.
- **Điều ước bị cấm / Lỗi nghiệp vụ (Ví dụ: Ước giàu có)**:
  - Mã trạng thái: `400 Bad Request` (hoặc `422 Unprocessable Entity`)
  - Lý do: Dữ liệu điều ước không hợp lệ theo quy tắc nghiệp vụ của thần đèn.
- **Hết lượt ước (Quá 3 điều ước thành công)**:
  - Mã trạng thái: `403 Forbidden`
  - Lý do: Client không có quyền thực hiện thêm hành động do đã vượt quá giới hạn cho phép (bị từ chối truy cập tài nguyên).
- **Dữ liệu yêu cầu không hợp lệ (Ví dụ: thiếu trường dữ liệu bắt buộc)**:
  - Mã trạng thái: `400 Bad Request`
  - Lý do: Định dạng request không đúng hoặc thiếu thông tin cần thiết để xử lý.

---

## 3. Cách lưu trữ và truy xuất lịch sử điều ước

- **Lưu trữ**: Do yêu cầu đơn giản không cần cơ sở dữ liệu phức tạp, lịch sử điều ước được lưu trữ tạm thời trong bộ nhớ ứng dụng (In-memory) sử dụng một danh sách thread-safe `CopyOnWriteArrayList<WishLog>`.
- **Truy xuất**: API GET `/api/wishes/history` sẽ đọc trực tiếp từ danh sách này và trả về định dạng JSON của toàn bộ lịch sử (bao gồm cả các điều ước thành công và bị từ chối).
