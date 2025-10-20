package com.example.tourmate.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tourmate.adapters.PopularAdapter;
import com.example.tourmate.databinding.FragmentExploreBinding;
import com.example.tourmate.domain.ItemModel;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class ExploreFragment extends Fragment {
    private FragmentExploreBinding binding;
    private FirebaseDatabase database;
    private ArrayList<ItemModel> allItems;
    private PopularAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentExploreBinding.inflate(inflater, container, false);
        database = FirebaseDatabase.getInstance("https://tour-mate-f6609-default-rtdb.asia-southeast1.firebasedatabase.app");

        allItems = new ArrayList<>();

        setupSearchBar();
        loadAllDestinations();

        return binding.getRoot();
    }

    private void setupSearchBar() {
        binding.searchButton.setOnClickListener(v -> {
            String query = binding.searchEditText.getText().toString().trim();
            if (!query.isEmpty()) {
                filterDestinations(query);
            } else {
                Toast.makeText(getContext(), "Please enter a search term", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void loadAllDestinations() {
        DatabaseReference myRef = database.getReference("Popular");
        binding.progressBarExplore.setVisibility(View.VISIBLE);
        binding.noResultsText.setVisibility(View.GONE);

        myRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if(snapshot.exists()){
                    allItems.clear();
                    for (DataSnapshot issue: snapshot.getChildren()){
                        allItems.add(issue.getValue(ItemModel.class));
                    }
                    displayItems(allItems);
                }
                binding.progressBarExplore.setVisibility(View.GONE);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                binding.progressBarExplore.setVisibility(View.GONE);
                Toast.makeText(getContext(), "Failed to load data", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void filterDestinations(String query) {
        ArrayList<ItemModel> filteredList = new ArrayList<>();
        for (ItemModel item : allItems) {
            if (item.getTitle().toLowerCase().contains(query.toLowerCase())) {
                filteredList.add(item);
            }
        }
        displayItems(filteredList);

        if (filteredList.isEmpty()) {
            binding.noResultsText.setVisibility(View.VISIBLE);
        } else {
            binding.noResultsText.setVisibility(View.GONE);
        }
    }

    private void displayItems(ArrayList<ItemModel> items) {
        binding.recyclerViewExplore.setLayoutManager(
                new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false)
        );
        adapter = new PopularAdapter(items);
        binding.recyclerViewExplore.setAdapter(adapter);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}