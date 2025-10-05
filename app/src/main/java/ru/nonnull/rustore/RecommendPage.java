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
import ru.nonnull.rustore.databinding.FragmentRecommendBinding;

public class RecommendPage extends Fragment {
    private FragmentRecommendBinding binding;
    private String category;
    private final CategoryAdapter adapter = new CategoryAdapter();
    private AppRepository appRepository = new AppRepository();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentRecommendBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.container.setAdapter(adapter);
        binding.container.setLayoutManager(new LinearLayoutManager(this.getContext()));


        category = getArguments().getString(Constants.KEY_CATEGORY);

        if (category == Constants.KEY_ID_APPLICATIONS) {
            adapter.setData(appRepository.getApplications());
        } else {
            adapter.setData(appRepository.getGames());
        }

        //adapter.notifyDataSetChanged();

        /*for (HashMap<String, ArrayList<ItemApplication>> appRep : appRepository.get()) {
            Toast.makeText(this.getContext(), appRep.get("Шоппинг").get(0).getName(), Toast.LENGTH_LONG).show();
        }*/

        //Toast.makeText(this.getContext(), appRepository.get().get("Шоппинг").get(0).getName(), Toast.LENGTH_LONG).show();

    }
}