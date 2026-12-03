package com.cybertron.autobot;

import java.util.ArrayList;
import java.util.List;

/**
 * Gerencia os Autobots da base: cadastro, busca, reparo e classificação.
 */
public class GerenciadorAutobots {

    /** Acima deste Energon o Autobot é considerado ELITE. */
    private static final double LIMITE_ENERGON_ELITE = 500.0;

    /** Acima deste Energon (e até o limite ELITE) o Autobot é PADRAO. */
    private static final double LIMITE_ENERGON_PADRAO = 200.0;

    /** Energon devolvido ao Autobot em cada reparo. */
    private static final double ENERGON_RECUPERADO_NO_REPARO = 100.0;

    private final List<Autobot> autobots = new ArrayList<>();

    /**
     * Cadastra um Autobot na base.
     *
     * @param autobot Autobot a ser cadastrado
     */
    public void adicionar(Autobot autobot) {
        autobots.add(autobot);
    }

    /**
     * Soma o Energon de todos os Autobots cadastrados, para saber se a base
     * tem reserva suficiente para operar.
     *
     * @return Energon total da base; 0 se não houver Autobots
     */
    public double calcularEnergonTotal() {
        double total = 0;
        for (Autobot autobot : autobots) {
            total += autobot.getEnergon();
        }
        return total;
    }

    /**
     * Procura um Autobot pelo nome.
     *
     * <p>A comparação usa {@code equals} porque {@code ==} compara referências
     * de objeto, não o conteúdo do texto: um nome vindo de digitação ou de
     * arquivo seria considerado diferente mesmo com as mesmas letras.</p>
     *
     * @param nome nome a procurar
     * @return o Autobot encontrado, ou {@code null} se não existir
     */
    public Autobot buscar(String nome) {
        for (Autobot autobot : autobots) {
            if (autobot.getNome().equals(nome)) {
                return autobot;
            }
        }
        return null;
    }

    /**
     * Repara o Autobot devolvendo uma quantidade fixa de Energon.
     *
     * <p>Um Autobot com Energon negativo indica dado corrompido, e reparar
     * em cima disso esconderia o problema. Por isso a exceção é lançada ao
     * chamador, que decide o que fazer, em vez de ser silenciada aqui.</p>
     *
     * @param autobot Autobot a ser reparado
     * @throws IllegalArgumentException se o Energon do Autobot for negativo
     */
    public void reparar(Autobot autobot) {
        if (autobot.getEnergon() < 0) {
            throw new IllegalArgumentException(
                    "Energon negativo para o Autobot " + autobot.getNome());
        }
        autobot.adicionarEnergon(ENERGON_RECUPERADO_NO_REPARO);
    }

    /**
     * Classifica o Autobot pelo Energon atual, para decidir quais entram em
     * missão (ELITE e PADRAO) e quais ficam de reserva.
     *
     * @param autobot Autobot a classificar
     * @return "ELITE", "PADRAO" ou "RESERVA"
     */
    public String classificar(Autobot autobot) {
        double energon = autobot.getEnergon();
        if (energon > LIMITE_ENERGON_ELITE) {
            return "ELITE";
        } else if (energon > LIMITE_ENERGON_PADRAO) {
            return "PADRAO";
        } else {
            return "RESERVA";
        }
    }
}
