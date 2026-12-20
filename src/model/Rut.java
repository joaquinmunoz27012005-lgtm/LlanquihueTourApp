package model;

import utils.RutInvalidoException;

public class Rut {
    private String valor;

    public Rut(String valor) throws RutInvalidoException {
        setValor(valor);
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) throws RutInvalidoException {
        if (valor == null || !valor.trim().matches("\\d{7,8}-[\\dkK]")) {
            throw new RutInvalidoException("RUT invalido: " + valor);
        }
        this.valor = valor.trim().toUpperCase();
    }

    @Override
    public String toString() {
        return valor;
    }
}