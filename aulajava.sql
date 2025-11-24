CREATE DATABASE aulajava;
GO

USE aulajava;
GO

CREATE TABLE tbcargos (
    cod_cargo SMALLINT      NOT NULL PRIMARY KEY,
    ds_cargo  CHAR(20)      NULL
);

CREATE TABLE tbfuncs (
    cod_func  DECIMAL(9,0)  NOT NULL PRIMARY KEY,
    nome_func CHAR(30)      NULL,
    sal_func  MONEY         NULL,
    cod_cargo SMALLINT      NULL,
    CONSTRAINT FK_tbfuncs_tbcargos
        FOREIGN KEY (cod_cargo)
        REFERENCES tbcargos (cod_cargo)
);