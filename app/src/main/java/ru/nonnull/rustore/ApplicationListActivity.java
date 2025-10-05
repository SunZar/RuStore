package ru.nonnull.rustore;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.PopupMenu;
import androidx.recyclerview.widget.LinearLayoutManager;

import java.util.ArrayList;
import java.util.Arrays;

import ru.nonnull.rustore.data.AppRepository;
import ru.nonnull.rustore.data.Constants;
import ru.nonnull.rustore.data.ItemApplication;
import ru.nonnull.rustore.databinding.ActivityApplicationBinding;
import ru.nonnull.rustore.databinding.ActivityApplicationListBinding;

public class ApplicationListActivity extends AppCompatActivity {

    private ActivityApplicationListBinding binding;
    private final WideApplicationsAdapter adapter = new WideApplicationsAdapter();
    private AppRepository appRepository = new AppRepository();
    private String category;

    public static Intent newIntent(Context context, String category) {
        Intent intent = new Intent(context, ApplicationListActivity.class);
        //Gson gson = new Gson();
        //String textJson = gson.toJson(messagesIntent);
        //intent.putExtra("chat", textJson);
        //ArrayList<Message> messagesIntent,
        //Toast.makeText(context, user.getName(), Toast.LENGTH_SHORT).show();
        //Toast.makeText(context, user.getId(), Toast.LENGTH_SHORT).show();
        //Toast.makeText(context, user.getEmail(), Toast.LENGTH_SHORT).show();
        intent.putExtra(Constants.KEY_CATEGORY, category);
        //Log.d("tagg", user.getId() + " " + user.getEmail() + " " + user.getName());
        return intent;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityApplicationListBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        category = getIntent().getStringExtra(Constants.KEY_CATEGORY);

        ArrayList<ItemApplication> applications = new ArrayList<>();

        for (ItemApplication app : appRepository.getApplications().get(category)) {
            applications.add(app);
        }

        binding.container.setAdapter(adapter);
        binding.container.setLayoutManager(new LinearLayoutManager(this));
        adapter.setData(Constants.KEY_DOWNLOAD, applications);

        binding.title.setText(category);

        binding.back.setOnClickListener(view1 -> {
            onClickBack();
        });
    }

    private void onClickBack() {
        onBackPressed();
    }
}
