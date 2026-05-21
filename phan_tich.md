Trong Spring AOP, @Before Advice là một đoạn mã được cấu hình để chạy trước khi phương thức gốc (JoinPoint) được gọi. Nguyên lý hoạt động của luồng thực thi như sau:

Khi có request gọi vào hàm addProduct(), Spring AOP sẽ chặn lại và gọi Advice @Before chạy trước.

Nếu Advice @Before chạy và kết thúc một cách bình thường (tức là chạy hết các dòng code trong nó mà không bị lỗi gì), Spring sẽ tự động cho phép luồng chạy tiếp tục đi vào hàm addProduct() gốc.

Lệnh System.out.println("...") chỉ đơn thuần là một thao tác in chuỗi ra màn hình Console. Lệnh này thực thi rất trơn tru và hoàn toàn không sinh ra lỗi.

Do không có gì làm gián đoạn chương trình, Aspect coi như đã "hoàn thành nhiệm vụ trước thời hạn" và "mở cửa" cho logic thêm sản phẩm tiếp tục chạy.

Cách giải quyết: Cách duy nhất để bẻ gãy (ngắt) luồng thực thi trong Java nói chung và trong @Before Advice nói riêng là ném ra một Ngoại lệ (Exception). Khi một Exception bị ném ra mà không được try-catch tại chỗ, JVM sẽ ngay lập tức hủy bỏ luồng chạy hiện tại và văng lỗi, từ đó chặn đứng hoàn toàn việc đi tới phương thức gốc.