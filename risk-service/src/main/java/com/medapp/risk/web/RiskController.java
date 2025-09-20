package com.medapp.risk.web;

import com.medapp.risk.dto.RiskReportDto;
import com.medapp.risk.service.RiskCalculatorService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * Expose l'API de calcul du risque diabète.
 *
 * Endpoints :
 *  - GET /api/risk/{patientId}  -> calcule et renvoie le rapport de risque pour ce patient
 *  - GET /api/risk?patientId=.. -> même chose (variante avec query param)
 *  - GET /api/risk/ping         -> petit endpoint de santé
.
 */
@RestController
@RequestMapping("/api/risk")
public class RiskController {
	

    private final RiskCalculatorService service;

    public RiskController(RiskCalculatorService service) {
        this.service = service;
    }

    
    
    /** Variante avec paramètre de chemin. */
    @GetMapping("/{patientId}")
    public RiskReportDto getRiskByPath(@PathVariable("patientId") Long patientId) {
        return service.calculateRiskReport(patientId);
    }

    
    /** Variante avec query param. */
    @GetMapping
    public RiskReportDto getRiskByQuery(@RequestParam("patientId") Long patientId) {
        return service.calculateRiskReport(patientId);
    }

    
    /** Healthcheck simple. */
    @GetMapping("/ping")
    public Map<String, String> ping() {
        Map<String, String> m = new HashMap<>();
        m.put("status", "OK");
        return m;
    }

    /* --------- Mapping d'erreurs lisibles côté client --------- */

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, String> handleIllegalArgument(IllegalArgumentException ex) {
        Map<String, String> body = new HashMap<>();
        body.put("error", "NOT_FOUND");
        body.put("message", ex.getMessage());
        return body;
    }

    
    
    @ExceptionHandler(RuntimeException.class)
    @ResponseStatus(HttpStatus.BAD_GATEWAY)
    public Map<String, String> handleRuntime(RuntimeException ex) {
        Map<String, String> body = new HashMap<>();
        body.put("error", "BAD_GATEWAY");
        body.put("message", ex.getMessage());
        return body;
    }
}
