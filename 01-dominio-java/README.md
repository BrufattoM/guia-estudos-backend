# 01 · Domínio Java: votação em memória

## Objetivo

Modelar as regras de uma votação de pautas e executá-las pelo console, sem framework nem banco de dados.

- Criar pautas, com ID gerado pelo sistema
- Votar SIM ou NÃO em uma pauta
- Permitir um único voto por associado em cada pauta
- Apurar o resultado de uma pauta

## Como rodar

Requisitos: JDK 25 e Maven.

```bash
cd 01-dominio-java
mvn compile
java -cp target/classes br.com.brufatto.votacao.Main
```

Os dados ficam apenas em memória e são perdidos ao encerrar o programa.

## Decisões

| Escolha | Por quê |
|---|---|
| Separar em `domain`, `repository`, `service` e `exception` | Cada pacote tem uma responsabilidade; o `Main` cuida da interação |
| `record` para `Pauta` e `Voto` | São dados que não mudam depois de criados |
| `enum` para a opção de voto | Restringe os valores a SIM e NÃO |
| Chave composta (pauta + associado) no `VotoRepository` | Identifica um voto repetido com uma busca direta no `Map` |
| Repositórios recebidos pelo construtor do `VotingService` | O serviço não cria as próprias dependências |
| Exceções próprias para as regras de negócio | O serviço avisa o erro e o `Main` decide como mostrar |
| Validação da entrada em um método único | O programa pergunta de novo em vez de encerrar |

### Limitações conhecidas

- As regras de preenchimento (título em branco, opção de voto) são garantidas só pelo menu, não pelo domínio
- O ID da pauta usa o tamanho do mapa, o que deixaria de funcionar se houvesse exclusão
- Não há testes automatizados (previsto para a etapa 05)

## Aprendi

1. Lançar uma exceção e tratá-la são responsabilidades diferentes: sem `try/catch` em quem chama, o programa encerra.
2. Toda entrada do usuário chega como texto e precisa ser validada: formato primeiro, regra de negócio depois.
3. Separar e estruturar o projeto deixando cada classe com sua responsabilidade.

## Revisar em

- [ ] +1 dia: 03/01/2027
- [ ] +3 dias: 05/01/2027
- [ ] +7 dias: 09/01/2027
