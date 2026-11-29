# SistemaHotel - API REST

Projeto Maven com Spring Boot para a parte prática do trabalho do 4º bimestre.
Ele reutiliza as entidades do projeto `SistemaHotel` desenvolvido em sala: `Hotel`, `Quarto`, `Tipo`, `Disponibilidade`, `Hospede` e `Reserva`.
Os endpoints deste trabalho usam `Quarto`; a classe `Hotel` mantém a lista e o método de filtro já usado em sala. Os quartos voltam aos dados iniciais quando a aplicação é encerrada.

## Abrir no Eclipse

1. No Eclipse, escolha **File > Import > Maven > Existing Maven Projects**.
2. Selecione a pasta `hotel-api`.
3. Execute `HotelApiApplication` como **Java Application** ou use `mvn spring-boot:run` no terminal da pasta do projeto.

A API inicia em `http://localhost:8080`.

## Endpoints

| Método | URL | Descrição |
| --- | --- | --- |
| GET | `/teste` | Confirma que a API iniciou |
| GET | `/quartos` | Lista todos os quartos |
| GET | `/quartos/{id}` | Busca um quarto pelo id |
| POST | `/quartos` | Cadastra um quarto |
| PUT | `/quartos/{id}` | Atualiza um quarto |
| DELETE | `/quartos/{id}` | Remove um quarto |
| GET | `/quartos/tipo?tipo=DUPLO` | Filtra por tipo |
| GET | `/quartos/disponiveis` | Lista quartos disponíveis |
| GET | `/quartos/consulta?tipo=DUPLO&valorMaximo=300&disponibilidade=DISPONIVEL` | Combina filtros opcionais |
| GET | `/quartos/{id}/preco?dias=5&tipoTarifa=PROMOCIONAL` | Calcula o preço da estadia |

## JSON para POST e PUT

```json
{
  "numero": 301,
  "valorDiaria": 320.0,
  "tipo": "DUPLO",
  "disponibilidade": "DISPONIVEL"
}
```

Valores aceitos para tipo: `SIMPLES`, `DUPLO`, `SUITE`, `COBERTURA` ou `SUPER_PREMIUM`. Para disponibilidade: `DISPONIVEL`, `OCUPADO` ou `MANUTENCAO`. Para preço: `NORMAL` ou `PROMOCIONAL`.

O preço promocional aplica 10% de desconto, enquanto o normal multiplica a diária pelo número de dias.
