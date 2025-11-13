package blip.io.refactoring.controller;

import blip.io.refactoring.model.BlipDivisionDto;
import blip.io.refactoring.services.DivisionService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/division")
public class DivisionController {

    private final DivisionService divisionService;

    public DivisionController(DivisionService divisionService) {
        this.divisionService = divisionService;
    }

    @GetMapping("/{divisionId}")
    public BlipDivisionDto getDivision(@PathVariable Long divisionId) {
        return divisionService.getDivisionDataById(divisionId);
    }
}
