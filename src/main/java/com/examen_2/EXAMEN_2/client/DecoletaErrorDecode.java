package com.examen_2.EXAMEN_2.client;

import com.examen_2.EXAMEN_2.dto.ProviderErrorResponse;
import com.examen_2.EXAMEN_2.exception.RucInvalidException;
import com.examen_2.EXAMEN_2.exception.SunatProviderException;
import feign.Response;
import feign.codec.ErrorDecoder;
import tools.jackson.databind.ObjectMapper;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class DecoletaErrorDecode implements ErrorDecoder {
    private final ObjectMapper objectMapper;
    private final ErrorDecoder defaultDecode= new Default();

    public DecoletaErrorDecode(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public Exception decode(String s, Response response) {
        try{
            if(response.body()!=null){
                try(InputStream is= response.body().asInputStream()){
                    byte[] bytes= is.readAllBytes();
                    String raw= new String(bytes, StandardCharsets.UTF_8);
                    ProviderErrorResponse error= objectMapper.readValue(raw,ProviderErrorResponse.class);
                    if(response.status()==422 && error.message()!=null){
                        if(error.message().toLowerCase().contains("ruc")){
                            return new RucInvalidException(error.message());
                        }
                        return new SunatProviderException(error.message());
                    }
                    if(response.status()==401){
                        return new SunatProviderException("Token invalido o expirado");
                    }
                    if(response.status()>=500){
                        return new SunatProviderException("Proveedor de Sunat ha caido (5xx) "+error.message());
                    }
                    return new SunatProviderException("ERROR PROVEEDOR: "+response.status()+" MENSAJE: "+error.message());
                }
            }
        } catch (Exception ignored) {}
        return defaultDecode.decode(s,response);
    }
}
