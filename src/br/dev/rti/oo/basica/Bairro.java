package br.dev.rti.oo.basica;

import java.util.List;

public class Bairro {

    public String nome;
    public List<Rua> ruas;

    @Override
    public String toString() {
        return nome;
    }
}
