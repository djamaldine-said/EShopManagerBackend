package fr.djamaldinesaid.SpringStarterProject.Controllers;

import fr.djamaldinesaid.SpringStarterProject.Controllers.dto.ArticleResponseModel;
import fr.djamaldinesaid.SpringStarterProject.Enties.Article;
import fr.djamaldinesaid.SpringStarterProject.Repository.ArticleRepository;
import fr.djamaldinesaid.SpringStarterProject.Services.ArticleService;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@Getter
@Setter
public class ArticleRestController {
    @Autowired
    private ArticleRepository articleService;
    @GetMapping("/articles")
    public List<ArticleResponseModel> getArticle() {
        List<Article> articles = articleService.findAll();

        List<ArticleResponseModel> articleResponseModels = new ArrayList<>();
        for (Article article : articles) {
            ArticleResponseModel articleResponseModel = new ArticleResponseModel(article.getId(), article.getLibelle(), article.getDescription(), article.getPoid(), article.getPrix());
            articleResponseModels.add(articleResponseModel);
        }

        return articleResponseModels;
    }

    @GetMapping("/article/{id}")
    public ArticleResponseModel getArticleById(@PathVariable Long id){

        Article article = articleService.findById(id).get();
        return new ArticleResponseModel(article.getId(), article.getLibelle(), article.getDescription(), article.getPoid(), article.getPrix());

    }
}
