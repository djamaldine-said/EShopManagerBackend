package fr.djamaldinesaid.SpringStarterProject.Repository;

import fr.djamaldinesaid.SpringStarterProject.Enties.Article;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ArticleRepository extends JpaRepository<Article, Long> {
}
