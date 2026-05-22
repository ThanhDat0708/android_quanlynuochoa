package com.nct.quanlynuochoa.function;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.nct.quanlynuochoa.R;
import com.nct.quanlynuochoa.model.NuocHoa;
import com.nct.quanlynuochoa.sqlite.NuocHoaDao;

public class SuaNuocHoaActivity extends AppCompatActivity {
    public static final String EXTRA_NUOC_HOA_ID = "nuoc_hoa_id";

    private TextInputLayout layoutMa;
    private TextInputLayout layoutTen;
    private TextInputLayout layoutThuongHieu;
    private TextInputLayout layoutGia;
    private TextInputLayout layoutDungTich;
    private TextInputLayout layoutGioiTinh;
    private TextInputLayout layoutMoTa;

    private TextInputEditText editMa;
    private TextInputEditText editTen;
    private TextInputEditText editThuongHieu;
    private TextInputEditText editGia;
    private TextInputEditText editDungTich;
    private TextInputEditText editGioiTinh;
    private TextInputEditText editMoTa;

    private NuocHoaDao nuocHoaDao;
    private NuocHoa current;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sua_nuoc_hoa);

        nuocHoaDao = new NuocHoaDao(this);

        layoutMa = findViewById(R.id.layoutMaNuocHoa);
        layoutTen = findViewById(R.id.layoutTenNuocHoa);
        layoutThuongHieu = findViewById(R.id.layoutThuongHieu);
        layoutGia = findViewById(R.id.layoutGia);
        layoutDungTich = findViewById(R.id.layoutDungTich);
        layoutGioiTinh = findViewById(R.id.layoutGioiTinh);
        layoutMoTa = findViewById(R.id.layoutMoTa);

        editMa = findViewById(R.id.editMaNuocHoa);
        editTen = findViewById(R.id.editTenNuocHoa);
        editThuongHieu = findViewById(R.id.editThuongHieu);
        editGia = findViewById(R.id.editGia);
        editDungTich = findViewById(R.id.editDungTich);
        editGioiTinh = findViewById(R.id.editGioiTinh);
        editMoTa = findViewById(R.id.editMoTa);

        Button btnLuu = findViewById(R.id.buttonLuu);
        Button btnHuy = findViewById(R.id.buttonHuy);

        btnLuu.setOnClickListener(v -> handleSave());
        btnHuy.setOnClickListener(v -> finish());

        int id = getIntent().getIntExtra(EXTRA_NUOC_HOA_ID, -1);
        if (id == -1) {
            Toast.makeText(this, "Không tìm thấy dữ liệu để sửa", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        current = nuocHoaDao.getById(id);
        if (current == null) {
            Toast.makeText(this, "Không tìm thấy dữ liệu để sửa", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        bindData(current);
    }

    private void bindData(NuocHoa nuocHoa) {
        editMa.setText(nuocHoa.getMa());
        editTen.setText(nuocHoa.getTen());
        editThuongHieu.setText(nuocHoa.getThuongHieu());
        editGia.setText(String.valueOf((long) nuocHoa.getGia()));
        editDungTich.setText(String.valueOf(nuocHoa.getDungTich()));
        editGioiTinh.setText(nuocHoa.getGioiTinh());
        editMoTa.setText(nuocHoa.getMoTa());
    }

    private void handleSave() {
        if (current == null) {
            return;
        }

        clearErrors();

        String ma = valueOf(editMa);
        String ten = valueOf(editTen);
        String thuongHieu = valueOf(editThuongHieu);
        String giaText = valueOf(editGia);
        String dungTichText = valueOf(editDungTich);
        String gioiTinh = valueOf(editGioiTinh);
        String moTa = valueOf(editMoTa);

        if (TextUtils.isEmpty(ma)) {
            layoutMa.setError("Nhập mã nước hoa");
            return;
        }
        if (TextUtils.isEmpty(ten)) {
            layoutTen.setError("Nhập tên nước hoa");
            return;
        }
        if (TextUtils.isEmpty(thuongHieu)) {
            layoutThuongHieu.setError("Nhập thương hiệu");
            return;
        }
        if (TextUtils.isEmpty(giaText)) {
            layoutGia.setError("Nhập giá");
            return;
        }
        if (TextUtils.isEmpty(dungTichText)) {
            layoutDungTich.setError("Nhập dung tích");
            return;
        }
        if (TextUtils.isEmpty(gioiTinh)) {
            layoutGioiTinh.setError("Nhập giới tính");
            return;
        }

        double gia;
        int dungTich;
        try {
            gia = Double.parseDouble(giaText);
        } catch (NumberFormatException e) {
            layoutGia.setError("Giá phải là số");
            return;
        }
        try {
            dungTich = Integer.parseInt(dungTichText);
        } catch (NumberFormatException e) {
            layoutDungTich.setError("Dung tích phải là số nguyên");
            return;
        }

        current.setMa(ma);
        current.setTen(ten);
        current.setThuongHieu(thuongHieu);
        current.setGia(gia);
        current.setDungTich(dungTich);
        current.setGioiTinh(gioiTinh);
        current.setMoTa(moTa);

        boolean success = nuocHoaDao.update(current);
        if (success) {
            Toast.makeText(this, "Đã cập nhật nước hoa", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Không thể cập nhật. Kiểm tra mã bị trùng.", Toast.LENGTH_SHORT).show();
        }
    }

    private void clearErrors() {
        layoutMa.setError(null);
        layoutTen.setError(null);
        layoutThuongHieu.setError(null);
        layoutGia.setError(null);
        layoutDungTich.setError(null);
        layoutGioiTinh.setError(null);
        layoutMoTa.setError(null);
    }

    private String valueOf(TextInputEditText editText) {
        return editText.getText() == null ? "" : editText.getText().toString().trim();
    }
}

