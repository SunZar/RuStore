package ru.nonnull.rustore;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;

import ru.nonnull.rustore.data.AppRepository;
import ru.nonnull.rustore.data.Constants;
import ru.nonnull.rustore.data.PreferenceManager;
import ru.nonnull.rustore.databinding.ActivityMainBinding;
import ru.nonnull.rustore.databinding.ActivityOnboardingBinding;

public class OnboardingActivity extends AppCompatActivity {

    private ActivityOnboardingBinding binding;
    private AppRepository appRepository = new AppRepository();
    private PreferenceManager preferenceManager;
    private int cnt = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityOnboardingBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        preferenceManager = new PreferenceManager(this);

        binding.page.setOnClickListener(view1 -> {
            onClickPage();
        });
    }

    private void onClickPage() {
        cnt++;
        switch (cnt) {
            case 1:
                binding.page.setImageResource(R.drawable.second_page);
                break;
            case 2:
                binding.page.setImageResource(R.drawable.third_page);
                break;
            case 3:
                binding.page.setImageResource(R.drawable.fourth_page);
                break;
            case 4:
                preferenceManager.putBoolean(Constants.KEY_FIRST, false);
                onBackPressed();
                break;
        }
    }
}
