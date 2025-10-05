package ru.nonnull.rustore;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPopupHelper;
import androidx.appcompat.widget.PopupMenu;
import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Date;
import java.util.Locale;
import java.util.Objects;

import ru.nonnull.rustore.data.Constants;
import ru.nonnull.rustore.data.ItemApplication;
import ru.nonnull.rustore.databinding.ItemApplicationBinding;
import ru.nonnull.rustore.databinding.ItemApplicationWideBinding;
import ru.nonnull.rustore.databinding.ItemCategoryBinding;

public class WideApplicationsAdapter extends RecyclerView.Adapter<WideApplicationsAdapter.ViewHolder> {
    private String type = "null";
    private final ArrayList<ItemApplication> applications = new ArrayList<>();

    public void setData(String type, ArrayList<ItemApplication> newData) {
        this.type = type;
        applications.clear();
        applications.addAll(newData);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(
                ItemApplicationWideBinding.inflate(
                        LayoutInflater.from(parent.getContext()),
                        parent,
                        false
                ).getRoot()
        );
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.itemView.setOnClickListener(view1 -> {
            holder.itemBinding.getRoot().getContext().startActivity(
                    ApplicationActivity.newIntent(holder.itemView.getContext(), applications.get(position), type)
            );
        });
        holder.bind(type, applications.get(position));
    }

    @Override
    public int getItemCount() {
        return applications.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        private final ItemApplicationWideBinding itemBinding;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            itemBinding = ItemApplicationWideBinding.bind(itemView);
        }

        public void bind(String type, ItemApplication application) {
            /*if (position == 0) {
                final float scale = this.itemBinding.constraint.getContext().getResources().getDisplayMetrics().density;
                int pixels = (int) (8 * scale + 0.5f);
                ViewGroup.MarginLayoutParams newLayoutParams = (ViewGroup.MarginLayoutParams) itemBinding.constraint.getLayoutParams();
                newLayoutParams.topMargin = pixels;
                itemBinding.constraint.setLayoutParams(newLayoutParams);
            }*/
            if (type == Constants.KEY_DOWNLOAD) {
                itemBinding.download.setText("Установить");
            } else {
                itemBinding.download.setText("Обновить");
            }
            itemBinding.name.setText(application.getName());
            itemBinding.description.setText(application.getDescription());
            itemBinding.stars.setText(application.getStars() + "");
        }
    }
}