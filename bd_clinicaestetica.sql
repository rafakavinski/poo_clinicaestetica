-- ============================================================
-- Banco de dados: bd_clinicaestetica (Clínica de Estética)
-- SGBD: MySQL
-- ============================================================

DROP SCHEMA IF EXISTS `bd_clinicaestetica`;
CREATE SCHEMA IF NOT EXISTS `bd_clinicaestetica` DEFAULT CHARACTER SET utf8mb4;
USE `bd_clinicaestetica`;

-- ------------------------------------------------------------
-- Tabela categoria_procedimento
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS `categoria_procedimento` (
  `id_categoria` INT NOT NULL AUTO_INCREMENT,
  `nome` VARCHAR(45) NOT NULL,
  PRIMARY KEY (`id_categoria`)
) ENGINE = InnoDB;

-- ------------------------------------------------------------
-- Tabela profissional
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS `profissional` (
  `id_profissional` INT NOT NULL AUTO_INCREMENT,
  `nome` VARCHAR(120) NOT NULL,
  `especialidade` VARCHAR(80) NULL,
  `telefone` VARCHAR(20) NULL,
  PRIMARY KEY (`id_profissional`)
) ENGINE = InnoDB;

-- ------------------------------------------------------------
-- Tabela cliente
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS `cliente` (
  `id_cliente` INT NOT NULL AUTO_INCREMENT,
  `nome` VARCHAR(120) NOT NULL,
  `email` VARCHAR(120) NULL,
  `telefone` VARCHAR(20) NULL,
  `cpf` VARCHAR(14) NOT NULL,
  PRIMARY KEY (`id_cliente`),
  UNIQUE INDEX `cpf_UNIQUE` (`cpf` ASC)
) ENGINE = InnoDB;

-- ------------------------------------------------------------
-- Tabela procedimento
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS `procedimento` (
  `id_procedimento` INT NOT NULL AUTO_INCREMENT,
  `nome` VARCHAR(150) NOT NULL,
  `descricao` VARCHAR(255) NULL,
  `duracao_minutos` INT NOT NULL,
  `preco` DECIMAL(8,2) NOT NULL,
  `categoria_procedimento_id_categoria` INT NOT NULL,
  PRIMARY KEY (`id_procedimento`),
  INDEX `fk_procedimento_categoria_procedimento1_idx` (`categoria_procedimento_id_categoria` ASC),
  CONSTRAINT `fk_procedimento_categoria_procedimento1`
    FOREIGN KEY (`categoria_procedimento_id_categoria`)
    REFERENCES `categoria_procedimento` (`id_categoria`)
    ON DELETE NO ACTION ON UPDATE NO ACTION
) ENGINE = InnoDB;

-- ------------------------------------------------------------
-- Tabela agendamento
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS `agendamento` (
  `id_agendamento` INT NOT NULL AUTO_INCREMENT,
  `data_hora` TIMESTAMP NOT NULL,
  `status` VARCHAR(20) NULL,
  `cliente_id_cliente` INT NOT NULL,
  `profissional_id_profissional` INT NOT NULL,
  PRIMARY KEY (`id_agendamento`),
  INDEX `fk_agendamento_cliente1_idx` (`cliente_id_cliente` ASC),
  INDEX `fk_agendamento_profissional1_idx` (`profissional_id_profissional` ASC),
  CONSTRAINT `fk_agendamento_cliente1`
    FOREIGN KEY (`cliente_id_cliente`)
    REFERENCES `cliente` (`id_cliente`)
    ON DELETE NO ACTION ON UPDATE NO ACTION,
  CONSTRAINT `fk_agendamento_profissional1`
    FOREIGN KEY (`profissional_id_profissional`)
    REFERENCES `profissional` (`id_profissional`)
    ON DELETE NO ACTION ON UPDATE NO ACTION
) ENGINE = InnoDB;

-- ------------------------------------------------------------
-- Tabela agendamento_procedimento (N:N)
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS `agendamento_procedimento` (
  `id_agendamento` INT NOT NULL,
  `id_procedimento` INT NOT NULL,
  PRIMARY KEY (`id_agendamento`, `id_procedimento`),
  INDEX `fk_agendamento_procedimento_procedimento1_idx` (`id_procedimento` ASC),
  CONSTRAINT `fk_agendamento_procedimento_agendamento`
    FOREIGN KEY (`id_agendamento`)
    REFERENCES `agendamento` (`id_agendamento`)
    ON DELETE NO ACTION ON UPDATE NO ACTION,
  CONSTRAINT `fk_agendamento_procedimento_procedimento1`
    FOREIGN KEY (`id_procedimento`)
    REFERENCES `procedimento` (`id_procedimento`)
    ON DELETE NO ACTION ON UPDATE NO ACTION
) ENGINE = InnoDB;
