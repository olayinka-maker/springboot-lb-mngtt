package com.example.library_mgmt_sytem.controller;


import com.example.library_mgmt_sytem.dto.AuthorDTO;
import com.example.library_mgmt_sytem.dto.AuthorSaveDTO;
import com.example.library_mgmt_sytem.dto.AuthorUpdateDTO;
import com.example.library_mgmt_sytem.entities.Author;
import com.example.library_mgmt_sytem.services.AuthorService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@AllArgsConstructor
@CrossOrigin
@RestController
@RequestMapping("api/v1/author")
public class AuthorController {

    private final AuthorService authorService;

    @PostMapping("/save")
    public String saveAuthor(@RequestBody  AuthorSaveDTO authorSaveDTO) {

        String authorName = authorService.addAuthor(authorSaveDTO);

        return "Added Successfully";

    }

    @GetMapping("/get-author")
    public List<AuthorDTO> getAllAuthor( ) {

       List authors = authorService.getAuthors();

        return authors;

    }


    @PutMapping("/updateauthor")
    public String updateAuthor(@RequestBody AuthorUpdateDTO authorUpdateDTO) {

        return authorService.update(authorUpdateDTO);

    }

    @DeleteMapping("/delete-author")
    public void deleteAuthor(@RequestBody AuthorDTO authorDTO) {

         authorService.deleteAuthor(authorDTO);

    }

}
