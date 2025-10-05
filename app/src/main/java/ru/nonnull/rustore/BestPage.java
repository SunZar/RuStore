package ru.nonnull.rustore;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import java.util.ArrayList;
import java.util.HashMap;

import ru.nonnull.rustore.data.AppRepository;
import ru.nonnull.rustore.data.Constants;
import ru.nonnull.rustore.data.ItemApplication;
import ru.nonnull.rustore.databinding.FragmentBestBinding;
import ru.nonnull.rustore.databinding.FragmentRecommendBinding;

public class BestPage extends Fragment {
    private FragmentBestBinding binding;
    private String category;
    private final WideApplicationsAdapter adapter = new WideApplicationsAdapter();
    private AppRepository appRepository = new AppRepository();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentBestBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        category = getArguments().getString(Constants.KEY_CATEGORY);

        binding.container.setAdapter(adapter);
        binding.container.setLayoutManager(new LinearLayoutManager(this.getContext()));

        ArrayList<ItemApplication> itemApplications = new ArrayList<>();

        if (category == Constants.KEY_ID_APPLICATIONS) {
            for (String key : appRepository.getApplications().keySet()) {
                itemApplications.addAll(appRepository.getApplications().get(key));
            }
        } else {
            for (String key : appRepository.getGames().keySet()) {
                itemApplications.addAll(appRepository.getGames().get(key));
            }
        }

        adapter.setData(Constants.KEY_DOWNLOAD, itemApplications);
        //adapter.notifyDataSetChanged();

        /*for (HashMap<String, ArrayList<ItemApplication>> appRep : appRepository.get()) {
            Toast.makeText(this.getContext(), appRep.get("Шоппинг").get(0).getName(), Toast.LENGTH_LONG).show();
        }*/

        //Toast.makeText(this.getContext(), appRepository.get().get("Шоппинг").get(0).getName(), Toast.LENGTH_LONG).show();

    }
}