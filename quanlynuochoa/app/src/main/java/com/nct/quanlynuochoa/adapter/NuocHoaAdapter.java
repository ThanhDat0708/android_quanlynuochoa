package com.nct.quanlynuochoa.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;

import com.nct.quanlynuochoa.R;
import com.nct.quanlynuochoa.model.NuocHoa;

import java.util.List;
import java.util.Locale;

@SuppressWarnings("unused")
public class NuocHoaAdapter extends BaseAdapter {
    public interface OnItemActionListener {
        void onEdit(NuocHoa nuocHoa);
        void onDelete(NuocHoa nuocHoa);
    }

    private Context context;
    private List<NuocHoa> list;
    private OnItemActionListener listener;
    private LayoutInflater inflater;

    public NuocHoaAdapter(Context context, List<NuocHoa> list, OnItemActionListener listener) {
        this.context = context;
        this.list = list;
        this.listener = listener;
        this.inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {
        return list != null ? list.size() : 0;
    }

    @Override
    public Object getItem(int position) {
        return list.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.item_nuoc_hoa, parent, false);
            holder = new ViewHolder(convertView);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        NuocHoa item = list.get(position);
        holder.textTen.setText(item.getTen());
        holder.textChiTiet.setText(String.format(Locale.getDefault(),
                "Mã: %s | Thương hiệu: %s | Dung tích: %dml | Giới tính: %s",
                item.getMa(), item.getThuongHieu(), item.getDungTich(), item.getGioiTinh()));
        holder.textGia.setText(String.format(Locale.getDefault(), "Giá: %,.0f đ", item.getGia()));

        holder.btnSua.setOnClickListener(v -> {
            if (listener != null) {
                listener.onEdit(item);
            }
        });

        holder.btnXoa.setOnClickListener(v -> {
            if (listener != null) {
                listener.onDelete(item);
            }
        });

        return convertView;
    }

    public void updateList(List<NuocHoa> newList) {
        this.list = newList;
        notifyDataSetChanged();
    }

    private static class ViewHolder {
        TextView textTen;
        TextView textChiTiet;
        TextView textGia;
        Button btnSua;
        Button btnXoa;

        ViewHolder(View view) {
            textTen = view.findViewById(R.id.textViewTenNuocHoa);
            textChiTiet = view.findViewById(R.id.textViewChiTietNuocHoa);
            textGia = view.findViewById(R.id.textViewGiaNuocHoa);
            btnSua = view.findViewById(R.id.buttonSua);
            btnXoa = view.findViewById(R.id.buttonXoa);
        }
    }
}

