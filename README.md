# Sistema de Monitoramento de Pontos de Coleta de Agua

Projeto em Java com Spring Boot para cadastrar, consultar, atualizar e remover pontos de coleta de qualidade da agua em modo texto.

O sistema salva os dados em banco H2 local, permitindo que os registros continuem disponiveis depois que o programa e fechado.

## Funcionalidades

- Cadastrar pontos de coleta.
- Listar pontos cadastrados.
- Atualizar dados de um ponto existente.
- Remover pontos cadastrados incorretamente ou obsoletos.
- Persistir os dados em banco H2 local.

## Tecnologias

- Java 25
- Spring Boot
- Spring Data JPA
- H2 Database
- Lombok
- Maven

## Como Executar

Com Maven instalado:

```bash
mvn spring-boot:run
```

No Windows, usando o Maven Wrapper:

```bash
mvnw.cmd spring-boot:run
```

No Linux/macOS, usando o Maven Wrapper:

```bash
./mvnw spring-boot:run
```

Ao iniciar, o sistema exibe o menu:

```text
1. Cadastrar Ponto de Coleta
2. Listar Pontos de Coleta
3. Atualizar Ponto de Coleta
4. Deletar Ponto de Coleta
5. Sair
```

## Como Compilar

Caso queira gerar o arquivo `.jar`:

```bash
mvn clean package
```

Depois execute:

```bash
java -jar target/monitoramento-agua-0.0.1-SNAPSHOT.jar
```

O uso do `.jar` e opcional. Para desenvolvimento e testes, `mvn spring-boot:run` e suficiente.

## Exemplos de Uso

### Criar Registro

Escolha a opcao `1` e informe os dados solicitados:

```text
Tipo do Ponto de Coleta: NASCENTE
Latitude: 2.5
Longitude: -60.5
SRID: 4326
Altitude: 320
Data da Coleta: 01/06/2026
Responsavel pela Coleta: Maria Souza
pH: 7.2
Temperatura: 18.5
Turbidez: 0.8
Presenca de Residuos: Nao observada
Condicoes do Entorno: Vegetacao preservada
Observacoes: Coleta realizada sem intercorrencias
```

### Listar Registros

Escolha a opcao `2` para visualizar todos os pontos cadastrados.

### Atualizar Registro

Escolha a opcao `3`, selecione o ponto pelo numero exibido na lista e escolha o campo que deseja alterar.

### Remover Registro

Escolha a opcao `4`, selecione o ponto pelo numero exibido na lista e confirme a exclusao.

## Dados do Ponto de Coleta

Cada ponto cadastrado possui:

- ID gerado automaticamente.
- Tipo do ponto: `NASCENTE`, `VEREDA`, `CORREGO`, `LAGORASO`, `OLHODAGUA` ou `OUTRO`.
- Latitude.
- Longitude.
- SRID.
- Altitude opcional.
- Data da coleta.
- Responsavel pela coleta.
- pH.
- Turbidez.
- Temperatura da agua.
- Presenca de residuos.
- Condicoes do entorno.
- Observacoes adicionais.

## Persistencia

Os dados sao armazenados em um banco H2 baseado em arquivo:

```text
./data/monitoramento_agua.mv.db
```

A configuracao fica em:

```text
src/main/resources/application.properties
```

## Estrutura do Projeto

```text
src/main/java/com/monitoramento_agua/
├── MonitoramentoAguaApplication.java
├── App/
│   ├── MonitoramentoRunner.java
│   └── menuConsole.java
├── model/
│   ├── PontoColeta.java
│   └── TipoPonto.java
├── repository/
│   └── PontoColetaRepository.java
└── service/
    └── PontoColetaService.java
```

## Observacao

O cadastro de equipes de monitoramento aparece no enunciado como desafio extra opcional. Esta versao implementa o CRUD principal de pontos de coleta.
