package com.braggairthreethreethree.service;

import com.braggairthreethreethree.dao.GenericDAO;

public interface GenericService<T, ID> {

    abstract GenericDAO<T, ID> getDAO();

    T getById(Integer id) ;

}