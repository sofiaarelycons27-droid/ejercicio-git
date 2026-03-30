package com.example.superapp.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import com.example.superapp.R;
import com.example.superapp.api.ApiClient;
import com.example.superapp.api.ApiService;
import com.example.superapp.models.Post;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PostDetailFragment extends Fragment {

    private TextInputEditText etTitle, etBody;
    private TextView tvPostId;
    private MaterialButton btnUpdate, btnDelete;
    private ProgressBar progressBar;
    private ApiService apiService;
    private Post currentPost;

    public static PostDetailFragment newInstance(Post post) {
        PostDetailFragment fragment = new PostDetailFragment();
        Bundle args = new Bundle();
        args.putSerializable("post", post);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            currentPost = (Post) getArguments().getSerializable("post");
        }
        apiService = ApiClient.getApiService();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_post_detail, container, false);

        initViews(view);
        setupToolbar(view);
        loadPostData();
        setupListeners();

        return view;
    }

    private void initViews(View view) {
        etTitle = view.findViewById(R.id.etTitle);
        etBody = view.findViewById(R.id.etBody);
        tvPostId = view.findViewById(R.id.tvPostId);
        btnUpdate = view.findViewById(R.id.btnUpdate);
        btnDelete = view.findViewById(R.id.btnDelete);
        progressBar = view.findViewById(R.id.progressBar);
    }

    private void setupToolbar(View view) {
        Toolbar toolbar = view.findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> {
            getParentFragmentManager().popBackStack();
        });
    }

    private void loadPostData() {
        if (currentPost != null) {
            tvPostId.setText("ID: " + currentPost.getId());
            etTitle.setText(currentPost.getTitle());
            etBody.setText(currentPost.getBody());
        }
    }

    private void setupListeners() {
        btnUpdate.setOnClickListener(v -> updatePost());
        btnDelete.setOnClickListener(v -> deletePost());
    }

    private void updatePost() {
        String newTitle = etTitle.getText().toString().trim();
        String newBody = etBody.getText().toString().trim();

        if (newTitle.isEmpty() || newBody.isEmpty()) {
            Toast.makeText(getContext(), "Complete todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        progressBar.setVisibility(View.VISIBLE);
        btnUpdate.setEnabled(false);

        Post updatedPost = new Post(currentPost.getId(), currentPost.getUserId(), newTitle, newBody);

        Call<Post> call = apiService.updatePost(currentPost.getId(), updatedPost);
        call.enqueue(new Callback<Post>() {
            @Override
            public void onResponse(Call<Post> call, Response<Post> response) {
                progressBar.setVisibility(View.GONE);
                btnUpdate.setEnabled(true);

                if (response.isSuccessful()) {
                    Toast.makeText(getContext(), "Post actualizado correctamente", Toast.LENGTH_SHORT).show();
                    currentPost = response.body();
                    loadPostData();
                } else {
                    Toast.makeText(getContext(), "Error al actualizar", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Post> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                btnUpdate.setEnabled(true);
                Toast.makeText(getContext(), "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void deletePost() {
        new androidx.appcompat.app.AlertDialog.Builder(getContext())
                .setTitle("Eliminar Post")
                .setMessage("¿Estás seguro de que quieres eliminar este post?")
                .setPositiveButton("Eliminar", (dialog, which) -> {
                    progressBar.setVisibility(View.VISIBLE);
                    btnDelete.setEnabled(false);

                    Call<Void> call = apiService.deletePost(currentPost.getId());
                    call.enqueue(new Callback<Void>() {
                        @Override
                        public void onResponse(Call<Void> call, Response<Void> response) {
                            progressBar.setVisibility(View.GONE);

                            if (response.isSuccessful()) {
                                Toast.makeText(getContext(), "Post eliminado correctamente", Toast.LENGTH_SHORT).show();
                                getParentFragmentManager().popBackStack();
                            } else {
                                Toast.makeText(getContext(), "Error al eliminar", Toast.LENGTH_SHORT).show();
                                btnDelete.setEnabled(true);
                            }
                        }

                        @Override
                        public void onFailure(Call<Void> call, Throwable t) {
                            progressBar.setVisibility(View.GONE);
                            btnDelete.setEnabled(true);
                            Toast.makeText(getContext(), "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    });
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }
}