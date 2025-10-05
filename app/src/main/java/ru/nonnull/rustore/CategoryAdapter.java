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
import android.widget.Toast;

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

import ru.nonnull.rustore.data.ItemApplication;
import ru.nonnull.rustore.databinding.ItemApplicationBinding;
import ru.nonnull.rustore.databinding.ItemCategoryBinding;

public class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.ViewHolder> {
    private final HashMap<String, ArrayList<ItemApplication>> data = new HashMap<>();

    public void setData(HashMap<String, ArrayList<ItemApplication>> newData) {
        data.clear();
        data.putAll(newData);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public CategoryAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(
                ItemCategoryBinding.inflate(
                        LayoutInflater.from(parent.getContext()),
                        parent,
                        false
                ).getRoot()
        );
    }

    @Override
    public void onBindViewHolder(@NonNull CategoryAdapter.ViewHolder holder, int position) {
        int i = 0;
        String category = "null";
        for (String key : data.keySet()) {
            if (i == position) {
                category = key;
                break;
            }
            i++;
        }

        String finalCategory = category;
        holder.itemBinding.enter.setOnClickListener(view1 -> {
            holder.itemBinding.getRoot().getContext().startActivity(
                    ApplicationListActivity.newIntent(view1.getContext(), finalCategory)
            );
        });

        holder.bind(category, data.get(category), position);
    }

    @Override
    public int getItemCount() {
        return data.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        private final ItemCategoryBinding itemBinding;
        private final ApplicationsAdapter adapter = new ApplicationsAdapter();

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            itemBinding = ItemCategoryBinding.bind(itemView);
        }

        public void bind(String category, ArrayList<ItemApplication> applications, int position) {
            /*if (position == 0) {
                final float scale = this.itemBinding.constraint.getContext().getResources().getDisplayMetrics().density;
                int pixels = (int) (8 * scale + 0.5f);
                ViewGroup.MarginLayoutParams newLayoutParams = (ViewGroup.MarginLayoutParams) itemBinding.constraint.getLayoutParams();
                newLayoutParams.topMargin = pixels;
                itemBinding.constraint.setLayoutParams(newLayoutParams);
            }*/
            itemBinding.applications.setAdapter(adapter);
            adapter.setData(category, applications);

            itemBinding.category.setText(category);
        }
    }
}
