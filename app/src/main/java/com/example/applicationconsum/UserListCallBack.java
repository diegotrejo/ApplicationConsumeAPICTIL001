package com.example.applicationconsum;

import java.util.List;

public interface UserListCallBack {
    void onSuccess(List<User> users);
    void onError(String error);
}
