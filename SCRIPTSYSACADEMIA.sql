-- 1. Criação do Banco de Dados
CREATE DATABASE IF NOT EXISTS sysacademia;
USE sysacademia;

-- 2. Tabela de Alunos (Corrigida conforme sua classe Aluno)
CREATE TABLE IF NOT EXISTS alunos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    cpf VARCHAR(14) NOT NULL UNIQUE,
    email VARCHAR(100),
    data_nasc DATE
);

-- 3. Tabela de Planos
CREATE TABLE IF NOT EXISTS planos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    descricao VARCHAR(100) NOT NULL,
    valor DOUBLE NOT NULL,
    duracao_meses INT NOT NULL
);

-- 4. Tabela de Matrículas (Faz a união entre Aluno e Plano)
CREATE TABLE IF NOT EXISTS matriculas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    aluno_id BIGINT NOT NULL,
    plano_id BIGINT NOT NULL,
    data_inicio DATE NOT NULL,
    status VARCHAR(20),
    FOREIGN KEY (aluno_id) REFERENCES alunos(id),
    FOREIGN KEY (plano_id) REFERENCES planos(id)
);

select * from planos;
select * from alunos;
select * from matriculas;