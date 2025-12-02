package com.example.demo.dto.request;

import lombok.*;
import lombok.experimental.FieldDefaults;

import javax.swing.*;
import java.util.logging.Level;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AuthenticationRequest {
    String username;
    String password;
}
