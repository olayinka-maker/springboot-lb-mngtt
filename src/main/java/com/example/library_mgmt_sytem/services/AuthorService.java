package com.example.library_mgmt_sytem.services;

import com.example.library_mgmt_sytem.dto.AuthorDTO;
import com.example.library_mgmt_sytem.dto.AuthorSaveDTO;
import com.example.library_mgmt_sytem.dto.AuthorUpdateDTO;
import com.example.library_mgmt_sytem.entities.Author;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
 public interface AuthorService {
     String addAuthor(AuthorSaveDTO authorSaveDTO);

    List getAuthors();

    String update(AuthorUpdateDTO authorupdateDTO);

    Author findUserById(Integer id);

    void deleteAuthor(AuthorDTO authorDTO);


}
