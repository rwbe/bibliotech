-- ============================================
-- SCRIPT SQL - Sistema de Gestão de Biblioteca
-- Autor: Ricardo Willian
-- Ano: 2026
-- ============================================

-- Criar banco de dados
DROP DATABASE IF EXISTS biblioteca_db;
CREATE DATABASE biblioteca_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE biblioteca_db;

-- ============================================
-- TABELA: categorias
-- ============================================
CREATE TABLE categorias (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL,
    descricao TEXT,
    INDEX idx_nome (nome)
) ENGINE=InnoDB;

-- ============================================
-- TABELA: autores
-- ============================================
CREATE TABLE autores (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(200) NOT NULL,
    nacionalidade VARCHAR(100),
    biografia TEXT,
    INDEX idx_nome (nome)
) ENGINE=InnoDB;

-- ============================================
-- TABELA: livros
-- ============================================
CREATE TABLE livros (
    id INT PRIMARY KEY AUTO_INCREMENT,
    titulo VARCHAR(300) NOT NULL,
    isbn VARCHAR(20) UNIQUE NOT NULL,
    ano_publicacao INT NOT NULL,
    quantidade_total INT NOT NULL DEFAULT 1,
    quantidade_disponivel INT NOT NULL DEFAULT 1,
    id_categoria INT NOT NULL,
    id_autor INT NOT NULL,
    data_cadastro DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_titulo (titulo),
    INDEX idx_isbn (isbn),
    FOREIGN KEY (id_categoria) REFERENCES categorias(id),
    FOREIGN KEY (id_autor) REFERENCES autores(id)
) ENGINE=InnoDB;

-- ============================================
-- TABELA: usuarios
-- ============================================
CREATE TABLE usuarios (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(200) NOT NULL,
    cpf VARCHAR(14) UNIQUE NOT NULL,
    email VARCHAR(100),
    telefone VARCHAR(20),
    endereco TEXT,

    -- Tipo do usuário no sistema
    tipo ENUM('Aluno','Professor','Funcionário','Visitante')
        NOT NULL DEFAULT 'Aluno',

    data_cadastro DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    ativo BOOLEAN NOT NULL DEFAULT TRUE,

    INDEX idx_nome (nome),
    INDEX idx_cpf (cpf),
    INDEX idx_tipo (tipo)
) ENGINE=InnoDB;

-- ============================================
-- TABELA: emprestimos
-- ============================================
CREATE TABLE emprestimos (
    id INT PRIMARY KEY AUTO_INCREMENT,
    id_livro INT NOT NULL,
    id_usuario INT NOT NULL,
    data_emprestimo DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    data_prevista_devolucao DATE NOT NULL,
    data_devolucao DATE,
    status ENUM('EMPRESTADO', 'DEVOLVIDO', 'ATRASADO') NOT NULL DEFAULT 'EMPRESTADO',
    multa DECIMAL(10,2) DEFAULT 0.00,
    INDEX idx_status (status),
    INDEX idx_data_emprestimo (data_emprestimo),
    FOREIGN KEY (id_livro) REFERENCES livros(id),
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id)
) ENGINE=InnoDB;

-- ============================================
-- INSERIR DADOS INICIAIS - CATEGORIAS
-- ============================================
INSERT INTO categorias (nome, descricao) VALUES
('Ficção', 'Obras de ficção literária'),
('Romance', 'Livros de romance'),
('Tecnologia', 'Livros sobre tecnologia e programação'),
('Ciência', 'Livros científicos'),
('História', 'Livros de história'),
('Autoajuda', 'Livros de desenvolvimento pessoal'),
('Infantil', 'Livros infantis'),
('Terror', 'Livros de terror e suspense'),
('Biografia', 'Biografias e autobiografias'),
('Filosofia', 'Livros de filosofia');

