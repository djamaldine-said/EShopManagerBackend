package fr.djamaldinesaid.SpringStarterProject.Services;

import fr.djamaldinesaid.SpringStarterProject.Enties.Article;
import fr.djamaldinesaid.SpringStarterProject.Exceptions.ArticleNotFoundException;
import fr.djamaldinesaid.SpringStarterProject.Repository.ArticleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArticleService {
    @Autowired
    private ArticleRepository articleRepository;

    public List<Article> findAll(){
        return articleRepository.findAll();
    }

    public Article findById(Long id){
        return articleRepository.findById(id).orElseThrow(() -> new ArticleNotFoundException("Article not found with id : " + id + ""));
    }



}
