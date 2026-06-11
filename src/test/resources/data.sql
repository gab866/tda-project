insert into perfis(id,nome) values (1, 'ADMIN');
insert into perfis(id,nome) values (2, 'USER');

insert into usuarios(id,nome,sobrenome,email,senha, is_confirmado) values (1,'Admin','do Sistema','admin@email.com','$2a$10$3GnUi4eJMUNNLTxHrU9Z6uSf8Zi2KTZi4P1cNkImBb/cHb49CDpRS', true);
insert into usuarios(id,nome,sobrenome,email,senha, is_confirmado) values (2,'Usuario','do Sistema','user@email.com','$2a$10$3GnUi4eJMUNNLTxHrU9Z6uSf8Zi2KTZi4P1cNkImBb/cHb49CDpRS', true);

insert into usuarios_perfis(usuarios_id,perfis_id) values(1, 1);
insert into usuarios_perfis(usuarios_id,perfis_id) values(2, 2);

INSERT INTO participantes (id, nome_participante, login_participante, senha_participante, email_participante, endereco_participante, telefone_participante) VALUES
(1, 'Gabriel', 'gabriel', '123', 'gabriel@email.com', 'Rua 1', '1234-5678'),
(2, 'Vagner', 'vagner', '123', 'vagner@email.com', 'Rua 2', '8765-4321');
