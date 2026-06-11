package br.edu.ifsul.cstsi.tda_gabriel_project.participante;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@SpringBootTest
@AutoConfigureMockMvc
@WithMockUser(username = "user@email.com", authorities = {"USER"})
public class ParticipanteControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private ParticipanteRepository participanteRepository;

    @Test
    public void retornarTodosOsParticipantes() throws Exception {
        Participante p1 = new Participante();
        p1.setId(1L);
        p1.setNome("Gabriel");

        when(participanteRepository.findAll()).thenReturn(List.of(p1));

        mockMvc.perform(get("/api/v1/participantes")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nome").value("Gabriel"));
    }

    @Test
    public void retornarParticipantePorId() throws Exception {
        Participante p1 = new Participante();
        p1.setId(1L);
        p1.setNome("Gabriel");

        when(participanteRepository.findById(1L)).thenReturn(Optional.of(p1));

        mockMvc.perform(get("/api/v1/participantes/1")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Gabriel"));
    }

    @Test
    public void retornarNaoEncontradoQuandoParticipanteNaoExistir() throws Exception {
        when(participanteRepository.findById(anyLong())).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/v1/participantes/99")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    public void retornarParticipantesPorNome() throws Exception {
        Participante p1 = new Participante();
        p1.setId(1L);
        p1.setNome("Gabriel");

        when(participanteRepository.findByNomeStartingWith("Gab")).thenReturn(Optional.of(List.of(p1)));

        mockMvc.perform(get("/api/v1/participantes/nome/Gab")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nome").value("Gabriel"));
    }

    @Test
    public void retornarNaoEncontradoQuandoNomeDoParticipanteNaoExistir() throws Exception {
        when(participanteRepository.findByNomeStartingWith("Inexistente")).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/v1/participantes/nome/Inexistente")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithMockUser(username = "admin@email.com", authorities = {"ADMIN"})
    public void salvarParticipanteQuandoUsuarioForAdmin() throws Exception {
        ParticipanteDtoPost dto = new ParticipanteDtoPost();
        dto.setNome("Novo Participante");
        dto.setLogin("novo.login");
        dto.setSenha("123");
        dto.setEmail("novo@email.com");

        Participante salvo = dto.toEntity();
        salvo.setId(10L);

        when(participanteRepository.save(any(Participante.class))).thenReturn(salvo);

        mockMvc.perform(post("/api/v1/participantes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated());
    }

    @Test
    public void retornarProibidoAoSalvarParticipanteEUsuarioNaoForAdmin() throws Exception {
        ParticipanteDtoPost dto = new ParticipanteDtoPost();
        dto.setNome("Novo Participante");

        mockMvc.perform(post("/api/v1/participantes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(username = "admin@email.com", authorities = {"ADMIN"})
    public void atualizarParticipanteQuandoUsuarioForAdmin() throws Exception {
        Participante p1 = new Participante();
        p1.setId(1L);
        p1.setNome("Gabriel");

        ParticipanteDtoPut dto = new ParticipanteDtoPut();
        dto.setNome("Gabriel Alterado");

        when(participanteRepository.findById(1L)).thenReturn(Optional.of(p1));
        when(participanteRepository.save(any(Participante.class))).thenReturn(p1);

        mockMvc.perform(put("/api/v1/participantes/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Gabriel Alterado"));
    }

    @Test
    public void retornarProibidoAoAtualizarParticipanteEUsuarioNaoForAdmin() throws Exception {
        ParticipanteDtoPut dto = new ParticipanteDtoPut();
        dto.setNome("Gabriel Alterado");

        mockMvc.perform(put("/api/v1/participantes/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(username = "admin@email.com", authorities = {"ADMIN"})
    public void deletarParticipanteQuandoUsuarioForAdmin() throws Exception {
        when(participanteRepository.existsById(1L)).thenReturn(true);

        mockMvc.perform(delete("/api/v1/participantes/1"))
                .andExpect(status().isOk());

        verify(participanteRepository, times(1)).deleteById(1L);
    }

    @Test
    public void retornarProibidoAoDeletarParticipanteEUsuarioNaoForAdmin() throws Exception {
        mockMvc.perform(delete("/api/v1/participantes/1"))
                .andExpect(status().isForbidden());
    }
}
