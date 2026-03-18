package com.programacion4.unidad3ej1.feature.socio.controllers;

import com.programacion4.unidad3ej1.feature.socio.dtos.request.SocioUpdateRequestDto;
import com.programacion4.unidad3ej1.feature.socio.dtos.response.SocioResponseDto;
import com.programacion4.unidad3ej1.feature.socio.services.interfaces.ISocioUpdateService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/socios")
public class SocioPutController {

    private final ISocioUpdateService socioUpdateService;

    public SocioPutController(ISocioUpdateService socioUpdateService) {
        this.socioUpdateService = socioUpdateService;
    }

    @PutMapping(path = "/{id}", produces = "application/json")
    @ResponseStatus(HttpStatus.OK)
    public SocioResponseDto reemplazar(@PathVariable Long id,
                                       @Valid @RequestBody SocioUpdateRequestDto dto) {
        return socioUpdateService.reemplazar(id, dto);
    }
}

