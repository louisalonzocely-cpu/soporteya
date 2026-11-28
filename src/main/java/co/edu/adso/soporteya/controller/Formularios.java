package co.edu.adso.soporteya.controller;

import org.springframework.validation.BindingResult;

import co.edu.adso.soporteya.service.NegocioException;

final class Formularios {
    private Formularios() {}

    static void rechazar(BindingResult resultado, NegocioException e) {
        if (e.getCampo() != null) {
            resultado.rejectValue(e.getCampo(), "negocio", e.getMessage());
        } else {
            resultado.reject("negocio", e.getMessage());
        }
    }
}
