import io.gitlab.arturbosch.detekt.Detekt
import io.gitlab.arturbosch.detekt.extensions.DetektExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.getByType
import org.gradle.kotlin.dsl.withType

class DetektConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        pluginManager.apply("io.gitlab.arturbosch.detekt")

        val libs = extensions.getByType<VersionCatalogsExtension>().named("libs")

        extensions.configure<DetektExtension> {
            buildUponDefaultConfig = true
            allRules = false

            ignoreFailures = false

            config.setFrom(files(rootProject.layout.projectDirectory.file("config/detekt/detekt.yml")))

            autoCorrect = false
        }

        dependencies {
            add("detektPlugins", libs.findLibrary("detekt-formatting").get())
        }

        tasks.withType<Detekt>().configureEach {
            exclude("**/build/**", "**/generated/**")
            mustRunAfter("preBuild", "assemble", "build", "check", "test", "lint")
        }

        fun finalizeWithDetekt(vararg taskNames: String) {
            taskNames.forEach { name ->
                tasks.matching { it.name == name }.configureEach {
                    finalizedBy(tasks.named("detekt"))
                }
            }
        }

        finalizeWithDetekt("build", "check", "test")

        pluginManager.withPlugin("com.android.application") {
            finalizeWithDetekt("preBuild", "assemble", "assembleDebug", "assembleRelease", "bundle", "installDebug")
        }
        pluginManager.withPlugin("com.android.library") {
            finalizeWithDetekt("preBuild", "assemble", "assembleDebug", "assembleRelease")
        }

        pluginManager.withPlugin("org.jetbrains.kotlin.jvm") {
            finalizeWithDetekt("build", "check", "test")
        }
    }
}