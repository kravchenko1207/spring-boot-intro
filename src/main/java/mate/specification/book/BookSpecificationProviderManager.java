package mate.specification.book;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import mate.model.Book;
import mate.specification.SpecificationProvider;
import org.springframework.stereotype.Component;

@Component
public class BookSpecificationProviderManager {
    private final Map<String, SpecificationProvider<Book>> specificationProviders;

    public BookSpecificationProviderManager(List<SpecificationProvider<Book>> providers) {

        this.specificationProviders = providers.stream()
                .collect(Collectors.toMap(
                        SpecificationProvider::getKey,
                        Function.identity()
                ));
    }

    public SpecificationProvider<Book> getSpecificationProvider(String key) {
        SpecificationProvider<Book> specificationProvider = this.specificationProviders.get(key);
        if (specificationProvider == null) {
            throw new IllegalArgumentException(String.format(
                    "No specification provider for key '%s'", key));
        }
        return specificationProvider;
    }
}
