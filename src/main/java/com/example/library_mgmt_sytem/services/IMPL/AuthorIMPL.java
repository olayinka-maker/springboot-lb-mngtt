package com.example.library_mgmt_sytem.services.IMPL;

import com.example.library_mgmt_sytem.dto.AuthorSaveDTO;
import com.example.library_mgmt_sytem.entities.Author;
import com.example.library_mgmt_sytem.repo.AuthorRepo;
import com.example.library_mgmt_sytem.services.AuthorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class AuthorIMPL implements AuthorService {

    private final AuthorRepo  authorRepo;

    @Override
    public String addAuthor(AuthorSaveDTO authorSaveDTO) {
        Author author = new Author(
                authorSaveDTO.getName()
        );
        authorRepo.save(author);
        return author.getName();

    }

    @Override
    public List getAuthors() {
        return authorRepo.findAll();
    }

    ;
};
