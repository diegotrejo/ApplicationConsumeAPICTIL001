package com.example.applicationconsum;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class Users {
    public Users( String baseUrl ){
        this.api = UserApiClient.getApiService( baseUrl );
    }

    private UserApiService api = null;

    public void getById(int id, UserCallBack callBack){
        api.getById(id).enqueue(new Callback<User>() {
            @Override
            public void onResponse(Call<User> call, Response<User> response) {
                if(response.isSuccessful()){
                    callBack.onSuccess(response.body());
                } else {
                    callBack.onError( getErrorMessage( response.code(), response.message() ));
                }
            }

            @Override
            public void onFailure(Call<User> call, Throwable t) {
                callBack.onError(t.getMessage());
            }
        });
    }

    public void getAll(UserListCallBack callBack){
        api.getAll().enqueue(new Callback<List<User>>() {
            @Override
            public void onResponse(Call<List<User>> call, Response<List<User>> response) {
                if(response.isSuccessful()){
                    callBack.onSuccess(response.body());
                } else {
                    callBack.onError( getErrorMessage( response.code(), response.message() ));
                }
            }

            @Override
            public void onFailure(Call<List<User>> call, Throwable t) {
                callBack.onError(t.getMessage());
            }
        });
    }

    public void create(User user, UserCallBack callBack){
        api.create(user).enqueue(new Callback<User>() {
            @Override
            public void onResponse(Call<User> call, Response<User> response) {
                if(response.isSuccessful()){
                    callBack.onSuccess(response.body());
                } else {
                    callBack.onError( getErrorMessage( response.code(), response.message() ));
                }
            }

            @Override
            public void onFailure(Call<User> call, Throwable t) {
                callBack.onError(t.getMessage());
            }
        });
    }

    public void update(int id, User user, UserCallBack callBack){
        api.update(id, user).enqueue(new Callback<User>() {
            @Override
            public void onResponse(Call<User> call, Response<User> response) {
                if( response.isSuccessful()){
                    callBack.onSuccess(response.body());
                } else {
                    callBack.onError( getErrorMessage( response.code(), response.message() ));
                }
            }

            @Override
            public void onFailure(Call<User> call, Throwable t) {
                callBack.onError(t.getMessage());
            }
        });
    }

    public void delete(int id, UserVoidCallBack callBack){
        api.delete(id).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if(response.isSuccessful()){
                    callBack.onSuccess();
                } else {
                    callBack.onError( getErrorMessage( response.code(), response.message() ));
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                callBack.onError(t.getMessage());
            }
        });
    }

    private String getErrorMessage(int errorCode, String errorMessage){
        if(errorCode == 404)
            return "Error: Datos no encontrados";
        else
            return ("Error: " + errorCode + " " + errorMessage).trim();
    }
}
