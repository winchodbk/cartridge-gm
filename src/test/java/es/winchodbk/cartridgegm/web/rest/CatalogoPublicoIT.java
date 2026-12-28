package es.winchodbk.cartridgegm.web.rest;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import es.winchodbk.cartridgegm.IntegrationTest;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

/** El juego lee el catálogo sin sesión, pero para modificarlo hay que identificarse. */
@IntegrationTest
@AutoConfigureMockMvc
class CatalogoPublicoIT {

    @Autowired
    private MockMvc mockMvc;

    @ParameterizedTest
    @ValueSource(
        strings = { "ciudads", "apodo-equipos", "nombres", "apellidos", "arquetipo-jugadors", "preset-ligas", "lesions", "estilo-juegos" }
    )
    void sinSesionSePuedeLeerPeroNoEscribir(String recurso) throws Exception {
        mockMvc.perform(get("/api/" + recurso)).andExpect(status().isOk());
        mockMvc.perform(post("/api/" + recurso).contentType(MediaType.APPLICATION_JSON).content("{}")).andExpect(status().isUnauthorized());
    }
}
