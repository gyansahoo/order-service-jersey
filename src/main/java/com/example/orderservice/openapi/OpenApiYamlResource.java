package com.example.orderservice.openapi;

import io.swagger.v3.core.util.Yaml;
import io.swagger.v3.jaxrs2.Reader;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.integration.SwaggerConfiguration;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.servers.Server;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Response;
import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Component
@Path("/openapi.yaml")
@Hidden
public class OpenApiYamlResource {

    private final OpenAPI openAPI;

    @Inject
    public OpenApiYamlResource(SwaggerConfiguration swaggerConfiguration, ResourceConfig resourceConfig) {
        this.openAPI = buildOpenAPI(swaggerConfiguration, resourceConfig);
    }

    private OpenAPI buildOpenAPI(SwaggerConfiguration config, ResourceConfig resourceConfig) {
        try {
            // Get all registered classes from Jersey ResourceConfig, filter out Jersey internals and WADL
            Set<Class<?>> classes = resourceConfig.getClasses().stream()
                .filter(c -> !c.getName().startsWith("org.glassfish.jersey"))
                .filter(c -> !c.getName().toLowerCase().contains("wadl"))
                .filter(c -> !c.getName().contains("WadlResource"))
                .collect(Collectors.toSet());
            
            // Use swagger Reader to parse JAX-RS annotations
            Reader reader = new Reader(config.getOpenAPI());
            OpenAPI oas = reader.read(classes);
            
            // Also remove any WADL paths that might have been added
            if (oas.getPaths() != null) {
                oas.getPaths().entrySet().removeIf(entry -> 
                    entry.getKey().contains("application.wadl") || 
                    entry.getKey().toLowerCase().contains("wadl") ||
                    entry.getKey().equals("/application.wadl") ||
                    entry.getKey().startsWith("/application.wadl/")
                );
            }
            
            // Add /api base path to servers
            oas.setServers(List.of(new Server().url("/api")));
            
            return oas;
        } catch (Exception e) {
            // Fallback to basic OpenAPI
            return config.getOpenAPI();
        }
    }

    @GET
    @Produces("text/plain")
    public Response getOpenApiYaml() {
        try {
            String yaml = Yaml.pretty(openAPI);
            return Response.ok(yaml).type("text/plain; charset=UTF-8").build();
        } catch (Exception e) {
            return Response.serverError().entity("Error generating YAML: " + e.getMessage()).build();
        }
    }
}
