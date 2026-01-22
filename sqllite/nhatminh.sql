-- Câu 1. Hiển thị tất cả thông tin trong bảng SINHVIEN
SELECT * FROM SINHVIEN;

-- Câu 2. Hiển thị các học phần có số tín chỉ lớn hơn 3 gồm các thông tin:
mahocphan đặt bí danh (Alias) là Mã học phần, tenhocphan đặt bí danh là
Tên học phần
SELECT MaHocPhan AS 'Mã học phần', TenHocPhan AS 'Tên học phần' FROM HOCPHAN WHERE SoTinChi > 3;

-- Câu 3. Hiển thị danh sách sinh viên nữ của trường gồm các thông tin: masv,
hodem, ten, ngay sinh, gioitinh. Kết quả trả về sắp xếp giảm dần theo tên
sinh viên
SELECT MaSV, HoDem, Ten, NgaySinh, GioiTinh FROM SINHVIEN WHERE GioiTinh = 0 ORDER BY Ten DESC;

-- Câu 4. Hiển thị bảng điểm lần 1 của học phần có mã là tindc gồm các thông tin
sau: masv, ho va ten (ghép giữa hai cột hodem và ten), diem.
SELECT SINHVIEN.MaSV, CONCAT(SINHVIEN.HoDem, ' ', SINHVIEN.Ten) AS HoTen, DIEMTHI.Diem
FROM SINHVIEN INNER JOIN DIEMTHI ON SINHVIEN.MaSV = DIEMTHI.MaSV
WHERE MaHocPhan = 'tindc' AND LanThi = 1
ORDER BY Diem DESC;

-- Câu 5. Hiển thị danh sách sinh viên của khoa Khoa học Máy tính gồm các thông
tin masv, hodem, ten, tenlop, namnhaphoc.
SELECT MaSV, HoDem, Ten, TenLop, NamNhapHoc FROM SINHVIEN 
INNER JOIN LOP ON SINHVIEN.MaLop = LOP.MaLop 
INNER JOIN KHOA ON LOP.MaKhoa = KHOA.MaKhoa 
WHERE KHOA.MaKhoa = 'khmt';

-- Câu 6. Hiển thị những sinh viên nữ thi lại học phần tên SQL Server gồm các
thông tin sau: masv, hodem, ten, tenlop.
SELECT SINHVIEN.MaSV, SINHVIEN.HoDem, SINHVIEN.Ten, LOP.TenLop FROM SINHVIEN
INNER JOIN DIEMTHI ON SINHVIEN.MaSV = DIEMTHI.MaSV
INNER JOIN LOP ON SINHVIEN.MaLop = LOP.MaLop
WHERE LanThi > 1 AND DIEMTHI.MaHocPhan = 'sql';

-- Câu 7. Hiển thị những sinh viên khóa 1 có điểm thi lần 1 từ 8 đến 9 gồm các
thông tin sau: masv, hodem, ten, tenlop, tenmonhoc, diem, tenkhoa.
SELECT SINHVIEN.MaSV, SINHVIEN.HoDem, SINHVIEN.Ten, LOP.TenLop, HOCPHAN.TenHocPhan, DIEMTHI.Diem, KHOA.TenKhoa 
FROM SINHVIEN
INNER JOIN LOP ON SINHVIEN.MaLop = LOP.MaLop
INNER JOIN KHOA ON LOP.MaKhoa = KHOA.MaKhoa
INNER JOIN DIEMTHI ON SINHVIEN.MaSV = DIEMTHI.MaSV
INNER JOIN HOCPHAN ON DIEMTHI.MaHocPhan = HOCPHAN.MaHocPhan
WHERE LOP.KhoaHoc = 1 AND DIEMTHI.LanThi = 1 AND DIEMTHI.Diem BETWEEN 8 AND 9;

-- Câu 8. Hiển thị masv, hodem, ten, trung bình điểm lần 1 của từng sinh viên.
SELECT SINHVIEN.MaSV, SINHVIEN.HoDem, SINHVIEN.Ten, AVG(Diem) AS DiemTrungBinhLan1
FROM SINHVIEN 
INNER JOIN DIEMTHI ON SINHVIEN.MaSV = DIEMTHI.MaSV
WHERE DIEMTHI.LanThi = 1
GROUP BY SINHVIEN.MaSV, SINHVIEN.HoDem, SINHVIEN.Ten;

-- Câu 9. Hiển thị makhoa, tenkhoa, số sinh viên của mỗi khoa.
SELECT KHOA.MaKhoa, KHOA.TenKhoa, COUNT(MaSV) AS SoLuongSinhVien
FROM KHOA
INNER JOIN LOP ON KHOA.MaKhoa = LOP.MaKhoa
INNER JOIN SINHVIEN ON LOP.MaLop = SINHVIEN.MaLop
GROUP BY KHOA.MaKhoa;

-- Câu 10. Hiển thị mã lớp, tên lớp có nhiều hơn 2 sinh viên.
SELECT LOP.MaLop, LOP.TenLop FROM LOP
INNER JOIN SINHVIEN ON LOP.MaLop = SINHVIEN.MaLop
GROUP BY LOP.MaLOP
HAVING COUNT(MaSV) > 2;

-- Câu 11. Hiển thị mã sinh viên, họ và tên, tên lớp có điểm trung bình lần 1 lớn hơn 7.
SELECT SINHVIEN.MaSV, CONCAT(SINHVIEN.HoDem, ' ', SINHVIEN.Ten) AS HoTen, LOP.TenLop 
FROM SINHVIEN
INNER JOIN LOP ON SINHVIEN.MaLop = LOP.MaLop
INNER JOIN DIEMTHI ON SINHVIEN.MaSV = DIEMTHI.MaSV
WHERE DIEMTHI.LanThi = 1
GROUP BY SINHVIEN.MaSV
HAVING AVG(DIEMTHI.Diem) > 7;

-- Câu 12. Hiển thị mã sinh viên, họ và tên, tên lớp, tên khoa của những sinh viên từ
23 đến 30 tuổi, kết quả trả về sắp xếp giảm dần theo tên.
SELECT SINHVIEN.MaSV, CONCAT(SINHVIEN.HoDem, ' ', SINHVIEN.Ten) AS HoTen, LOP.TenLop, KHOA.TenKhoa
FROM SINHVIEN
INNER JOIN LOP ON SINHVIEN.MaLop = LOP.MaLop
INNER JOIN KHOA ON LOP.MaKhoa = KHOA.MaKhoa
WHERE 2025 - YEAR(SINHVIEN.NgaySinh) BETWEEN 23 AND 30
ORDER BY SINHVIEN.Ten DESC;

-- Câu 13. Hiển thị masv, ho va ten, diem của những sinh viên thi lần 1 học phần có
mã là SQL cao điểm nhất (HD: sử dụng View trung gian).
SELECT SINHVIEN.MaSV, CONCAT(SINHVIEN.HoDem, ' ', SINHVIEN.Ten) AS HoTen, DIEMTHI.Diem
FROM SINHVIEN
INNER JOIN DIEMTHI ON SINHVIEN.MaSV = DIEMTHI.MaSV
WHERE DIEMTHI.MaHocPhan = 'sql' 
AND DIEMTHI.LanThi = 1
AND DIEMTHI.Diem = (SELECT MAX(DIEMTHI.Diem) FROM DIEMTHI WHERE DIEMTHI.MaHocPhan = 'sql' AND DIEMTHI.LanThi = 1);