package ua.viti.catalog.equipment;

import java.util.List;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/equipment")
public class EquipmentController {
    private final EquipmentService service;

    public EquipmentController(EquipmentService service) { this.service = service; }

    @GetMapping("/search")
    public List<EquipmentCardDto> search(@RequestParam("q") String query) { return service.search(query); }

    @GetMapping("/page")
    public PageDto<EquipmentCardDto> page(@RequestParam(required = false) String category, Pageable pageable) {
        return service.page(category, pageable);
    }
}
