# poo_clinica
Projeto CRUD de uma clínica de estética (POO - TADS 2026), no padrão DAO com Java (JDBC) e MySQL.

Estrutura: `conexao`, `model.bean`, `model.dao`, `views` (mesma do projeto da locadora).

## Como rodar
1. Execute `bd_clinicaestetica.sql` no MySQL (cria o banco e as tabelas).
2. Execute `dados_exemplo.sql` (opcional: cria categorias de exemplo).
3. Em `conexao/Conexao.java`, ajuste usuário e senha do MySQL.
4. Execute `views/TelaPrincipal.java`.

## Telas (menu Gerenciar)
Cliente, Profissional, Categoria de Procedimento, Procedimento (FK: categoria) e Agendamento
(FKs: cliente e profissional + lista de procedimentos, relação N:N).
