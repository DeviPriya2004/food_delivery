package com.tap.DAO;

import com.tap.model.User;

public interface UserDAO {
  public int addUser(User user);
  public String getUser(String email);
}
