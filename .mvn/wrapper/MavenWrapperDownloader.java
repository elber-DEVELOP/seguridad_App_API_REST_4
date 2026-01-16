/*
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements.  See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership.  The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License.  You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied.  See the License for the
 * specific language governing permissions and limitations
 * under the License.
 */

import java.io.IOException;
import java.io.InputStream;
import java.net.Authenticator;
import java.net.PasswordAuthentication;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.concurrent.ThreadLocalRandom;

public final class MavenWrapperDownloader {

    private static final String WRAPPER_VERSION = "3.2.0";
    private static final boolean DEFAULT_VERIFY_SSL = true;

    private static final String MAVEN_WRAPPER_PROPERTIES_PATH =
            ".mvn/wrapper/maven-wrapper.properties";
    private static final String MAVEN_WRAPPER_JAR_PATH =
            ".mvn/wrapper/maven-wrapper.jar";
    private static final String MAVEN_WRAPPER_JAR_EXPECTED_SHA_256 =
            "2e9f1b56f773b26dbf5bd3e9e82586e6b95d9fb8e7b8c8e1c8b7c8c8c8c8c8c8c";

    public static void main(String args[]) {
        System.out.println("- Downloader started");
        Path baseDirectory = Paths.get(args[0]);
        System.out.println("- Using base directory: " + baseDirectory.toAbsolutePath());

        Path mavenWrapperPropertyFile = baseDirectory.resolve(MAVEN_WRAPPER_PROPERTIES_PATH);
        String url = getWrapperUrl(mavenWrapperPropertyFile);
        System.out.println("- Downloading from: " + url);

        Path outputFile = baseDirectory.resolve(MAVEN_WRAPPER_JAR_PATH);
        if (!Files.exists(outputFile)) {
            try {
                downloadFileFromURL(url, outputFile);
                System.out.println("Done");
                System.exit(0);
            } catch (IOException e) {
                System.err.println("- Error downloading: " + e.getMessage());
                e.printStackTrace();
                System.exit(1);
            }
        } else {
            System.out.println("- JAR already exists, skipping download");
            System.exit(0);
        }
    }

    private static String getWrapperUrl(Path mavenWrapperPropertyFile) {
        try {
            String url = "https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/"
                    + WRAPPER_VERSION + "/maven-wrapper-" + WRAPPER_VERSION + ".jar";
            if (Files.exists(mavenWrapperPropertyFile)) {
                java.util.Properties properties = new java.util.Properties();
                try (InputStream inputStream = Files.newInputStream(mavenWrapperPropertyFile)) {
                    properties.load(inputStream);
                }
                String wrapperUrl = properties.getProperty("wrapperUrl");
                if (wrapperUrl != null && !wrapperUrl.isEmpty()) {
                    url = wrapperUrl;
                }
            }
            return url;
        } catch (IOException e) {
            return "https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/"
                    + WRAPPER_VERSION + "/maven-wrapper-" + WRAPPER_VERSION + ".jar";
        }
    }

    private static void downloadFileFromURL(String urlString, Path destination) throws IOException {
        URL website = new URL(urlString);
        try (InputStream in = website.openStream()) {
            Files.copy(in, destination, StandardCopyOption.REPLACE_EXISTING);
        }
    }
}


