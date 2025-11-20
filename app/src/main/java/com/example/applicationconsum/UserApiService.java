package com.example.applicationconsum;

import retrofit2.Call;
import retrofit2.http.*;
import java.util.List;

public interface UserApiService {
    // indica la ruta del controlador
    @GET("users")                   // verbo GET del controlador "users"
    Call<List<User>> getAll();      // cuando de invoque devuelve una lista de objetos de
                                    // la clase "User"
    @GET("users/{id}")
    Call<User> getById(@Path("id") int id);

    @POST("users")
    Call<User> create(@Body User user);

    @PUT("users/{id}")
    Call<User> update(@Path("id") int id, @Body User user);

    @DELETE("users/{id}")
    Call<Void> delete(@Path("id") int id);
}
