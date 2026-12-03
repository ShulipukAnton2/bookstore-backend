package ua.edu.viti.recipeapi;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import ua.edu.viti.recipeapi.domain.Recipe;
import ua.edu.viti.recipeapi.repository.RecipeRepository;

@Component
public class RecipeSeeder implements ApplicationRunner {
    private final RecipeRepository repository;
    public RecipeSeeder(RecipeRepository repository) { this.repository = repository; }

    @Override public void run(ApplicationArguments args) {
        repository.save(new Recipe(null, "Борщ український", "Українська", 90, "Середня", null, 6, "Зварити бульйон, додати овочі та буряк."));
        repository.save(new Recipe(null, "Вареники з картоплею", "Українська", 75, "Середня", null, 4, "Замісити тісто, приготувати начинку та зварити вареники."));
        repository.save(new Recipe(null, "Паста карбонара", "Італійська", 25, "Легка", null, 2, "Зварити пасту та змішати з соусом із яєць і сиру."));
        repository.save(new Recipe(null, "Грецький салат", "Грецька", 15, "Легка", null, 3, "Нарізати овочі, додати фету та оливкову олію."));
        repository.save(new Recipe(null, "Місо-суп", "Японська", 30, "Легка", null, 4, "Приготувати бульйон, розчинити місо та додати тофу."));
    }
}
