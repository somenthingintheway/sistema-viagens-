-- Elimina e recria o banco
DROP DATABASE IF EXISTS sistema_arg;
CREATE DATABASE sistema_arg;
USE sistema_arg;

-- ======================
-- Tabela de Clientes
-- ======================
CREATE TABLE clientes (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL,
    cpf VARCHAR(14) UNIQUE NOT NULL,
    telefone VARCHAR(15),
    endereco VARCHAR(150)
);

INSERT INTO clientes (nome, cpf, telefone, endereco) VALUES
('João Silva', '123.456.789-00', '(11) 99999-9999', 'Rua A, 100'),
('Maria Souza', '987.654.321-00', '(21) 98888-8888', 'Rua B, 200');

-- ======================
-- Tabela de Pilotos
-- ======================
CREATE TABLE pilotos (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL,
    cpf VARCHAR(14) UNIQUE NOT NULL,
    licenca VARCHAR(20) NOT NULL
);

INSERT INTO pilotos (nome, cpf, licenca) VALUES
('Carlos Santos', '111.222.333-44', 'LIC1234'),
('Fernanda Lima', '555.666.777-88', 'LIC5678'),
('João Silva', '12345678900', 'LIC-001'),
('Maria Oliveira', '98765432100', 'LIC-002'),
('Carlos Souza', '45612378900', 'LIC-003');

-- ======================
-- Tabela de Aeronaves
-- ======================
CREATE TABLE aeronaves (
    id INT PRIMARY KEY AUTO_INCREMENT,
    modelo VARCHAR(50) NOT NULL,
    identificacao VARCHAR(20) UNIQUE NOT NULL,
    capacidade INT NOT NULL
);

INSERT INTO aeronaves (modelo, identificacao, capacidade) VALUES
('Boeing 737', 'BR-737', 180),
('Airbus A320', 'AB-320', 160),
('Embraer E195', 'EM-195', 120);

-- ======================
-- Tabela de Viagens
-- ======================
CREATE TABLE viagens (
    id INT AUTO_INCREMENT PRIMARY KEY,
    aeronave_id INT NOT NULL,
    piloto_id INT NOT NULL,
    cliente_nome VARCHAR(100) NOT NULL,
    origem VARCHAR(100) NOT NULL,
    destino VARCHAR(100) NOT NULL,
    data_hora DATETIME NOT NULL,
    valor VARCHAR(100) NOT NULL,
    FOREIGN KEY (aeronave_id) REFERENCES aeronaves(id),
    FOREIGN KEY (piloto_id) REFERENCES pilotos(id)
);

-- Dados de teste para viagens
INSERT INTO viagens (aeronave_id, piloto_id, cliente_nome, origem, destino, data_hora, valor) VALUES
(1, 1, 'João Silva', 'São Paulo', 'Rio de Janeiro', '2025-08-05 08:30:00', 'R$10000'),
(2, 2, 'Maria Souza', 'Brasília', 'Salvador', '2025-08-06 14:00:00', 'R$15000'),
(3, 3, 'Carlos Souza', 'Curitiba', 'Porto Alegre', '2025-08-07 18:45:00', 'R$20000');

-- ======================
-- Consulta de Viagens
-- ======================
SELECT
    v.id,
    a.modelo AS aeronave,
    p.nome AS piloto,
    v.cliente_nome,
    v.origem,
    v.destino,
    v.data_hora,
    v.valor
FROM viagens v
JOIN aeronaves a ON v.aeronave_id = a.id
JOIN pilotos p ON v.piloto_id = p.id;	