-- ============================================
-- INSERIR DADOS INICIAIS - AUTORES
-- ============================================
INSERT INTO autores (nome, nacionalidade, biografia) VALUES
('Machado de Assis', 'Brasileiro', 'Joaquim Maria Machado de Assis foi um escritor brasileiro considerado por muitos críticos o maior nome da literatura brasileira.'),
('Clarice Lispector', 'Brasileira', 'Clarice Lispector foi uma escritora e jornalista nascida na Ucrânia e naturalizada brasileira.'),
('Paulo Coelho', 'Brasileiro', 'Paulo Coelho é um romancista, contista, dramaturgo e letrista brasileiro.'),
('J.K. Rowling', 'Britânica', 'Joanne Rowling é uma escritora, roteirista e produtora cinematográfica britânica, notória por escrever a série de livros Harry Potter.'),
('George Orwell', 'Britânico', 'Eric Arthur Blair, mais conhecido pelo pseudônimo George Orwell, foi um escritor, jornalista e ensaísta político inglês.'),
('Stephen King', 'Americano', 'Stephen Edwin King é um escritor norte-americano de terror, ficção sobrenatural, suspense, ficção científica e fantasia.'),
('Agatha Christie', 'Britânica', 'Agatha Mary Clarissa Christie foi uma escritora britânica que atuou como romancista, contista, dramaturga e poetisa.'),
('Gabriel García Márquez', 'Colombiano', 'Gabriel José de la Concordia García Márquez foi um escritor, jornalista, editor, ativista e político colombiano.'),
('William Shakespeare', 'Britânico', 'William Shakespeare foi um poeta, dramaturgo e ator inglês, tido como o maior escritor do idioma inglês.'),
('Isaac Asimov', 'Russo-Americano', 'Isaac Asimov foi um escritor e bioquímico russo-americano, autor de obras de ficção científica e divulgação científica.');

-- ============================================
-- INSERIR DADOS INICIAIS - LIVROS
-- ============================================
INSERT INTO livros (titulo, isbn, ano_publicacao, quantidade_total, quantidade_disponivel, id_categoria, id_autor) VALUES
('Dom Casmurro', '978-8535911664', 1899, 5, 5, 1, 1),
('Memórias Póstumas de Brás Cubas', '978-8535911671', 1881, 3, 3, 1, 1),
('A Hora da Estrela', '978-8520925683', 1977, 4, 4, 1, 2),
('A Paixão Segundo G.H.', '978-8520926130', 1964, 2, 2, 1, 2),
('O Alquimista', '978-8576653721', 1988, 10, 10, 6, 3),
('Brida', '978-8576651840', 1990, 5, 5, 1, 3),
('Harry Potter e a Pedra Filosofal', '978-8532530787', 1997, 8, 8, 7, 4),
('Harry Potter e a Câmara Secreta', '978-8532530794', 1998, 6, 6, 7, 4),
('1984', '978-8535914849', 1949, 7, 7, 1, 5),
('A Revolução dos Bichos', '978-8535909555', 1945, 5, 5, 1, 5),
('It - A Coisa', '978-8556510389', 1986, 4, 4, 8, 6),
('O Iluminado', '978-8581050379', 1977, 3, 3, 8, 6),
('Assassinato no Expresso do Oriente', '978-8595084742', 1934, 4, 4, 8, 7),
('Cem Anos de Solidão', '978-8501061898', 1967, 6, 6, 1, 8),
('Romeu e Julieta', '978-8525406262', 1597, 5, 5, 2, 9),
('Fundação', '978-8576570646', 1951, 4, 4, 4, 10);

