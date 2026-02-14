# 📚 Sistema de Gestão de Biblioteca (SGB) - Bibliotech

## 🔍 Descrição do Projeto

Este é um **Sistema de Gestão de Biblioteca** desenvolvido em Java.
O projeto é voltado para o gerenciamento de livros, usuários, empréstimos e devoluções, utilizando **Java Swing** para a interface gráfica e **MySQL** como banco de dados.
Ele foi criado para facilitar o gerenciamento de acervos e controlar o empréstimo de livros aos usuários.

## ⚠️ Aviso sobre dados

Todos os dados utilizados neste projeto, como **CPF, números de telefone, nomes de usuários e registros**, são **inteiramente fictícios** e utilizados **exclusivamente para fins acadêmicos e de demonstração**.

Qualquer semelhança com dados reais é mera coincidência.
Este projeto **não tem como objetivo armazenar, processar ou expor informações de pessoais reais**.

## 💻 Tecnologias Aplicadas

- **Linguagem:** Java
- **Interface Gráfica:** Swing
- **Banco de Dados:** MySQL
- **Gerenciador de Dependências:** Maven
- **Driver JDBC:** MySQL Connector/J 8.0.28

## ⚙️ Funcionalidades do sistema

### 📖 Gestão de livros

- Cadastro de livros com informações completas (título, autor, categoria, ISBN)
- Consulta e busca de livros no acervo

### 👤 Gestão de usuários

- Cadastro de usuários da biblioteca
- Controle de status dos usuários

### 📤 Gestão de empréstimos

- Registro de empréstimos de livros
- Controle de prazos de devolução
- Histórico de empréstimos por usuário
- Processo de devolução de livros

### 🏷️ Funcionalidades complementares

- Cadastro de autores
- Cadastro de categorias
- Interface gráfica amigável com Swing
- Persistência de dados com MySQL

## 📁 Estrutura do projeto

```
SistemaBiblioteca/
├── docs/
│   ├── telas/
    ├── wireframes/                  # Screenshots do protótipo (Figma)
│   ├── Diagrama_de_Classes_UML.png
│   ├── Etapa1_Requisitos.pdf
│   ├── guia_de_estilos.pdf
│   └── paleta_de_cores.pdf
│
├── sql/
│   └── database_script.sql         # Script de criação do banco de dados
│
├── src/
│   ├── main/
│   │   └── java/
│   │       ├── conexao/             # Conexão com o banco de dados
│   │       ├── dao/                 # Data Access Objects (DAO)
│   │       ├── modelo/              # Classes de domínio (Livro, Usuario, Emprestimo)
│   │       ├── views/               # Telas da interface gráfica (Swing)
│   │       └── main/                # Classe principal do sistema
│   │
│   └── test/                        # Testes automatizados (quando aplicável)
│
├── target/                          # Arquivos gerados pelo Maven (build)
├── .gitignore
├── .gitattributes
├── pom.xml                          # Configurações do Maven
└── README.md                        # Documentação do projeto

```

## 🔧 Como executar

### No NetBeans:

1. Abra o NetBeans.
2. Vá em **File > Open Project**.
3. Selecione a pasta do projeto.
4. Clique com o botão direito no projeto e selecione **Run**.

### Via Linha de Comando:

```bash
# Para compilar o projeto
mvn clean compile

# Para executar o projeto
mvn exec:java -Dexec.mainClass="main.SistemaBiblioteca"
```

## 🎨 Screenshots do protótipo

As telas do protótipo estão disponíveis na pasta /docs/telas, incluindo imagens como a tela de Devolução de Livros.

🔗 **Protótipo no Figma:**
[Visualizar protótipo interativo no Figma](https://www.figma.com/design/qikGut1GasxWDnpUxE8wvG/Sistema-de-Gest%C3%A3o-de-Biblioteca---Projeto-Integrador-Senac--Community---Completo-?node-id=0-1&t=peXBI0du8hxBXT1Y-1)

## 👨‍💻 Autor

Projeto desenvolvido por Ricardo Willian.

## 📄 Licença

Este projeto é de uso acadêmico e está licenciado sob a Licença MIT.
