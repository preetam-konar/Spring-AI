package com.konar.spring.ai.service;

import com.konar.spring.ai.entity.Tut;

import java.util.List;

public interface ChatService {

    String chat(String query);

    List<Tut> chatCustomEntity(String q);

}
