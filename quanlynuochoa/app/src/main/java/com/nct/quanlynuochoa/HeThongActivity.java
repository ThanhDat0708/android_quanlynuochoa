package com.nct.quanlynuochoa;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.nct.quanlynuochoa.activity.MainActivity;
import com.nct.quanlynuochoa.adapter.NuocHoaAdapter;
import com.nct.quanlynuochoa.function.SuaNuocHoaActivity;
import com.nct.quanlynuochoa.function.ThemNuocHoaActivity;
import com.nct.quanlynuochoa.model.NuocHoa;
import com.nct.quanlynuochoa.sqlite.NuocHoaDao;

import java.util.ArrayList;
import java.util.List;

public class HeThongActivity extends AppCompatActivity implements NuocHoaAdapter.OnItemActionListener {
    private static final String PREF_LOGIN = "login_pref";
    private static final String KEY_SESSION_ACTIVE = "session_active";

    private final List<NuocHoa> danhSach = new ArrayList<>();
    private NuocHoaDao nuocHoaDao;
    private NuocHoaAdapter adapter;
    private SharedPreferences loginPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_he_thong);

        loginPreferences = getSharedPreferences(PREF_LOGIN, MODE_PRIVATE);
        nuocHoaDao = new NuocHoaDao(this);

        ListView listView = findViewById(R.id.listViewNuocHoa);
        adapter = new NuocHoaAdapter(this, danhSach, this);
        listView.setAdapter(adapter);

        findViewById(R.id.buttonThemNuocHoa).setOnClickListener(v -> moThemNuocHoa());
        findViewById(R.id.buttonDangXuat).setOnClickListener(v -> dangXuat());
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }

    private void loadData() {
        danhSach.clear();
        danhSach.addAll(nuocHoaDao.getAll());
        adapter.notifyDataSetChanged();
    }

    private void moThemNuocHoa() {
        Intent intent = new Intent(this, ThemNuocHoaActivity.class);
        startActivity(intent);
    }

    private void moSuaNuocHoa(int id) {
        Intent intent = new Intent(this, SuaNuocHoaActivity.class);
        intent.putExtra(SuaNuocHoaActivity.EXTRA_NUOC_HOA_ID, id);
        startActivity(intent);
    }

    private void dangXuat() {
        loginPreferences.edit().putBoolean(KEY_SESSION_ACTIVE, false).apply();
        Intent intent = new Intent(this, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    @Override
    public void onEdit(NuocHoa nuocHoa) {
        moSuaNuocHoa(nuocHoa.getId());
    }

    @Override
    public void onDelete(NuocHoa nuocHoa) {
        new MaterialAlertDialogBuilder(this)
                .setTitle("Xóa nước hoa")
                .setMessage("Bạn có chắc muốn xóa " + nuocHoa.getTen() + " không?")
                .setPositiveButton("Xóa", (dialog, which) -> {
                    if (nuocHoaDao.delete(nuocHoa.getId())) {
                        loadData();
                        Toast.makeText(this, "Đã xóa nước hoa", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(this, "Không tìm thấy dữ liệu để xóa", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Hủy", null)
                .show();
    }
}
