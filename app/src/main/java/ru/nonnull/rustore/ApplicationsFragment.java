package ru.nonnull.rustore;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import ru.nonnull.rustore.data.Constants;
import ru.nonnull.rustore.databinding.FragmentGamesBinding;

public class ApplicationsFragment extends Fragment {

    private FragmentGamesBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentGamesBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        onClickRecommend();

        binding.clickableRecommende.setOnClickListener(view1 -> {
            onClickRecommend();
        });

        binding.clickableBest.setOnClickListener(view1 -> {
            onClickBest();
        });
    }

    private void onClickRecommend() {
        binding.selectorBest.setVisibility(View.GONE);
        binding.selectorRecommende.setVisibility(View.VISIBLE);
        RecommendPage fragment = new RecommendPage();
        Bundle bundle = new Bundle();
        bundle.putString(Constants.KEY_CATEGORY, Constants.KEY_ID_APPLICATIONS);
        fragment.setArguments(bundle);
        getChildFragmentManager() //or parent
                .beginTransaction()
                .replace(R.id.page, fragment)
                .commit();
    }

    private void onClickBest() {
        binding.selectorBest.setVisibility(View.VISIBLE);
        binding.selectorRecommende.setVisibility(View.GONE);
        BestPage fragment = new BestPage();
        Bundle bundle = new Bundle();
        bundle.putString(Constants.KEY_CATEGORY, Constants.KEY_ID_APPLICATIONS);
        fragment.setArguments(bundle);
        getChildFragmentManager() //or parent
                .beginTransaction()
                .replace(R.id.page, fragment)
                .commit();
    }
}
