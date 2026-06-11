package br.edu.ifsul.cstsi.tda_gabriel_project.participante;

import br.edu.ifsul.cstsi.tda_gabriel_project.TdaGabrielProjectApplication;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest(classes = TdaGabrielProjectApplication.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
class ParticipanteControllerIntegracaoTest extends BaseAPIIntegracaoTest {

    private ResponseEntity<ParticipanteDto> obterParticipante(String url) {
        return get(url, ParticipanteDto.class);
    }

    private ResponseEntity<List<ParticipanteDto>> obterListaDeParticipantes(String url) {
        var headers = getHeaders();
        return rest.exchange(
                url,
                HttpMethod.GET,
                new HttpEntity<>(headers),
                new ParameterizedTypeReference<>() {
                });
    }

    private String criarParticipanteDeTeste() {
        var postDto = new ParticipanteDtoPost();
        postDto.setNome("Temp Test");
        postDto.setLogin("temp.test");
        postDto.setSenha("Teste12@");
        postDto.setEmail("temp.test@email.com");
        postDto.setEndereco("Rua Teste");
        postDto.setTelefone("9999-9999");

        var response = post("/api/v1/participantes", postDto, null);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        return response.getHeaders().get("location").get(0);
    }

    @Test
    void retornarTodosOsParticipantes() {
        var location = criarParticipanteDeTeste();
        try {
            var response = obterListaDeParticipantes("/api/v1/participantes");
            assertEquals(HttpStatus.OK, response.getStatusCode());
            assertNotNull(response.getBody());
            assertEquals(true, response.getBody().size() > 0);
        } finally {
            delete(location, null);
        }
    }

    @Test
    void retornarParticipantePorId() {
        var location = criarParticipanteDeTeste();
        try {
            var response = obterParticipante(location);
            assertEquals(HttpStatus.OK, response.getStatusCode());
            assertNotNull(response.getBody());
            assertEquals("Temp Test", response.getBody().getNome());
        } finally {
            delete(location, null);
        }
    }

    @Test
    void retornarParticipantesPorNome() {
        var location = criarParticipanteDeTeste();
        try {
            var response = obterListaDeParticipantes("/api/v1/participantes/nome/Temp");
            assertEquals(HttpStatus.OK, response.getStatusCode());
            assertNotNull(response.getBody());
            assertEquals(1, response.getBody().size());
            assertEquals("Temp Test", response.getBody().get(0).getNome());
        } finally {
            delete(location, null);
        }
    }

    @Test
    void salvarParticipante() {
        //Arrange
        var postDto = new ParticipanteDtoPost();
        postDto.setNome("Teste Integracao");
        postDto.setLogin("teste.int");
        postDto.setSenha("Teste12@");
        postDto.setEmail("teste.int@email.com");
        postDto.setEndereco("Rua Integracao");
        postDto.setTelefone("8888-8888");

        //Act
        var response = post("/api/v1/participantes", postDto, null);

        //Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        var location = response.getHeaders().get("location").get(0);

        var p = obterParticipante(location).getBody();
        assertNotNull(p);
        assertEquals(postDto.getNome(), p.getNome());
        assertEquals(postDto.getLogin(), p.getLogin());
        assertEquals(postDto.getEmail(), p.getEmail());
        assertEquals(postDto.getEndereco(), p.getEndereco());
        assertEquals(postDto.getTelefone(), p.getTelefone());

        //Clean up
        delete(location, null);
        assertEquals(HttpStatus.NOT_FOUND, obterParticipante(location).getStatusCode());
    }

    @Test
    void atualizarParticipante() {
        var location = criarParticipanteDeTeste();
        try {
            var putDto = new ParticipanteDtoPut();
            putDto.setNome("Temp Test Atualizado");
            putDto.setEmail("temp.at@email.com");

            var response = put(location, putDto, ParticipanteDto.class);
            assertEquals(HttpStatus.OK, response.getStatusCode());
            assertNotNull(response.getBody());
            assertEquals("Temp Test Atualizado", response.getBody().getNome());
            assertEquals("temp.at@email.com", response.getBody().getEmail());
        } finally {
            delete(location, null);
        }
    }

    @Test
    void deletarParticipante() {
        var location = criarParticipanteDeTeste();
        var response = delete(location, null);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(HttpStatus.NOT_FOUND, obterParticipante(location).getStatusCode());
    }
}