-- ============================================
-- INSERIR DADOS INICIAIS - USUÁRIOS
-- ============================================
INSERT INTO usuarios (nome, cpf, email, telefone, endereco, ativo) VALUES
('João Silva Santos', '111.111.111-01', 'joao.silva@email.com', '(11) 99999-9999', 'Rua das Flores, 000 - São Paulo/SP', TRUE),
('Maria Oliveira Costa', '111.111.111-02', 'maria.oliveira@email.com', '(21) 9999-9999', 'Av. Paulista, 000 - Rio de Janeiro/RJ', TRUE),
('Pedro Souza Lima', '111.111.111-03', 'pedro.souza@email.com', '(31) 99999-9999', 'Rua dos Estudantes, 000 - Belo Horizonte/MG', TRUE),
('Ana Paula Ferreira', '111.111.111-04', 'ana.ferreira@email.com', '(41) 99999-9999', 'Av. Central, 00 - Curitiba/PR', TRUE),
('Carlos Eduardo Alves', '111.111.111-05', 'carlos.alves@email.com', '(51) 99999-9999', 'Rua da Biblioteca, 000 - Porto Alegre/RS', TRUE),
('Juliana Mendes Rocha', '111.111.111-06', 'juliana.mendes@email.com', '(61) 99999-9999', 'Quadra 0, Lote 0 - Brasília/DF', TRUE),
('Rafael Costa Barbosa', '111.111.111-07', 'rafael.costa@email.com', '(71) 99999-9999', 'Rua do Comércio, 00 - Salvador/BA', TRUE),
('Fernanda Lima Martins', '111.111.111-08', 'fernanda.lima@email.com', '(81) 99999-9999', 'Av. Recife, 00 - Recife/PE', TRUE);

-- ============================================
-- INSERIR DADOS INICIAIS - EMPRÉSTIMOS (EXEMPLOS)
-- ============================================
INSERT INTO emprestimos (id_livro, id_usuario, data_emprestimo, data_prevista_devolucao, status) VALUES
(1, 1, '2024-01-15 10:30:00', '2024-01-22', 'DEVOLVIDO'),
(5, 2, '2024-01-20 14:15:00', '2024-01-27', 'DEVOLVIDO'),
(9, 3, '2024-02-01 09:00:00', '2024-02-08', 'EMPRESTADO');

-- ============================================
-- VIEWS ÚTEIS
-- ============================================

-- View para listar livros com informações completas
CREATE VIEW vw_livros_completo AS
SELECT
    l.id,
    l.titulo,
    l.isbn,
    l.ano_publicacao,
    l.quantidade_total,
    l.quantidade_disponivel,
    c.nome AS categoria,
    a.nome AS autor,
    a.nacionalidade AS autor_nacionalidade
FROM livros l
INNER JOIN categorias c ON l.id_categoria = c.id
INNER JOIN autores a ON l.id_autor = a.id;

-- View para listar empréstimos ativos com detalhes
CREATE VIEW vw_emprestimos_ativos AS
SELECT
    e.id,
    l.titulo AS livro,
    u.nome AS usuario,
    u.cpf AS usuario_cpf,
    e.data_emprestimo,
    e.data_prevista_devolucao,
    DATEDIFF(CURDATE(), e.data_prevista_devolucao) AS dias_atraso,
    e.status
FROM emprestimos e
INNER JOIN livros l ON e.id_livro = l.id
INNER JOIN usuarios u ON e.id_usuario = u.id
WHERE e.status IN ('EMPRESTADO', 'ATRASADO');

-- ============================================
-- PROCEDURES ÚTEIS
-- ============================================

-- Procedure para atualizar status de empréstimos atrasados
DELIMITER //
CREATE PROCEDURE sp_atualizar_emprestimos_atrasados()
BEGIN
    UPDATE emprestimos
    SET status = 'ATRASADO'
    WHERE status = 'EMPRESTADO'
    AND data_prevista_devolucao < CURDATE();
END //
DELIMITER ;

-- ============================================
-- CONSULTAS ÚTEIS PARA TESTES
-- ============================================

-- Listar todos os livros disponíveis
-- SELECT * FROM vw_livros_completo WHERE quantidade_disponivel > 0;

-- Listar empréstimos ativos
-- SELECT * FROM vw_emprestimos_ativos;

-- Verificar usuários com empréstimos ativos
-- SELECT u.nome, COUNT(e.id) AS total_emprestimos
-- FROM usuarios u
-- INNER JOIN emprestimos e ON u.id = e.id_usuario
-- WHERE e.status = 'EMPRESTADO'
-- GROUP BY u.id;

-- ============================================
-- FIM DO SCRIPT
-- ============================================
