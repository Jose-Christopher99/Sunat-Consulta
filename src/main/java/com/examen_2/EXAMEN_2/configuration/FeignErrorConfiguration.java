package com.examen_2.EXAMEN_2.configuration;

import com.examen_2.EXAMEN_2.client.DecoletaErrorDecode;
import feign.codec.ErrorDecoder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tools.jackson.databind.ObjectMapper;

@Configuration
public class FeignErrorConfiguration {
    @Bean
    ErrorDecoder errorDecoder(ObjectMapper objectMapper){
        return new DecoletaErrorDecode(objectMapper);
    }
}
