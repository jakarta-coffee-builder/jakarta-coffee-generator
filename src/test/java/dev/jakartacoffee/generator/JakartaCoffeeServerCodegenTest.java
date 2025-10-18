package dev.jakartacoffee.generator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.openapitools.codegen.ClientOptInput;
import org.openapitools.codegen.CodegenConstants;
import org.openapitools.codegen.DefaultGenerator;
import org.openapitools.codegen.config.CodegenConfigurator;

import java.io.File;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

import static dev.jakartacoffee.generator.JakartaCoffeeServerCodegen.JAKARTA_COFFEE_SERVER;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.openapitools.codegen.languages.AbstractJavaCodegen.DEFAULT_LIBRARY;
import static org.openapitools.codegen.languages.AbstractJavaCodegen.USE_JAKARTA_EE;

public class JakartaCoffeeServerCodegenTest {

    // @TempDir crea un directorio temporal para esta prueba y lo limpia automáticamente.
    @TempDir
    Path tempDir;

    @Test
    void whenLaunchCodeGenerator_thenSuccess() throws Exception {
        Map<String, Object> opts = new HashMap<>();
        opts.put(CodegenConstants.SOURCE_FOLDER, "src/generated");
        opts.put(CodegenConstants.API_PACKAGE, "test.api");
        opts.put(DEFAULT_LIBRARY, "java8-localdatetime");
        opts.put(USE_JAKARTA_EE, true);

        String outputDir = tempDir.toString();

        CodegenConfigurator configurator = new CodegenConfigurator()
            .setGeneratorName(JAKARTA_COFFEE_SERVER)
            .setInputSpec("petstore.yaml")
            .setAdditionalProperties(opts)

            .setOutputDir(outputDir);

        ClientOptInput clientOptInput = configurator.toClientOptInput();
        DefaultGenerator generator = new DefaultGenerator();
        generator.opts(clientOptInput).generate();

        File f = new File(outputDir + "/src/generated/test/api/PetResource.java");
        assertTrue(f.exists(), "El archivo PetApi.java debería existir en el directorio temporal.");
    }
}
