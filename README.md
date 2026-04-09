Ở Cách A (/bai3/orders/5), số 5 nằm trong path (đường dẫn URL), cụ thể là một phần của tài nguyên → gọi là Path Variable.
Ở Cách B (/bai3/orders?id=5), số 5 nằm trong query string (tham số truy vấn) phía sau dấu ?.
Theo RESTful convention, khi cần truy cập một tài nguyên cụ thể (một đơn hàng) thì nên đặt ID trong path.
Vì vậy, Cách A là phù hợp hơn vì rõ nghĩa, chuẩn REST và dễ đọc.