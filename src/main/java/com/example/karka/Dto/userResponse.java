package com.example.karka.Dto;

import com.example.karka.Entity.Role;

public record userResponse(int id, String name, String email, Role role) {

}
