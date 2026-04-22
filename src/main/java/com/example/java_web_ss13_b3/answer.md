thiếu CascadeType.ALL lại gây ra lỗi vì details bên trong chưa được lưu nên hibernate ko lưu 
sinh lỗi 

Dùng FetchType.LAZY vì nó load khi cần chứ eager load luôn tất cả

User → Controller → Service → Repository → Hibernate(Session)→ session.save(prescription)
→ SQL (INSERT) → Database → trả kết quả ngược lại → View