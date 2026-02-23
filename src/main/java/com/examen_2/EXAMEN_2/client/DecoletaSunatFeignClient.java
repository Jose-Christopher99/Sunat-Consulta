package com.examen_2.EXAMEN_2.client;

import com.examen_2.EXAMEN_2.dto.SunatRucResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name="SunatClient", url = "${decoleta.base-url}")
public interface DecoletaSunatFeignClient {
    @GetMapping("/v1/sunat/ruc")
    SunatRucResponse consulta(@RequestParam("numero") String numero, @RequestHeader("Authorization") String authorization);
}
