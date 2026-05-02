# Padrão de Projeto Strategy

Projeto desenvolvido para a disciplina de **Arquitetura e Projeto de Software**.

Este projeto demonstra a implementação do padrão comportamental **Strategy**, que tem como objetivo definir uma família de algoritmos, encapsulá-los em classes separadas e torná-los intercambiáveis, permitindo que o algoritmo varie independentemente dos clientes que o utilizam.

O padrão foi aplicado para calcular o **frete** de um pedido. Em vez de condicionar o cálculo com estruturas `if/else`, cada estratégia de entrega é encapsulada em sua própria classe, podendo ser trocada em tempo de execução.

## Diagrama de Classes:

<img width="1546" height="1099" alt="Image" src="https://github.com/user-attachments/assets/2d2083b0-9154-40e1-8178-b0c957447823" />

## Estrutura

| Classe | Papel |
|---|---|
| `IFrete` | Interface da estratégia |
| `FreteSedex` | Estratégia concreta — cálculo via Sedex |
| `FretePAC` | Estratégia concreta — cálculo via PAC |
| `FreteMotoboy` | Estratégia concreta — cálculo via Motoboy |
| `Pedido` | Contexto que utiliza a estratégia de frete |

## Funcionamento

A classe `Pedido` recebe o peso do produto no construtor e delega o cálculo do frete à estratégia definida via `setFrete()`. Cada implementação de `IFrete` possui sua própria fórmula:

- **Sedex**: `peso × 8,00`
- **PAC**: `peso × 4,00`
- **Motoboy**: `peso × 6,00 + 5,00`

A estratégia pode ser trocada em tempo de execução sem nenhuma alteração no `Pedido`, permitindo combinar livremente pedidos e modalidades de entrega.

## Vantagens

- Elimina estruturas condicionais para seleção de algoritmos
- Permite trocar o algoritmo em tempo de execução
- Facilita a adição de novas estratégias de frete sem modificar o código existente
- Promove o princípio da responsabilidade única
- Segue o princípio Aberto/Fechado (Open/Closed Principle)

## Como executar

Abrir o projeto no IntelliJ como um projeto Maven e executar os testes localizados em:

- `PedidoTest`
