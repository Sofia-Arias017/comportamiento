package com.sofia.command;

public class ComandoIngreso implements Comando {

    private Talanquera talanquera;

    public ComandoIngreso(Talanquera talanquera) {
        this.talanquera = talanquera;
    }
    @Override
    public void ejecutar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'ejecutar'");
    }

}
