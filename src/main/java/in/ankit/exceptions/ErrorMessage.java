package in.ankit.exceptions;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class ErrorMessage {

    private Date timestamp;
    private int statusCode;
    private String message;
    private String description;
}
