package br.com.dcl.screenmatchapp.service;

public interface IConverteDados {
    <T> T  obterDados(String json, Class<T> classe);
}
