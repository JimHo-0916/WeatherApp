package com.jim.weatherapp.Adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.jim.weatherapp.Bean.ForecastBean;
import com.jim.weatherapp.databinding.ItemForecastBinding;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

public class MainAdapter extends RecyclerView.Adapter<MainAdapter.ViewHolder> {

    public List<ForecastBean.ForecastItem> _list;
    DecimalFormat df = new DecimalFormat("#.##");

    public MainAdapter() {
        _list = new ArrayList<>();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemForecastBinding binding = ItemForecastBinding.
                inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(binding);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        ItemForecastBinding _binding;

        public ViewHolder(@NonNull ItemForecastBinding binding) {
            super(binding.getRoot());

            _binding = binding;

//            _binding.cardview.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
//                    if (onItemClickListener != null) {
//                        onItemClickListener.onItemClick(getAdapterPosition());
//                    }
//                }
//            });

//            _binding.cardview.setOnLongClickListener(new View.OnLongClickListener() {
//                @Override
//                public boolean onLongClick(View v) {
//                    if (onItemLongClickListener != null) {
//                        onItemLongClickListener.onItemClick(getAdapterPosition());
//                    }
//                    return false;
//                }
//            });

        }
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ForecastBean.ForecastItem bean = _list.get(position);

        String imageUrl =
                "https://openweathermap.org/img/wn/"
                        + bean.weather.get(0).icon
                        + "@2x.png";

        Glide.with(holder.itemView.getContext())
                .load(imageUrl)
                .into(holder._binding.imgWeather);

        holder._binding.tvDay.setText(bean.dateTime.substring(5,16));
        holder._binding.tvMaxMin.setText(bean.main.tempMin + "/" + bean.main.tempMax);

    }

    public void setData(List<ForecastBean.ForecastItem> list) {
        _list = list;
        notifyDataSetChanged();
    }

    public ForecastBean.ForecastItem get(int position) {
        return _list.get(position);
    }

    @Override
    public int getItemCount() {
        return _list.size();
    }

    public interface OnItemLongClickListener {
        void onItemClick(int position);
    }

    private OnItemLongClickListener onItemLongClickListener;

    public void setOnItemLongClickListener(OnItemLongClickListener onItemLongClickListener) {
        this.onItemLongClickListener = onItemLongClickListener;
    }

    public interface OnItemClickListener {
        void onItemClick(int position);
    }

    private OnItemClickListener onItemClickListener;

    public void setOnItemClickListener(OnItemClickListener onItemClickListener) {
        this.onItemClickListener = onItemClickListener;
    }

}