1. Lỗi tính phí cân nặng với số lẻ
- Code: weightFee = 50000 + (Math.floor(weightKg - 1) * 10000);

- Quy tắc:
  1kg đầu tiên: 50.000
  Mỗi kg tiếp theo hoặc phân số của kg: +10.000

<=> 1.5kg -> tính thêm 1kg
2.3kg -> tính thêm 2kg

=> dùng làm tròn lên (Math.ceil), không phải làm tròn xuống (Math.floor).

Ví dụ lỗi
Trường hợp 1: 1.5kg
Code hiện tại: Math.floor(1.5 - 1) = Math.floor(0.5) = 0 => 50000
Kết quả đúng: 50000 + 10000 = 60000

Trường hợp 2: 2.3kg
Code hiện tại: Math.floor(2.3 - 1) = Math.floor(1.3) = 1 => 50000 + 10000 = 60000
Kết quả đúng: 50000 + 20000 = 70000

2. Lỗi logic phí khoảng cách
   Code hiện tại
   if (distanceKm < 10) {
   distanceFee = 0;
   } else if (distanceKm < 50) {
   distanceFee = distanceKm * 5000;
   } else {
   distanceFee = distanceKm * 4000;
   }

- Quy tắc
  Dưới 10km -> miễn phí
  Từ 10km đến dưới 50km -> 5.000/km
  Từ 50km trở lên -> 4.000/km

- Code hiện tại đang:
  Tính toàn bộ quãng đường theo 1 mức giá
  Không tách phần trước và sau mốc 50km