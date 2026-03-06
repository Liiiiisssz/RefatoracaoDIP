package br.com.senai.centroweg.service;

public class ServicoEmail implements Comunicador {
    @Override
    public void enviar(String mensagem) {
        System.out.println("Enviando E-mail SMTP: " + mensagem);
    }
}
