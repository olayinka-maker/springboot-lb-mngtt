package com.example.library_mgmt_sytem.services.IMPL;

import com.example.library_mgmt_sytem.dto.AuthorDTO;
import com.example.library_mgmt_sytem.dto.AuthorSaveDTO;
import com.example.library_mgmt_sytem.dto.AuthorUpdateDTO;
import com.example.library_mgmt_sytem.entities.Author;
import com.example.library_mgmt_sytem.repo.AuthorRepo;
import com.example.library_mgmt_sytem.services.AuthorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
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
    public List<AuthorDTO> getAuthors() {
        List<Author> author = authorRepo.findAll();
        List<AuthorDTO> authorslist = new ArrayList<>();

        for (Author author1 : author) {
         AuthorDTO authorDTO = new AuthorDTO(
                 author1.getId(),
                author1.getName()
         );
         authorslist.add(authorDTO);
        }
        return  authorslist;
    }

    @Override
    public String update(AuthorUpdateDTO authorUpdateDTO) {

     if(authorRepo.existsById(authorUpdateDTO.getId())) {

         Author author = authorRepo.getById(authorUpdateDTO.getId());
         author.setName(authorUpdateDTO.getName());
         authorRepo.save(author);
         return author.getName();
     }else {
         System.out.println("Author Not Found");
     }
        return null;
    };



    @Override
    public Author findUserById(Integer id) {
        return null;
    }

    @Override
    public void deleteAuthor(AuthorDTO authorDTO) {
        if(authorRepo.existsById(authorDTO.getId())) {
             authorRepo.deleteById(authorDTO.getId());
            System.out.println("Author Deleted");
        }else  {
            System.out.println("Author Not Found");
        }
        }

    ;
};
