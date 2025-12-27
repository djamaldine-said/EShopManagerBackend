package fr.djamaldinesaid.SpringStarterProject.Exceptions;

public class ArticleNotFoundException extends BisnessException {
    public ArticleNotFoundException(String message) {
        super(message);
    }
}
