![img.png](img.png)


Tại sao không thể hoán đổi cho nhau? Thiết kế nào chuẩn RESTful hơn?

Về mặt kỹ thuật: Spring Boot hoàn toàn có thể cho phép bạn đổi chỗ cho nhau (ví dụ dùng /movies?id=M001 hoặc /movies/genre/Sci-Fi). Nó vẫn sẽ chạy.

Về mặt tiêu chuẩn RESTful: Việc hoán đổi sẽ phá vỡ quy tắc thiết kế RESTful API:

Đường dẫn (Path) phải đại diện cho Cây tài nguyên (Resource Hierarchy). Khi bạn gọi /movies/M001, bạn đang nói với server: "Hãy đi vào thư mục movies, lấy cho tôi cuốn băng có dán nhãn M001". M001 là một phần định danh của tài nguyên đó.

Chuỗi truy vấn (Query) đóng vai trò là Bộ lọc (Filter) trên một tập hợp. Khi gọi /movies?genre=Sci-Fi, bạn đang nói: "Hãy vào thư mục movies, lọc ra cho tôi tất cả những cuốn băng thỏa mãn điều kiện thể loại là Sci-Fi".

Nếu bạn dùng /movies?id=M001, bạn đang coi ID như một bộ lọc, điều này làm mất đi tính định danh duy nhất của URL đối với một tài nguyên cụ thể.