# Jakarta Coffee OpenAPI Generator

This project is a custom OpenAPI generator built with Java and Maven. It utilizes the OpenAPI Generator library to
create source code from an OpenAPI specification.

## Project Structure

* `pom.xml`: The Maven project configuration file.
* `petstore.yaml`: An example OpenAPI specification file.
* `openapitools.json`: Configuration file for the OpenAPI generator.
* `src/`: Contains the source code for the custom generator.

## Prerequisites

To build and run this project, you will need:

* Java 21 or higher
* Apache Maven

## Building

To build the project, run the following command in the root directory:

```bash
mvn clean install
```

This will compile the project and create a JAR file in the `target` directory.

## Usage

To use this generator, you'll need to execute the `openapi-generator-cli`. You can then use the JAR produced by this
project as a custom generator.

Example command:

```bash
java -cp "target/openapi-generator-1.0.0-SNAPSHOT.jar" org.openapitools.codegen.OpenAPIGenerator generate \
    -g <generator-name> \
    -i petstore.yaml \
    -o output
```

Replace `<generator-name>` with the name of your custom generator.

For more detailed information on how to use the OpenAPI Generator, please refer to
the [official documentation](https://openapi-generator.tech/).
