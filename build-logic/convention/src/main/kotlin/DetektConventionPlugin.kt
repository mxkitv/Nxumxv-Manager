import io.gitlab.arturbosch.detekt.extensions.DetektExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.getByType

class DetektConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        pluginManager.apply("io.gitlab.arturbosch.detekt")

        val libs = extensions.getByType<VersionCatalogsExtension>().named("libs")

        extensions.configure<DetektExtension> {
            buildUponDefaultConfig = true
            allRules = false

            config.setFrom(files(rootProject.layout.projectDirectory.file("config/detekt/detekt.yml")))

            autoCorrect = false
        }

        dependencies {
            add("detektPlugins", libs.findLibrary("detekt-formatting").get())
        }

        tasks.named("check").configure { dependsOn("detekt") }
    }
}