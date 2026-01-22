package fr.rourou.tierlistcleanarchi.domain.auth.port.spi;

public interface PasswordEncoder {
    String encode(String rawPassword);
    boolean matches(String rawPassword, String encodedPassword);
}
