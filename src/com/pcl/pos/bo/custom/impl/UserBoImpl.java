package com.pcl.pos.bo.custom.impl;

import com.pcl.pos.bo.custom.UserBo;
import com.pcl.pos.dao.CrudUtill;
import com.pcl.pos.dao.SuperDao;
import com.pcl.pos.dao.custom.UserDao;
import com.pcl.pos.dao.custom.impl.UserDaoImpl;
import com.pcl.pos.dto.request.UserRequestDto;
import com.pcl.pos.dto.response.ResponseRolesDto;
import com.pcl.pos.dto.response.ResponseUserDto;
import com.pcl.pos.entity.Role;
import com.pcl.pos.entity.User;
import com.pcl.pos.utill.security.PasswordManager;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class UserBoImpl implements UserBo {
    UserDao userDao=new UserDaoImpl();
    String roleId;
    @Override
    public boolean registerUser(UserRequestDto dto) throws SQLException, ClassNotFoundException {
        if (isExists(dto.getEmail())==null){
            if (dto.getRoleId()==null){
                roleId="AD-001";
            }else {
                roleId= dto.getRoleId();
            }
            System.out.println(roleId);
            return userDao.save(new User(UUID.randomUUID().toString(),
                    dto.getUserName(),
                    new PasswordManager().encode(dto.getRowPw()),
                    dto.getEmail(),
                    dto.getContact(), roleId));

        }

     return false;


    }

    @Override
    public User isExists(String email) throws SQLException, ClassNotFoundException {
     User user=  userDao.findByEmail(email);
     if (user!=null){
         return user;
     }
     return null;
    }

    @Override
    public ResponseUserDto login(UserRequestDto dto) throws SQLException, ClassNotFoundException {
        User user=isExists(dto.getEmail());
        System.out.println(dto.getEmail());

        if (user!=null){
           if (new PasswordManager().check(dto.getRowPw(),user.getPassword())){
               return new ResponseUserDto(user.getEmail(),
                       user.getUserName(),
                       user.getUserId(),
                       getRoleNameById(user.getRoleId()),
                       200,
                       "done....");
           }
           return new ResponseUserDto(user.getEmail(),
                   user.getUserName(),
                   user.getUserId(),
                   getRoleNameById(user.getRoleId()),
                   401,
                   "Incorrect password please check your pwd....");
       }
      return   new ResponseUserDto(user.getEmail(),
                user.getUserName(),
              user.getUserId(),
              getRoleNameById(user.getRoleId()),
                404,
                "User not found");
    }

    @Override
    public List<ResponseRolesDto> fetchAllRoles() throws SQLException, ClassNotFoundException {
        List<ResponseRolesDto> dtoList=new ArrayList<>();
        List<Role> roles=userDao.getAllRoles();
        for (Role r:roles){
            dtoList.add(new ResponseRolesDto(
                    r.getId(),
                    r.getName(),
                    200,
                    "success"
            ));
        }
        return dtoList;
    }

    @Override
    public List<ResponseUserDto> getAllUsers() throws SQLException, ClassNotFoundException {
        List<User> userList= userDao.findAll();
        List<ResponseUserDto> users=new ArrayList<>();
        for (User u:userList){
            users.add(new ResponseUserDto(
                    u.getEmail(),
                    u.getUserName(),
                    u.getUserId(),
                    u.getRoleId(),
                    200,
                    "ok"
            ));
        }

        return users;

    }

    @Override
    public boolean deleteUserById(String id) throws SQLException, ClassNotFoundException {
      boolean isDeleted=userDao.delete(id);
      if (isDeleted){
          return true;
      }
      return false;
    }

    @Override
    public boolean updateUser(UserRequestDto dto,String id) throws SQLException, ClassNotFoundException {
      return userDao.update(new User(
                id,
                dto.getUserName(),
                null,
                dto.getEmail(),
                dto.getContact(),
                dto.getRoleId()
        ));


    }

    @Override
    public String getRoleNameById(String id) throws SQLException, ClassNotFoundException {
      return userDao.getRoleNameById(id);
    }


}
