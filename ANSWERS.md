# Bai 3

- `Food.java` da duoc thiet ke thanh POJO.
- `AppConfiguration` da khai bao bean `multipartResolver` bang `StandardServletMultipartResolver`.
- `AppInitializer.customizeRegistration(...)` da cau hinh upload:
  - `maxFileSize = 5MB`
  - `maxRequestSize = 10MB`
- `POST /foods` dung `@RequestParam("image") MultipartFile file`.
- Co validate:
  - file rong
  - extension phai la `.jpg`, `.jpeg`, `.png`
  - `price >= 0`
- Neu hop le:
  - file duoc luu vao `C:/RikkeiFood_Temp/` bang `transferTo(...)`
  - bai 3 chua xu ly doi ten file, nen van giu ten goc
  - mon an duoc them vao `static List<Food>`
  - console in ra mon vua them va tong so mon hien tai
  - ket qua duoc hien thi truc tiep tai `food-result.jsp`, khong redirect
