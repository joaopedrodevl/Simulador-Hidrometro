package br.com.hidrometro.config;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

import br.com.hidrometro.dto.ConfiguracaoDTO;

public class Configuracao {

    private final ObjectMapper objectMapper;
    private ConfiguracaoDTO configuracaoDTO;

    public Configuracao(ObjectMapper objectMapper, ConfiguracaoDTO config) {
        this.objectMapper = objectMapper;
        this.configuracaoDTO = config;
    }

    public Configuracao(ObjectMapper objectMapper) throws IOException {
        this.objectMapper = objectMapper;
        this.carregaArquivo();
    }

    private void carregaArquivo() throws IOException {
        String ARQUIVO = "config.json";

        this.configuracaoDTO = this.objectMapper.readValue(new File(ARQUIVO), ConfiguracaoDTO.class);
        System.out.println("Arquivo: " + ARQUIVO + " carregado com sucesso!");
    }

    public ConfiguracaoDTO getConfiguracaoDTO() {
        return configuracaoDTO;
    }
}
