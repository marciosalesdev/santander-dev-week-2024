package com.marciosalesdev.sdw24.domain.models;

public record Champions(
        Long id,
        String name,
        String role,
        String lore,
        String imageUrl
) {
    public String genereteContextQuestion(String question) {
        return """
        Pergunta: %s
        Nome do Campeão: %s
        Função: %s
        lora (Historia): %s          
                """.formatted(question,this.name,this.role,this.lore);
    }
}
