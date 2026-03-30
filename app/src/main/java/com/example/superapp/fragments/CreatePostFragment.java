package com.example.superapp.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.Toast;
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

public class CreatePostFragment extends Fragment {

    private TextInputEditText etUserId, etTitle, etBody;
    private MaterialButton btnCreate;
    private ProgressBar progressBar;
    private ApiService apiService;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_create_post, container, false);

        initViews(view);
        setupToolbar(view);
        setupListeners();

        return view;
    }

    private void initViews(View view) {
        etUserId = view.findViewById(R.id.etUserId);
        etTitle = view.findViewById(R.id.etTitle);
        etBody = view.findViewById(R.id.etBody);
        btnCreate = view.findViewById(R.id.btnCreate);
        progressBar = view.findViewById(R.id.progressBar);
        apiService = ApiClient.getApiService();
    }

    private void setupToolbar(View view) {
        Toolbar toolbar = view.findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> {
            getParentFragmentManager().popBackStack();
        });
    }

    private void setupListeners() {
        btnCreate.setOnClickListener(v -> createPost());
    }

    private void createPost() {
        String userIdStr = etUserId.getText().toString().trim();
        String title = etTitle.getText().toString().trim();
        String body = etBody.getText().toString().trim();

        if (userIdStr.isEmpty() || title.isEmpty() || body.isEmpty()) {
            Toast.makeText(getContext(), "Complete todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        int userId = Integer.parseInt(userIdStr);

        progressBar.setVisibility(View.VISIBLE);
        btnCreate.setEnabled(false);

        Post newPost = new Post(userId, title, body);

        Call<Post> call = apiService.createPost(newPost);
        call.enqueue(new Callback<Post>() {
            @Override
            public void onResponse(Call<Post> call, Response<Post> response) {
                progressBar.setVisibility(View.GONE);
                btnCreate.setEnabled(true);

                if (response.isSuccessful() && response.body() != null) {
                    Toast.makeText(getContext(), "Post creado correctamente", Toast.LENGTH_SHORT).show();
                    getParentFragmentManager().popBackStack();
                } else {
                    Toast.makeText(getContext(), "Error al crear post", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Post> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                btnCreate.setEnabled(true);
                Toast.makeText(getContext(), "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}