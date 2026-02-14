package com.employee.config;

import com.employee.exception.CustomException;
import com.employee.exception.ErrorResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import feign.Response;
import feign.codec.ErrorDecoder;

import java.io.InputStream;

public class CustomErrorDecoder implements ErrorDecoder {

    @Override
    public Exception decode(String methodKey, Response response){
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.findAndRegisterModules();

        try(InputStream is = response.body().asInputStream() ){
//            System.out.println("step1");
            String json = new String(is.readAllBytes());
//            System.out.println("Response JSON: " + json);
            ErrorResponse errorResponse = objectMapper.readValue(json, ErrorResponse.class);
//            System.out.println("step2");
            return new CustomException(errorResponse.getMessage(), errorResponse.getStatus());
        }catch (Exception e){
//            System.out.println("Error: " + e.getMessage());
//            e.printStackTrace();
            return new CustomException("INTERNAL_SERVER_ERROR");
        }
    }

}