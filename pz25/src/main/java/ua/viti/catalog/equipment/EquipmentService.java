package ua.viti.catalog.equipment;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class EquipmentService {
    private final EquipmentRepository repository;

    public EquipmentService(EquipmentRepository repository) { this.repository = repository; }

    public PageDto<EquipmentCardDto> page(String category, Pageable pageable) {
        Page<Equipment> result = category == null || category.isBlank()
                ? repository.findAll(pageable)
                : repository.findByCategoryIgnoreCase(category, pageable);
        return PageDto.from(result);
    }

    public List<EquipmentCardDto> search(String query) {
        if (query == null || query.isBlank()) return List.of();
        return repository.searchFullText(query).stream().map(EquipmentCardDto::from).toList();
    }
}
