replace into perfis(id,nome) values (1, 'ADMIN');
replace into perfis(id,nome) values (2, 'USER');

replace into usuarios(id,nome,sobrenome,email,senha, is_confirmado) values (1,'Admin','do Sistema','admin@email.com','$2a$10$3GnUi4eJMUNNLTxHrU9Z6uSf8Zi2KTZi4P1cNkImBb/cHb49CDpRS', true);
replace into usuarios(id,nome,sobrenome,email,senha, is_confirmado) values (2,'Usuario','do Sistema','user@email.com','$2a$10$3GnUi4eJMUNNLTxHrU9Z6uSf8Zi2KTZi4P1cNkImBb/cHb49CDpRS', true);

replace into usuarios_perfis(usuarios_id,perfis_id) values(1, 1);
replace into usuarios_perfis(usuarios_id,perfis_id) values(2, 2);
