

```markdown
# Desafio Itaú - API de Transações e Estatísticas

Este projeto é uma implementação e estudo prático baseado no desafio técnico original disponível em [rafaellins-itau/desafio-itau-vaga-99-junior](https://github.com/rafaellins-itau/desafio-itau-vaga-99-junior). A API tem como objetivo o processamento de transações financeiras e a disponibilização de estatísticas em tempo real, operando estritamente em memória com alta performance e consistência thread-safe.

🚀 Objetivo
O sistema permite o recebimento de transações financeiras com validações rigorosas e expõe estatísticas calculadas nos últimos 60 segundos, como soma, média, valores mínimo/máximo e contagem total.

🛠️ Tecnologias Utilizadas
- **Java 21**: Utilização de Records e novas funcionalidades da linguagem.
- **Spring Boot 3**: Framework base para construção da API REST.
- **Maven**: Gerenciador de dependências e build.
- **Estruturas de Dados Concorrentes**: Uso de `CopyOnWriteArrayList` para garantir a integridade dos dados em um ambiente multi-thread.

🏛️ Arquitetura e Decisões de Design
- **Service Layer**: Toda a lógica de negócio e validações (como a verificação de data retroativa e valores positivos) está centralizada na camada de serviço.
- **Persistência em Memória**: Os dados são armazenados em uma `CopyOnWriteArrayList` no Repository, garantindo operações thread-safe.
- **Estatísticas**: Calculadas sob demanda para os últimos 60 segundos utilizando `DoubleSummaryStatistics` para eficiência.
- **Tratamento de Erros**: Validações robustas para prevenir `NullPointerException` e garantir que apenas dados válidos sejam processados.

🛣️ Endpoints da API

| Método | Endpoint | Comportamento | Status HTTP |
| :--- | :--- | :--- | :--- |
| **POST** | `/transacao` | Recebe uma transação e valida os campos. | `201 Created` / `422 Unprocessable Entity` |
| **GET** | `/estatistica` | Retorna as estatísticas dos últimos 60 segundos. | `200 OK` |
| **DELETE** | `/transacao` | Limpa todas as transações armazenadas em memória. | `200 OK` |

📈 Detalhes das Estatísticas (GET /estatistica)
O endpoint de estatísticas retorna um JSON contendo:
- `count`: Quantidade total de transações nos últimos 60 segundos.
- `sum`: Soma total dos valores.
- `avg`: Média dos valores.
- `min`: Menor valor encontrado.
- `max`: Maior valor encontrado.

🗺️ Próximos Passos / Roadmap
- [ ] **Testes Unitários e de Integração**: Implementação de cobertura abrangente com JUnit 5.
- [ ] **Segurança**: Adição de camadas de autenticação se necessário.
- [ ] **Observabilidade**: Integração com Spring Boot Actuator.

📖 Referências
- Desafio proposto originalmente em: [rafaellins-itau/desafio-itau-vaga-99-junior](https://github.com/rafaellins-itau/desafio-itau-vaga-99-junior)

---
O projeto foi desenvolvido estritamente para fins de estudo, prática de concorrência/memória em Java 21 e desafio pessoal.

```
