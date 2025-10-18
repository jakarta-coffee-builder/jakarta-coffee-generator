/*
 * Copyright 2025 dsilvlim.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package dev.jakartacoffee.generator;

import org.openapitools.codegen.CliOption;
import org.openapitools.codegen.CodegenConstants;
import org.openapitools.codegen.CodegenModel;
import org.openapitools.codegen.languages.JavaJAXRSSpecServerCodegen;
import org.openapitools.codegen.model.ModelsMap;

import java.io.File;
import java.util.List;
import java.util.Map;

/**
 *
 * @author dsilvlim
 */
public class JakartaCoffeeServerCodegen extends JavaJAXRSSpecServerCodegen {


    public static final String JAKARTA_COFFEE_SERVER = "jakarta-coffee-server";

    public JakartaCoffeeServerCodegen() {
        super();
        setTemplateDir(JAKARTA_COFFEE_SERVER);

        cliOptions().add(
            new CliOption(CodegenConstants.API_PACKAGE, CodegenConstants.API_PACKAGE_DESC)
                .defaultValue(apiPackage));
        cliOptions().add(
            new CliOption(CodegenConstants.SOURCE_FOLDER, CodegenConstants.SOURCE_FOLDER_DESC)
                .defaultValue(sourceFolder));
    }

    @Override
    public void processOpts() {
        applyJakartaPackage();
        useJakartaEe = true;
        super.processOpts();
        modelNameSuffix = "ApiModel";
        apiNameSuffix = "Resource";
        generateBuilders = false;
        useBeanValidation = false;
        sourceFolder = File.separator;
        additionalProperties.putAll(
            Map.of(
                "modelTests", false,
                "apiTests", false,
                "apiDocs", false,
                "modelDocs", false,
                "returnResponse", true
            )
        );

        if (additionalProperties().containsKey(CodegenConstants.SOURCE_FOLDER)) {
            sourceFolder = ((String) additionalProperties().get(CodegenConstants.SOURCE_FOLDER));
        }

    }

    @Override
    public String getName() {
        return JAKARTA_COFFEE_SERVER;
    }

    @Override
    public String getHelp() {
        return "Crea un OpenAPI Server con record";
    }

    @Override
    public String modelFileFolder() {
        return outputFolder() + File.separator + sourceFolder +
            File.separator + modelPackage().replace('.', File.separatorChar);
    }

    @Override
    public String apiFileFolder() {
        return outputFolder() + File.separator + sourceFolder +
            File.separator + apiPackage().replace('.', File.separatorChar);
    }

    @Override
    public ModelsMap postProcessModels(ModelsMap objs) {
        var processedObjs = super.postProcessModels(objs);
        List<Object> models = (List<Object>) processedObjs.get("models");

        for (Object modelObject : models) {
            Map<String, Object> modelMap = (Map<String, Object>) modelObject;
            CodegenModel cm = (CodegenModel) modelMap.get("model");

            // Example: Add a custom vendor extension
            cm.vendorExtensions.put("x-is-custom-model", true);
        }

        return processedObjs;
    }

}