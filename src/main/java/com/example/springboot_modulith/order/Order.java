package com.example.springboot_modulith.order;

import java.util.List;

public record Order(String id, String email, List<String> items) {
}
