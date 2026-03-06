package br.com.senai.centroweg;

import br.com.senai.centroweg.security.RecuperadorDeSenha;
import br.com.senai.centroweg.service.ServicoEmail;
import br.com.senai.centroweg.service.ServicoSMS;

public class Main {
    public static void main(String[] args) {
        ServicoEmail servicoEmail = new ServicoEmail();
        ServicoSMS servicoSMS = new ServicoSMS();

        RecuperadorDeSenha recuperadorDeSenhaEmail = new RecuperadorDeSenha(servicoEmail);
        RecuperadorDeSenha recuperadorDeSenhaSMS = new RecuperadorDeSenha(servicoSMS);

        recuperadorDeSenhaEmail.recuperar();
        recuperadorDeSenhaSMS.recuperar();
    }
}