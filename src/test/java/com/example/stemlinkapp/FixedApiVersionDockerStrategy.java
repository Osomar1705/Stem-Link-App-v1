package com.example.stemlinkapp;

import org.testcontainers.dockerclient.DockerClientProviderStrategy;
import org.testcontainers.dockerclient.TransportConfig;

import java.net.URI;

public class FixedApiVersionDockerStrategy extends DockerClientProviderStrategy {

    private static final String WINDOWS_DOCKER_HOST = "npipe:////./pipe/docker_engine";
    private static final String UNIX_DOCKER_HOST = "unix:///var/run/docker.sock";

    @Override
    public TransportConfig getTransportConfig() {
        return TransportConfig.builder()
                .dockerHost(URI.create(resolveDockerHost()))
                .build();
    }

    private String resolveDockerHost() {
        String configuredDockerHost = System.getenv("DOCKER_HOST");

        if (isWindows()) {
            if (configuredDockerHost != null
                    && !configuredDockerHost.isBlank()
                    && !configuredDockerHost.startsWith("unix://")) {
                return configuredDockerHost;
            }

            return WINDOWS_DOCKER_HOST;
        }

        if (configuredDockerHost != null && !configuredDockerHost.isBlank()) {
            return configuredDockerHost;
        }

        return UNIX_DOCKER_HOST;
    }

    private boolean isWindows() {
        return System.getProperty("os.name")
                .toLowerCase()
                .contains("win");
    }

    @Override
    public String getDescription() {
        return "Cross-platform Docker strategy for Testcontainers";
    }

    @Override
    public int getPriority() {
        return 100;
    }
}