import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Testes Unitários - ValidadorUsuario")
public class ValidadorUsuarioTest {
    private ValidadorUsuario validador;

    @BeforeEach
    void configurar() {
        validador = new ValidadorUsuario();
    }

    @Test
    @DisplayName("Nome de usuário com tamanho válido deve retornar true")
    void testNomeUsuarioValido() {
        assertTrue(validador.validarNomeUsuario("Daniel"),
                "Nome com 6 caracteres deve ser válido");

        assertTrue(validador.validarNomeUsuario("Dan"),
                "Nome com exatamente 3 caracteres deve ser válido (limite mínimo)");

        assertTrue(validador.validarNomeUsuario("NomeComVinteCara1234"),
                "Nome com exatamente 20 caracteres deve ser válido (limite máximo)");
    }

    @Test
    @DisplayName("Nome de usuário muito curto deve retornar false")
    void testNomeUsuarioMuitoCurto() {
        assertFalse(validador.validarNomeUsuario("Jo"),
                "Nome com 2 caracteres deve ser inválido");

        assertFalse(validador.validarNomeUsuario("X"),
                "Nome com 1 caractere deve ser inválido");
    }

    @Test
    @DisplayName("Nome de usuário muito longo deve retornar false")
    void testNomeUsuarioMuitoLongo() {
        assertFalse(validador.validarNomeUsuario("NomeComVinteEUmCaract"),
                "Nome com 21 caracteres deve ser inválido");

        assertFalse(validador.validarNomeUsuario("NomeMuitoLongoParaSerValidado12"),
                "Nome com 30+ caracteres deve ser inválido");
    }

    @Test
    @DisplayName("Nome de usuário nulo deve retornar false")
    void testNomeUsuarioNulo() {
        assertFalse(validador.validarNomeUsuario(null),
                "Nome nulo deve ser inválido");

        assertFalse(validador.validarNomeUsuario(""),
                "Nome vazio deve ser inválido");
    }

    @Test
    @DisplayName("Email com formato válido deve retornar true")
    void testEmailValido() {
        assertTrue(validador.validarEmail("daniel@email.com"),
                "Email padrão deve ser válido");

        assertTrue(validador.validarEmail("daniel.silva@ufmg.br"),
                "Email com ponto no nome e domínio .br deve ser válido");
    }

    @Test
    @DisplayName("Email sem @ deve retornar false")
    void testEmailSemArroba() {
        assertFalse(validador.validarEmail("danielemail.com"),
                "Email sem @ deve ser inválido");

        assertFalse(validador.validarEmail("daniel#email.com"),
                "Email com # no lugar de @ deve ser inválido");
    }

    @Test
    @DisplayName("Email sem domínio deve retornar false")
    void testEmailSemDominio() {
        assertFalse(validador.validarEmail("daniel@"),
                "Email sem domínio deve ser inválido");

        assertFalse(validador.validarEmail("daniel@email.c"),
                "Email com extensão de 1 letra deve ser inválido");
    }

    @Test
    @DisplayName("Email nulo deve retornar false")
    void testEmailNulo() {
        assertFalse(validador.validarEmail(null),
                "Email nulo deve ser inválido");

        assertFalse(validador.validarEmail(""),
                "Email vazio deve ser inválido");
    }

    @Test
    @DisplayName("Senha válida com letras e números deve retornar true")
    void testSenhaValida() {
        assertTrue(validador.validarSenha("Senha123"),
                "Senha com 8 caracteres, letras e números deve ser válida");

        assertTrue(validador.validarSenha("MinhaSenha2024!"),
                "Senha longa com letras e números deve ser válida");
    }

    @Test
    @DisplayName("Senha muito curta deve retornar false")
    void testSenhaMuitoCurta() {
        assertFalse(validador.validarSenha("Sen123"),
                "Senha com menos de 8 caracteres deve ser inválida");

        assertFalse(validador.validarSenha("A"),
                "Senha com 1 caractere deve ser inválida");
    }

    @Test
    @DisplayName("Senha sem números deve retornar false")
    void testSenhaSemNumeros() {
        assertFalse(validador.validarSenha("SenhaSemNumero"),
                "Senha só com letras deve ser inválida");

        assertFalse(validador.validarSenha("Senh@Word"),
                "Senha com letra e símbolo, mas sem número, deve ser inválida");
    }

    @Test
    @DisplayName("Senha sem letras deve retornar false")
    void testSenhaSemLetras() {
        assertFalse(validador.validarSenha("12345678"),
                "Senha só com números deve ser inválida");

        assertFalse(validador.validarSenha("1234@5678"),
                "Senha com números e símbolo, mas sem letra, deve ser inválida");
    }

    @Test
    @DisplayName("Senha nula deve retornar false")
    void testSenhaNula() {
        assertFalse(validador.validarSenha(null),
                "Senha nula deve ser inválida");

        assertFalse(validador.validarSenha(""),
                "Senha vazia deve ser inválida");
    }
}