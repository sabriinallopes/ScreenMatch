package br.com.alura.screenmatch.service;

public interface IconvertDados {
    <T> T  obterDados(String json, Class<T> classe);
    }
