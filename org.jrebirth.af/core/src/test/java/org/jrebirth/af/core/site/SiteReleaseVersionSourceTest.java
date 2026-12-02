package org.jrebirth.af.core.site;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.junit.jupiter.api.Test;

class SiteReleaseVersionSourceTest {

    private static final Pattern LATEST_RELEASE = Pattern.compile(
            "<jrebirth\\.latest\\.release\\.version>([^<]+)</jrebirth\\.latest\\.release\\.version>");
    private static final Pattern AF_PROJECT_VERSION = Pattern.compile(
            "<artifactId>af</artifactId>\\s*<version>([^<]+)</version>");

    @Test
    void homePageUsesLatestReleaseForDownloadsNotProjectVersion() throws Exception {
        Path afRoot = resolveAfReactorRoot();
        String pom = Files.readString(afRoot.resolve("pom.xml"));
        String release = extractLatestRelease(pom);
        String projectVersion = extractAfProjectVersion(pom);

        assertFalse(release.contains("SNAPSHOT"), "latest.release must be a Central release, not SNAPSHOT");
        if (projectVersion.contains("SNAPSHOT")) {
            assertNotEquals(release, projectVersion.strip());
        }

        String homeVm = Files.readString(afRoot.resolve("src/site/xdoc/index.xml.vm"));
        assertTrue(homeVm.contains("JrebirthLatestReleaseVersion"), "home must bind Velocity-safe release property");
        assertTrue(homeVm.contains("downloads/jrebirth-ai-kit-${jrRelease}.zip"));
        assertFalse(homeVm.contains("downloads/jrebirth-ai-kit-${project.version}.zip"));
        assertTrue(homeVm.contains("Dev ${jrDev}"));

        List<String> modules = Files.readAllLines(afRoot.resolve("src/site/framework-release-modules.txt"));
        assertFalse(modules.isEmpty(), "framework-release-modules.txt must list Central artifacts");
    }

    private static String extractLatestRelease(String pom) {
        Matcher m = LATEST_RELEASE.matcher(pom);
        assertTrue(m.find(), "jrebirth.latest.release.version missing in pom");
        return m.group(1).trim();
    }

    private static String extractAfProjectVersion(String pom) {
        Matcher m = AF_PROJECT_VERSION.matcher(pom);
        assertTrue(m.find(), "af version missing in pom");
        return m.group(1).trim();
    }

    private static Path resolveAfReactorRoot() {
        String afRootProp = System.getProperty("jrebirth.af.root");
        if (afRootProp != null) {
            Path root = Path.of(afRootProp).toAbsolutePath().normalize();
            if (Files.isRegularFile(root.resolve("src/assembly/ai-kit.xml"))) {
                return root;
            }
        }
        String multiModule = System.getProperty("maven.multiModuleProjectDirectory");
        if (multiModule != null) {
            Path root = Path.of(multiModule).toAbsolutePath().normalize();
            if (Files.isRegularFile(root.resolve("src/assembly/ai-kit.xml"))) {
                return root;
            }
        }
        for (Path dir = Path.of("").toAbsolutePath().normalize(); dir != null; dir = dir.getParent()) {
            if (Files.isRegularFile(dir.resolve("src/assembly/ai-kit.xml"))) {
                return dir;
            }
        }
        throw new IllegalStateException("Cannot locate org.jrebirth.af root (src/assembly/ai-kit.xml)");
    }
}