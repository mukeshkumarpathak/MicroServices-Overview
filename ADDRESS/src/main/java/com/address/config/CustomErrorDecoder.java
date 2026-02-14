package com.address.config;

import com.address.exception.BadRequestException;
import com.address.exception.CustomException;
import com.address.exception.ErrorResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import feign.Response;
import feign.RetryableException;
import feign.codec.ErrorDecoder;
import org.springframework.http.HttpStatus;

import java.io.IOException;
import java.io.InputStream;

public class CustomErrorDecoder implements ErrorDecoder {

    private final ErrorDecoder defaultErrorDecoder = new Default();

    @Override
    public Exception decode(String methodKey, Response response){
        System.out.println("CustomErrorDecoder called with status: " + response.status());
        int status = response.status();
        if(status == 503 || status == 500){
            System.out.println("Returning BadRequestException for service down");
            return new BadRequestException("Employee Service is Down, Please Try Again Later", HttpStatus.SERVICE_UNAVAILABLE);
        }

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
    
    public Exception handleRetryableException(RetryableException e) {
        System.out.println("RetryableException caught: " + e.getMessage());
        return new BadRequestException("Employee Service is Down, Please Try Again Later", HttpStatus.SERVICE_UNAVAILABLE);
    }

}