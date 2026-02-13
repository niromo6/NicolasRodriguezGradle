package com.nicolasrodriguez.tema04gradle;

import dev.langchain4j.data.message.*;
import dev.langchain4j.model.openai.OpenAiChatModel;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        var ia1 = OpenAiChatModel.builder()
                .baseUrl("http://localhost:11434/v1")
                .apiKey("dummy")
                .modelName("gemma:2b")
                .build();

        var ia2 = OpenAiChatModel.builder()
                .baseUrl("http://localhost:11434/v1")
                .apiKey("dummy")
                .modelName("llama3.1:8b")
                .build();

        List<ChatMessage> history1 = new ArrayList<>();
        List<ChatMessage> history2 = new ArrayList<>();

        history1.add(SystemMessage.from("Eres un jugador de fútbol profesional muy arrogante y egoísta."));
        history2.add(SystemMessage.from("Eres un jugador de fútbol profesional muy humilde y generoso."));

        String mensajeInicial = "¿Qué es mejor ganar premios individuales o grupales?";

        // Primera IA
        history1.add(UserMessage.from(mensajeInicial));
        AiMessage respuesta1 = ia1.chat(history1).aiMessage();
        history1.add(respuesta1);

        System.out.println("Gemma: " + respuesta1.text());

        // Segunda IA
        history2.add(UserMessage.from(respuesta1.text()));
        AiMessage respuesta2 = ia2.chat(history2).aiMessage();
        history2.add(respuesta2);

        System.out.println("Llama: " + respuesta2.text());

        // Segunda ronda
        history1.add(UserMessage.from(respuesta2.text()));
        respuesta1 = ia1.chat(history1).aiMessage();
        history1.add(respuesta1);

        System.out.println("Gemma: " + respuesta1.text());
    }
}
