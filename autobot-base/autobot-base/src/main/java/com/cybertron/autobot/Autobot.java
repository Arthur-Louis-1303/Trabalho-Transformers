package com.cybertron.autobot;

/**
 * Representa um Autobot da base.
 *
 * <p>Os campos são privados de propósito: o Energon é a "vida útil" do Autobot
 * e várias regras da base (classificação, reparo) dependem dele. Se qualquer
 * classe pudesse alterá-lo diretamente, essas regras poderiam ser burladas e
 * ninguém saberia quem mudou o valor. Por isso o acesso passa por métodos.</p>
 */
public class Autobot {

    private final String nome;
    private double energon;
    private final int nivel;

    /**
     * Cria um Autobot com seus dados iniciais.
     *
     * @param nome    nome pelo qual o Autobot é buscado na base
     * @param energon quantidade inicial de Energon
     * @param nivel   nível de patente do Autobot
     */
    public Autobot(String nome, double energon, int nivel) {
        this.nome = nome;
        this.energon = energon;
        this.nivel = nivel;
    }

    /**
     * Retorna o nome usado como chave de busca no {@link GerenciadorAutobots}.
     * Por isso o nome não pode ser alterado depois da criação do Autobot.
     *
     * @return nome do Autobot, nunca alterado após a criação
     */
    public String getNome() {
        return nome;
    }

    /**
     * Retorna o Energon atual. Esse valor muda ao longo do tempo (ex.: após
     * um reparo), então deve ser lido sempre que a classificação for calculada.
     *
     * @return Energon disponível no momento
     */
    public double getEnergon() {
        return energon;
    }

    /**
     * Retorna o nível de patente do Autobot.
     *
     * @return nível do Autobot
     */
    public int getNivel() {
        return nivel;
    }

    /**
     * Soma Energon ao Autobot. É o único caminho para aumentar o Energon,
     * para que a alteração fique concentrada em um ponto fácil de auditar.
     *
     * @param quantidade Energon a adicionar
     */
    public void adicionarEnergon(double quantidade) {
        this.energon += quantidade;
    }
}
