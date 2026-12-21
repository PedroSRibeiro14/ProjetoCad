-- =========================================================
-- ProjetoCad - criação do banco no SQL Server
-- Rode este arquivo inteiro no SQL Server Management Studio
-- (ou no Azure Data Studio). Pode rodar mais de uma vez.
-- =========================================================

-- 1) Cria o banco, se ainda não existir
IF DB_ID('ProjetoCad') IS NULL
    CREATE DATABASE ProjetoCad;
GO

USE ProjetoCad;
GO

-- 2) Tabela Categoria  (igual à classe Model/Categoria.java)
IF OBJECT_ID('dbo.Categoria') IS NULL
CREATE TABLE dbo.Categoria (
    id   BIGINT IDENTITY(1,1) PRIMARY KEY,          -- ID gerado sozinho: 1, 2, 3...
    nome NVARCHAR(100) NOT NULL
         CONSTRAINT UQ_Categoria_nome UNIQUE        -- não deixa repetir o nome
);
GO

-- 3) Tabela Produto  (igual à classe Model/Produto.java)
IF OBJECT_ID('dbo.Produto') IS NULL
CREATE TABLE dbo.Produto (
    id             BIGINT IDENTITY(1,1) PRIMARY KEY,
    nome           NVARCHAR(150) NOT NULL
                   CONSTRAINT UQ_Produto_nome UNIQUE,
    descricao      NVARCHAR(500) NOT NULL,
    preco          DECIMAL(12,2) NOT NULL
                   CONSTRAINT CK_Produto_preco CHECK (preco > 0),
    data_cadastro  DATETIME2 NOT NULL DEFAULT SYSDATETIME(),
    categoria_id   BIGINT NOT NULL
                   CONSTRAINT FK_Produto_Categoria
                   REFERENCES dbo.Categoria(id)     -- liga o produto à categoria
);
GO

-- 4) Dados iniciais (os mesmos que estavam fixos no Java)
IF NOT EXISTS (SELECT 1 FROM dbo.Categoria)
    INSERT INTO dbo.Categoria (nome) VALUES (N'Eletrônicos'), (N'Celulares'), (N'Livros');

IF NOT EXISTS (SELECT 1 FROM dbo.Produto)
    INSERT INTO dbo.Produto (nome, descricao, preco, categoria_id)
    SELECT N'Iphone 16', N'Aparelho celular Apple', 8000, id
    FROM dbo.Categoria WHERE nome = N'Celulares';
GO

-- 5) Confere se deu certo
SELECT * FROM dbo.Categoria;
SELECT * FROM dbo.Produto;
