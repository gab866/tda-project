package br.edu.ifsul.cstsi.tda_gabriel_project.infra.exception;

public class ValidacaoEmailAindaNaoConfirmadoException extends RuntimeException {
    public ValidacaoEmailAindaNaoConfirmadoException(String message) {
        super(message);
    }
}
