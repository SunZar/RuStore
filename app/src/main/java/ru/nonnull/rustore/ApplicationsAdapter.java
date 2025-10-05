package ru.nonnull.rustore;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.util.Base64;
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

import java.io.ByteArrayInputStream;
import java.io.InputStream;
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
import ru.nonnull.rustore.databinding.ItemCategoryBinding;

public class ApplicationsAdapter extends RecyclerView.Adapter<ApplicationsAdapter.ViewHolder> {
    private String category = "null";
    private final ArrayList<ItemApplication> applications = new ArrayList<>();

    public void setData(String category, ArrayList<ItemApplication> newData) {
        this.category = category;
        applications.clear();
        applications.addAll(newData);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(
                ItemApplicationBinding.inflate(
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
                    ApplicationActivity.newIntent(holder.itemView.getContext(), applications.get(position), Constants.KEY_DOWNLOAD)
            );
        });
        holder.bind(applications.get(position));
    }

    @Override
    public int getItemCount() {
        return applications.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        private final ItemApplicationBinding itemBinding;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            itemBinding = ItemApplicationBinding.bind(itemView);
        }

        public void bind(ItemApplication application) {
            /*if (position == 0) {
                final float scale = this.itemBinding.constraint.getContext().getResources().getDisplayMetrics().density;
                int pixels = (int) (8 * scale + 0.5f);
                ViewGroup.MarginLayoutParams newLayoutParams = (ViewGroup.MarginLayoutParams) itemBinding.constraint.getLayoutParams();
                newLayoutParams.topMargin = pixels;
                itemBinding.constraint.setLayoutParams(newLayoutParams);
            }*/

            itemBinding.name.setText(application.getName());
            itemBinding.description.setText(application.getDescription());
            itemBinding.stars.setText(application.getStars() + "");

            if (application.getImage() != "image") {
                Bitmap myBitmap = this.ConvertToImage(application.getImage());
                itemBinding.image.setImageBitmap(myBitmap);
            }
        }

        public Bitmap ConvertToImage(String image){
            try{
                InputStream stream = new ByteArrayInputStream(Base64.decode(image.getBytes(), Base64.DEFAULT));
                Bitmap bitmap = BitmapFactory.decodeStream(stream);
                return bitmap;
            }
            catch (Exception e) {
                return null;
            }
        }
    }
}