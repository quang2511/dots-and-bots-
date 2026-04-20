DOTS AND BOXES - GAME CHIẾN THUẬT CỔ ĐIỂN
Trò chơi nối chấm ăn ô (Dots and Boxes) được xây dựng hoàn toàn bằng ngôn ngữ Java và thư viện đồ họa Swing. Dự án áp dụng chặt chẽ các nguyên lý lập trình hướng đối tượng (OOP), quản lý sự kiện và thuật toán trí tuệ nhân tạo (AI) cơ bản.

1. Yêu cầu môi trường
JDK 8 trở lên (Đã kiểm tra ổn định trên JDK 23).

Máy tính có hỗ trợ giao diện đồ họa.

Hệ điều hành bất kỳ: Windows, macOS (đặc biệt tối ưu cho MacBook Pro), Linux.

2. Cách chạy ứng dụng
Dùng IDE (Khuyến nghị VS Code / IntelliJ)
Mở thư mục dự án dotsandboxes.

Đảm bảo cấu trúc thư mục chứa src (mã nguồn) và các file tài nguyên (menu.png, gear.png, nhacnen.wav).

Mở file src/DotsAndBoxes.java và nhấn Run.


Bash
# Di chuyển vào thư mục nguồn
cd dotsandboxes/src

# Biên dịch toàn bộ source
javac *.java

# Chạy game
java DotsAndBoxes
3. Điều khiển & Luật chơi
Cách điều khiển
Thao tác: Sử dụng Chuột để click vào các dấu chấm trên bàn cờ.

Luật chọn: Click lần lượt 2 chấm cạnh nhau (ngang hoặc dọc) để nối thành một nét vẽ.

Luật chơi cơ bản
Người chơi nối các chấm thành một cạnh của ô vuông.

Ai hoàn thành được cạnh thứ 4 của một ô vuông sẽ chiếm được ô đó (ô sẽ được tô màu tương ứng) và được đánh tiếp một lượt nữa.

Trò chơi kết thúc khi tất cả các ô trên bàn cờ đã được chiếm. Người dành được nhiều ô hơn là người chiến thắng.

4. Các tính năng nổi bật
Chế độ chơi đa dạng: Hỗ trợ 2 người chơi (PvP) hoặc chơi với Máy (AI).

Tùy chỉnh bàn cờ: Thay đổi kích thước linh hoạt từ 4x6 đến 12x16.

Chọn lượt đi: Cho phép chọn Người hoặc Máy đi trước thông qua giao diện Icon trực quan tại màn hình Options.

Giao diện Responsive: Bàn cờ tự động co giãn kích thước dựa trên số hàng/cột và kích cỡ cửa sổ game.

Menu hiện đại: Tích hợp Side Menu trượt ngang để truy cập nhanh các cài đặt và nhạc nền.

Âm thanh & Hình ảnh: Nhạc nền nhẹ nhàng và hệ thống Icon thân thiện.

5. Cấu trúc dự án
Plaintext
dotsandboxes/
├── src/
│   ├── DotsAndBoxes.java      — Lớp khởi chạy, quản lý chuyển màn hình (CardLayout).
│   ├── GameEngine.java        — Lõi xử lý logic game, tính điểm, kiểm tra ô vuông.
│   ├── GameBoardPanel.java    — Xử lý vẽ đồ họa bàn cờ và sự kiện chuột.
│   ├── GamePanel.java         — Màn hình chơi game chính, tích hợp Menu và Settings.
│   ├── MainMenuPanel.java     — Giao diện Menu chính.
│   ├── OptionsPanel.java      — Giao diện cài đặt: số người chơi, kích thước, lượt đi.
│   ├── GameOverPanel.java     — Màn hình kết thúc và thông báo kết quả.
│   ├── DotsAndBoxesAI.java    — Trí tuệ nhân tạo với 3 cấp độ ưu tiên nước đi.
│   ├── gear.png, menu.png     — Các icon chức năng.
│   ├── user.png, computer.png — Icon đại diện người chơi.
│   └── nhacnen.wav            — Nhạc nền của game.
└── bin/                       — Thư mục chứa các file .class sau khi biên dịch.
6. Xử lý sự cố
Lỗi không nghe thấy nhạc: Đảm bảo file nhạc nền đã được chuyển đổi sang định dạng .wav chuẩn.

Lỗi không hiện ảnh: Code đã tích hợp cơ chế tự động sinh ảnh tàng hình để chống sập ứng dụng nếu file .png bị thất lạc.

Lỗi biên dịch: Hãy chắc chắn bạn đã cài đặt JDK 8 trở lên và thiết lập biến môi trường Java chính xác.

Chúc bạn có những giờ phút đấu trí vui vẻ! 🎮🏆