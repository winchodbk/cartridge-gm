package es.winchodbk.cartridgegm.config;

import java.io.File;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Collections;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testcontainers.containers.JdbcDatabaseContainer;
import org.testcontainers.containers.MySQLContainer;
import org.testcontainers.containers.output.Slf4jLogConsumer;
import org.testcontainers.utility.MountableFile;

public class MysqlTestContainer implements SqlTestContainer {

    private static final Logger log = LoggerFactory.getLogger(MysqlTestContainer.class);

    private MySQLContainer<?> mysqlContainer;

    @Override
    public void destroy() {
        if (null != mysqlContainer && mysqlContainer.isRunning()) {
            mysqlContainer.stop();
        }
    }

    @Override
    public void afterPropertiesSet() {
        if (null == mysqlContainer) {
            mysqlContainer =
                new MySQLContainer<>("mysql:8.2.0")
                    .withDatabaseName("cartridgeGm")
                    .withTmpFs(Collections.singletonMap("/testtmpfs", "rw"))
                    .withLogConsumer(new Slf4jLogConsumer(log))
                    .withReuse(true);
            crearEsquema();
        }
        if (!mysqlContainer.isRunning()) {
            mysqlContainer.start();
        }
    }

    /** La imagen de MySQL ejecuta en orden alfabético lo que haya en esta carpeta al crear la base de datos. */
    private void crearEsquema() {
        File[] updates = new File("db/updates").listFiles((dir, nombre) -> nombre.endsWith(".sql"));
        Arrays.stream(updates).forEach(script -> copiar(script.toPath(), "1_" + script.getName()));
        copiar(Path.of("db/data/20261210_usuarios_iniciales.sql"), "2_usuarios.sql");
        copiar(Path.of("src/test/resources/config/sql/tablas_de_test.sql"), "3_tablas_de_test.sql");
    }

    private void copiar(Path script, String nombre) {
        mysqlContainer.withCopyFileToContainer(MountableFile.forHostPath(script), "/docker-entrypoint-initdb.d/" + nombre);
    }

    @Override
    public JdbcDatabaseContainer<?> getTestContainer() {
        return mysqlContainer;
    }
}
