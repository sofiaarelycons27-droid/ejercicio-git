package com.example.superapp.api;

import com.example.superapp.models.Post;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.*;
import com.example.superapp.models.Comment;

public interface ApiService {

    // GET /posts - Obtener todos los posts
    @GET("posts")
    Call<List<Post>> getPosts();

    // GET /posts/{id} - Obtener un post específico
    @GET("posts/{id}")
    Call<Post> getPost(@Path("id") int id);

    // POST /posts - Crear un nuevo post
    @POST("posts")
    Call<Post> createPost(@Body Post post);

    // PUT /posts/{id} - Actualizar un post completamente
    @PUT("posts/{id}")
    Call<Post> updatePost(@Path("id") int id, @Body Post post);

    // PATCH /posts/{id} - Actualizar parcialmente un post
    @PATCH("posts/{id}")
    Call<Post> patchPost(@Path("id") int id, @Body Post post);

    // DELETE /posts/{id} - Eliminar un post
    @DELETE("posts/{id}")
    Call<Void> deletePost(@Path("id") int id);

    // GET /posts/{id}/comments - Obtener comentarios de un post
    @GET("posts/{id}/comments")
    Call<List<Comment>> getComments(@Path("id") int id);
}