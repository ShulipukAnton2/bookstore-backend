package ua.viti.catalog.equipment;

import java.util.List;
import org.springframework.data.domain.Page;

public record PageDto<T>(List<T> content, int page, int size, long totalElements, int totalPages) {
    static PageDto<EquipmentCardDto> from(Page<Equipment> result) {
        return new PageDto<>(result.getContent().stream().map(EquipmentCardDto::from).toList(),
                result.getNumber(), result.getSize(), result.getTotalElements(), result.getTotalPages());
    }
}
