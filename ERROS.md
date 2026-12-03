# A Base dos Autobots: os 7 erros que encontrei

## Erro 1: O programa tentava ler um Autobot que não existe
Onde: `GerenciadorAutobots`, método `calcularEnergonTotal()`
Boa prática violada: Cuidar dos limites de um laço
Correção: Com 3 Autobots, a contagem vai de 0 a 2, mas o programa ia até 3 e quebrava. Troquei por um laço que passa por cada Autobot da lista, sem precisar contar posições.

## Erro 2: Dois nomes iguais eram vistos como diferentes
Onde: `GerenciadorAutobots`, método `buscar()`
Boa prática violada: Comparar texto sempre com `.equals()`
Correção: O `==` confere se é o mesmo objeto, e não se as letras são iguais. Só funcionava por sorte. Troquei por `.equals()` e testei com um nome digitado de outra forma: agora acha.

## Erro 3: O erro acontecia e ninguém ficava sabendo
Onde: `GerenciadorAutobots`, método `reparar()`
Boa prática violada: Nunca deixar um `catch` vazio
Correção: Se o Energon estivesse negativo, o reparo falhava em silêncio. Tirei o `catch` vazio e agora o programa avisa claramente o que deu errado, dizendo qual Autobot tem o problema.

## Erro 4: Qualquer um podia mexer no Energon de um Autobot
Onde: `Autobot`, todos os campos
Boa prática violada: Encapsulamento (campos sempre `private`)
Correção: Os dados estavam abertos para qualquer parte do programa alterar. Fechei os campos e deixei só portas controladas: ler os dados e adicionar Energon.

## Erro 5: Números soltos sem explicação
Onde: `GerenciadorAutobots`, métodos `classificar()` (500 e 200) e `reparar()` (100)
Boa prática violada: Usar constantes em vez de números mágicos
Correção: Ninguém sabia o que 500, 200 e 100 significavam. Dei um nome a cada um (limite de elite, limite de padrão, Energon recuperado no reparo). Se a regra mudar, é só alterar em um lugar.

## Erro 6: Nomes que não dizem nada
Onde: `Autobot` (`n`, `e`) e `GerenciadorAutobots` (`a`, `ex`, `lista`)
Boa prática violada: Nomes claros
Correção: Troquei por nomes que se explicam sozinhos: `nome`, `energon`, `autobot` e `autobots`.

## Erro 7: Documentação que não ajudava ninguém
Onde: Todas as classes e métodos públicos
Boa prática violada: Documentar o porquê, e não só o quê
Correção: Os comentários eram genéricos ou nem existiam. Reescrevi explicando as decisões: por que os dados são fechados, por que a busca compara o texto de um jeito específico, por que o reparo avisa quando algo está errado, e para que serve cada classificação.

---

## Resultado final

```
Energon total: 1350.0
Encontrado: Bumblebee
Energon do Ratchet: 280.0
Classificacao: PADRAO
```
