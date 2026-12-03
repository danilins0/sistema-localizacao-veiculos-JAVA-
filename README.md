# Sistema de Localização de Veículos

Aplicação desktop em Java para localizar e controlar veículos em uma empresa. O sistema permite cadastrar usuários e veículos, atribuir responsáveis e buscar veículos por placa, com telas e ações diferentes para motoristas e gerentes.

> Projeto em desenvolvimento.

## Funcionalidades

- Login de usuários por matrícula e senha
- Cadastro e exclusão de usuários
- Separação de perfis entre gerente e motorista
- Cadastro e exclusão de veículos
- Consulta e busca de veículos por placa
- Associação de um motorista a um veículo
- Liberação de veículos por motoristas ou gerentes
- Identificação da doca e do responsável pelo veículo

## Tecnologias

- Java 21
- Swing e NetBeans GUI Builder
- Apache Ant
- MySQL
- MySQL Connector/J
- Git e GitHub

## Estrutura do projeto

```text
ProjetoDemandasVeiculo/
├── src/
│   ├── Main.java              # Ponto de entrada da aplicação
│   ├── dao/                   # Acesso a usuários e veículos
│   ├── database/              # Configuração da conexão JDBC
│   ├── model/                 # Classes Usuario e Veiculo
│   └── view/                  # Telas Swing da aplicação
├── lib/                       # Dependência MySQL Connector/J
├── dist/                      # JAR distribuível gerado
├── nbproject/                 # Configuração do projeto NetBeans
├── build.xml                  # Build Apache Ant
└── manifest.mf
```

## Pré-requisitos

- JDK 21
- Apache NetBeans ou outra IDE compatível
- Apache Ant
- MySQL Server

## Configuração do banco de dados

O projeto espera um banco MySQL chamado `demandas_veiculos` no endereço `localhost:3306`.

Crie no MySQL as tabelas necessárias:

```sql
CREATE DATABASE demandas_veiculos;
USE demandas_veiculos;

CREATE TABLE usuarios (
    matricula INT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    cargo VARCHAR(50) NOT NOT,
    senha VARCHAR(255) DEFAULT '',
    primeiro_acesso BOOLEAN DEFAULT TRUE
);

CREATE TABLE veiculos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    placa VARCHAR(20) NOT NULL UNIQUE,
    doca VARCHAR(100) NOT NULL,
    responsavel INT NULL,
    FOREIGN KEY (responsavel) REFERENCES usuarios(matricula)
);
```

Ajuste a conexão em `ProjetoDemandasVeiculo/src/database/conexao.java`:

```java
jdbc:mysql://localhost:3306/demandas_veiculos
```

Informe o usuário e a senha configurados no MySQL. Não utilize credenciais reais no código de produção.

## Como executar

### NetBeans

1. Abra o NetBeans.
2. Selecione **File > Open Project**.
3. Abra a pasta `ProjetoDemandasVeiculo`.
4. Confirme que o JDK configurado é o 21.
5. Execute o projeto com **Run**.

O ponto de entrada é `Main.java`, que abre `TelaLogin`.

### Linha de comando

Dentro da pasta do projeto:

```bash
cd ProjetoDemandasVeiculo
ant clean jar
java -cp "dist/ProjetoDemandasVeiculo.jar:dist/lib/mysql-connector-j-26.7.0.jar" Main
```

No Windows, use ponto e vírgula no classpath:

```bat
cd ProjetoDemandasVeiculo
ant clean jar
java -cp "dist\ProjetoDemandasVeiculo.jar;dist\lib\mysql-connector-j-26.7.0.jar" Main
```

Também é possível executar o JAR já distribuído:

```bash
java -jar ProjetoDemandasVeiculo/dist/ProjetoDemandasVeiculo.jar
```

## Uso

- **Primeiro acesso:** cadastre um usuário e faça login com qualquer senha. Essa senha será registrada no banco.
- **Gerente:** pode cadastrar e excluir usuários e veículos e liberar veículos.
- **Motorista:** pode localizar veículos, responsabilizar-se por um veículo disponível e liberar apenas veículos sob sua responsabilidade.

## Autor

Daniel Schumacher
