package ru.nonnull.rustore;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPopupHelper;
import androidx.appcompat.widget.PopupMenu;

import ru.nonnull.rustore.data.Constants;
import ru.nonnull.rustore.data.ItemApplication;
import ru.nonnull.rustore.databinding.ActivityApplicationBinding;

public class ApplicationActivity extends AppCompatActivity {

    private ActivityApplicationBinding binding;
    private PopupMenu popup;

    public static Intent newIntent(Context context, ItemApplication application, String type) {
        Intent intent = new Intent(context, ApplicationActivity.class);
        //Gson gson = new Gson();
        //String textJson = gson.toJson(messagesIntent);
        //intent.putExtra("chat", textJson);
        //ArrayList<Message> messagesIntent,
        //Toast.makeText(context, user.getName(), Toast.LENGTH_SHORT).show();
        //Toast.makeText(context, user.getId(), Toast.LENGTH_SHORT).show();
        //Toast.makeText(context, user.getEmail(), Toast.LENGTH_SHORT).show();
        intent.putExtra(Constants.KEY_NAME, application.getName());
        intent.putExtra(Constants.KEY_IMAGE, application.getImage());
        intent.putExtra(Constants.KEY_DESCRIPTION, application.getDescription());
        intent.putExtra(Constants.KEY_STARS, application.getStars() + "");
        intent.putExtra(Constants.KEY_TYPE, type);
        //Log.d("tagg", user.getId() + " " + user.getEmail() + " " + user.getName());
        return intent;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityApplicationBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.name.setText(getIntent().getStringExtra(Constants.KEY_NAME));
        binding.description.setText(getIntent().getStringExtra(Constants.KEY_DESCRIPTION));
        binding.stars.setText(getIntent().getStringExtra(Constants.KEY_STARS));
        //binding.name.setText(getIntent().getStringExtra(Constants.KEY_NAME));

        if (getIntent().getStringExtra(Constants.KEY_TYPE) == Constants.KEY_UPDATE) {
            binding.download.setText("Обновить");
        } else if (getIntent().getStringExtra(Constants.KEY_TYPE) == "null") {
            binding.download.setText("null");
        }

        binding.back.setOnClickListener(view1 -> {
            onClickBack();
        });

        binding.menu.setOnClickListener(view1 -> {
            onClickMenu(view1, getIntent().getStringExtra(Constants.KEY_NAME));
        });

        binding.more.setOnClickListener(view1 -> {
            onClickMore(getIntent().getStringExtra(Constants.KEY_DESCRIPTION));
        });
    }

    private void onClickBack() {
        onBackPressed();
    }

    private void onClickMenu(View view, String name) {
        showPopup(view, name);
    }

    private void onClickMore(String description) {
        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Описание")
                .setMessage(description)
                .create();
        dialog.show();
    }

    @SuppressLint("RestrictedApi")
    private void showPopup(View view, String name) {
        Context myContext = new ContextThemeWrapper(this, R.style.Base_Theme_RuStore);
        final ViewGroup root = (ViewGroup) this.getWindow().getDecorView().findViewById(android.R.id.content);
        final View viewp = new View(myContext);
        viewp.setLayoutParams(new ViewGroup.LayoutParams(1, 1));
        viewp.setBackgroundColor(Color.TRANSPARENT);
        root.addView(viewp);
        viewp.setX(view.getX());
        viewp.setY(view.getY());
        popup = new PopupMenu(myContext, viewp, Gravity.CENTER);
        MenuPopupHelper popupHelper = new MenuPopupHelper(myContext, (MenuBuilder) popup.getMenu(), viewp);
        popupHelper.setForceShowIcon(true);
        MenuInflater inflater = popup.getMenuInflater();
        inflater.inflate(R.menu.popup_application_menu, popup.getMenu());
        popup.setOnDismissListener(menu -> root.removeView(viewp));

        popupHelper.show();
        popup.setOnMenuItemClickListener(item -> {
            if (item.getItemId() == R.id.share) {
                ClipboardManager clipboard = (ClipboardManager) view.getContext().getSystemService(Context.CLIPBOARD_SERVICE);
                ClipData clip = ClipData.newPlainText(name, name);
                clipboard.setPrimaryClip(clip);
                Toast.makeText(view.getContext(), "Название приложения скопировано в буфер обмена", Toast.LENGTH_SHORT).show();
            }
            return true;
        });
    }
}
