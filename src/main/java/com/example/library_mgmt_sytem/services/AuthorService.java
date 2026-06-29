package com.example.library_mgmt_sytem.services;

import com.example.library_mgmt_sytem.dto.AuthorSaveDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
 public interface AuthorService {
     String addAuthor(AuthorSaveDTO authorSaveDTO);

    List getAuthors();
}
