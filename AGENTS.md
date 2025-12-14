# AGENTS.md

## Java Swing UI

- Khi tạo JFrame UI, luôn tạo file theo kiểu NetBeans GUI Builder (kéo thả):
  - Tạo file `.form` (XML) cho NetBeans Designer
  - Tạo file `.java` với `initComponents()` được generate bởi NetBeans
  - Sử dụng `GroupLayout` thay vì code thuần BorderLayout/FlowLayout
  - Đặt variables declaration ở cuối file với comment `// Variables declaration`
