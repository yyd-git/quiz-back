package com.yaoyiduo.quiz.service;

import com.yaoyiduo.quiz.model.PageBean;
import com.yaoyiduo.quiz.model.Result;
import com.yaoyiduo.quiz.model.User;

import java.util.List;

public interface UserService {
    public Result addUser(String username, String password, String checkpassword);

    //接口：
    public boolean deleteUserById(Long id);
    public boolean deleteUserByName(String username);
    public boolean hardDeleteUserById(Long id);
    public boolean hardDeleteUserByName(String username);
    PageBean page(Integer page, Integer pageSize);

    List<User> findByName(String keyword);
}
