package ru.nonnull.rustore;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import org.checkerframework.checker.units.qual.A;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import ru.nonnull.rustore.data.AppRepository;
import ru.nonnull.rustore.data.Constants;
import ru.nonnull.rustore.data.ItemApplication;
import ru.nonnull.rustore.data.PreferenceManager;
import ru.nonnull.rustore.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private AppRepository appRepository = new AppRepository();
    private PreferenceManager preferenceManager;
    FirebaseFirestore database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        preferenceManager = new PreferenceManager(this);

        onClickMenuGames();

        //loadData();

        if (preferenceManager.getBoolean(Constants.KEY_FIRST)) {
            this.startActivity(
                    new Intent(this, OnboardingActivity.class)
            );
        }

        binding.menuNavigation.setOnItemSelectedListener(item -> {
            if (item.getItemId() == R.id.games) {
                onClickMenuGames();
            } else if (item.getItemId() == R.id.applications) {
                onClickMenuApplications();
            } else if (item.getItemId() == R.id.updates) {
                onClickMenuUpdates();
            }
            return true;
        });
    }

    private void loadData() {
        /*database.collection(Constants.KEY_COLLECTION_APPLICATIONS)
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful() && task.getResult() != null && task.getResult().size() > 0) {
                        List<DocumentSnapshot> documents = task.getResult().getDocuments();

                        ArrayList<ItemApplication> apps = new ArrayList<>();

                        HashMap<String, ArrayList<ItemApplication>> hashMap = new HashMap<>();

                        for (DocumentSnapshot doc : documents) {
                            ItemApplication app = new ItemApplication(
                                    doc.getString(Constants.KEY_NAME),
                                    doc.getString(Constants.KEY_IMAGE),
                                    doc.getString(Constants.KEY_DESCRIPTION),
                                    (int) doc.get(Constants.KEY_STARS)
                            );

                            apps.add(app);
                            hashMap.put(doc.getString(Constants.KEY_CATEGORY), hashMap.get())
                        }


                        hashMap.

                        appRepository.setApplications(apps);


                        preferenceManager.putString(Constants.KEY_FRIENDS_PATH, documentSnapshot.getId());
                        ChatsFragment fragment = new ChatsFragment();
                        Bundle bundle = new Bundle();
                        bundle.putInt("entryType", 2);
                        fragment.setArguments(bundle);
                        getFragmentManager()
                                .beginTransaction()
                                .replace(R.id.frame_layout, fragment)
                                .commit();
                    } else {
                        addFriendsDocumentToFirebase();
                    }
                });*/
    }

    private void onClickMenuGames() {
        GamesFragment fragment = new GamesFragment();
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment, fragment)
                .commit();
    }

    private void onClickMenuApplications() {
        ApplicationsFragment fragment = new ApplicationsFragment();
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment, fragment)
                .commit();
    }

    private void onClickMenuUpdates() {
        UpdatesFragment fragment = new UpdatesFragment();
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment, fragment)
                .commit();
    }
}