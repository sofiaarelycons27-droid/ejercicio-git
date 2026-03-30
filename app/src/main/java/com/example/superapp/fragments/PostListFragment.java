package com.example.superapp.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.superapp.R;
import com.example.superapp.adapters.PostAdapter;
import com.example.superapp.api.ApiClient;
import com.example.superapp.api.ApiService;
import com.example.superapp.models.Post;
import com.google.android.material.button.MaterialButton;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PostListFragment extends Fragment {

    private RecyclerView rvPosts;
    private ProgressBar progressBar;
    private MaterialButton btnCrearPost;
    private PostAdapter adapter;
    private ApiService apiService;

    // Constructor vacío requerido
    public PostListFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_posts_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        initViews(view);
        setupToolbar(view);
        setupRecyclerView();
        setupListeners();
        loadPosts();
    }

    private void initViews(View view) {
        rvPosts = view.findViewById(R.id.rvPosts);
        progressBar = view.findViewById(R.id.progressBar);
        btnCrearPost = view.findViewById(R.id.btnCrearPost);
        apiService = ApiClient.getApiService();
    }

    private void setupToolbar(View view) {
        Toolbar toolbar = view.findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> {
            if (getActivity() != null) {
                getActivity().onBackPressed();
            }
        });
    }

    private void setupRecyclerView() {
        adapter = new PostAdapter(post -> {
            // Navegar al detalle del post
            PostDetailFragment detailFragment = PostDetailFragment.newInstance(post);
            requireActivity().getSupportFragmentManager().beginTransaction()
                    .replace(R.id.nav_host_fragment, detailFragment)
                    .addToBackStack(null)
                    .commit();
        });
        rvPosts.setLayoutManager(new LinearLayoutManager(getContext()));
        rvPosts.setAdapter(adapter);
    }

    private void setupListeners() {
        btnCrearPost.setOnClickListener(v -> {
            CreatePostFragment createFragment = new CreatePostFragment();
            requireActivity().getSupportFragmentManager().beginTransaction()
                    .replace(R.id.nav_host_fragment, createFragment)
                    .addToBackStack(null)
                    .commit();
        });
    }

    private void loadPosts() {
        progressBar.setVisibility(View.VISIBLE);

        Call<List<Post>> call = apiService.getPosts();
        call.enqueue(new Callback<List<Post>>() {
            @Override
            public void onResponse(Call<List<Post>> call, Response<List<Post>> response) {
                progressBar.setVisibility(View.GONE);

                if (response.isSuccessful() && response.body() != null) {
                    List<Post> posts = response.body();
                    // Mostrar solo primeros 20 posts
                    if (posts.size() > 20) {
                        posts = posts.subList(0, 20);
                    }
                    adapter.setPosts(posts);
                } else {
                    Toast.makeText(getContext(), "Error al cargar posts", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Post>> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                Toast.makeText(getContext(), "Error de conexión: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}