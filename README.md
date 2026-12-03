# Tabela Hash com Encadeamento (Java)

Trabalho de **Estruturas de Dados 2** — Unipê — Prof. Ed

## Autor
- Luiz Felipe Lorhans Lacerda Pereira

## Vídeo
- 

## Sobre o tema
Uma **tabela hash** guarda pares `chave -> valor` e permite inserir, buscar e remover em tempo **O(1) em média**. Uma *função hash* transforma a chave em um número, que é o índice do "balde" onde o item fica. Quando duas chaves caem no mesmo balde (**colisão**), usamos **encadeamento**: cada balde guarda uma lista encadeada. Se a tabela lota (fator de carga > 0,75), ela dobra de tamanho e reorganiza tudo (**rehash**).

| Operação | Caso médio | Pior caso |
|----------|-----------|-----------|
| Inserir  | O(1)      | O(n)      |
| Buscar   | O(1)      | O(n)      |
| Remover  | O(1)      | O(n)      |

## Arquivos
- `TabelaHash.java` — implementação da tabela hash (classe `TabelaHash` e classe interna `No`)
- `Demo.java` — demonstração em cenas (hash, colisão, busca, remoção, rehash e comparativo de velocidade)

## Como compilar e executar
Requisito: JDK 8 ou superior (sem bibliotecas externas).

```bash
git clone https://github.com/Lorhans/tabela-hash-ed2.git
cd tabela-hash-ed2
javac TabelaHash.java Demo.java
java Demo
```

Aperte **ENTER** para avançar entre as cenas.
