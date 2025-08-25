package src.br.com.patterns.creational.singleton.example;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Exemplo de implementação do padrão Singleton.
 * <p>
 * Representa um gerenciador de logs simplificado inspirado em frameworks de logging,
 * como SLF4J e java.util.logging.
 * </p>
 * <p>
 * Fornece diferentes níveis de log (info, warn, error, debug), com instância única
 * acessível globalmente.
 * </p>
 */

public class LogManager {

    private static class InstanceHolder {
        public static final LogManager instance = new LogManager();
    }


    private LogManager() {}

    public static LogManager getInstance() {
        return InstanceHolder.instance;
    }


    private String now() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    public void debug(String msg) {
        System.out.println(now() + " [DEBUG] " + msg);
    }

    public void info(String msg) {
        System.out.println(now() + " [INFO] " + msg);
    }

    public void warn(String msg) {
        System.err.println(now() + " [WARN] " + msg);
    }

    public void error(String msg) {
        System.err.println(now() + " [ERROR] " + msg);
    }
}
