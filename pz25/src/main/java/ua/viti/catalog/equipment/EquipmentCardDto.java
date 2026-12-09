package ua.viti.catalog.equipment;

import java.math.BigDecimal;

public record EquipmentCardDto(Long id, String name, String description, String category, BigDecimal price) {
    static EquipmentCardDto from(Equipment equipment) {
        return new EquipmentCardDto(equipment.getId(), equipment.getName(), equipment.getDescription(),
                equipment.getCategory(), equipment.getPrice());
    }
}
