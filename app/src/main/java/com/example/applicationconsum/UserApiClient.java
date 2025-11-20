package com.example.applicationconsum;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class UserApiClient {

    private static Retrofit retrofit = null;

    public static UserApiService getApiService(String baseUrl)
    {
        if (retrofit == null)
            retrofit = new Retrofit.Builder()
                    .baseUrl(baseUrl)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();

        return retrofit.create(UserApiService.class);
    }
}
