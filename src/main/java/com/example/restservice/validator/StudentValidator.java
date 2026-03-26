package com.example.restservice.validator;

import com.example.restservice.beans.Student;
import com.example.restservice.exception.ValidationException;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class StudentValidator {
    public void postValidate(Student student){
        if (student.getId() == null || student.getId().isEmpty()){
            throw new ValidationException("Student id is empty");
        }
        if (student.getFirstName() == null || student.getFirstName().isEmpty()){
            throw new ValidationException("First name is empty");
        }
        if (student.getLastName() == null || student.getLastName().isEmpty()){
            throw new ValidationException("Last name is empty");
        }
    }
    public void getValidate(String acceptHeader){
        if (acceptHeader == null || acceptHeader.isEmpty()){
            throw new ValidationException("Accept header is empty");
        }

        List<MediaType> mediaTypes = MediaType.parseMediaTypes(acceptHeader);
        boolean supported = false;

        for (MediaType mediaType : mediaTypes) {
            if (mediaType.isCompatibleWith(MediaType.APPLICATION_JSON) ||
                    mediaType.isCompatibleWith(MediaType.TEXT_PLAIN)) {
                supported = true;
                break;
            }
        }

        if (!supported) {
            throw new ValidationException("Accept header not supported");
        }
    }
}
