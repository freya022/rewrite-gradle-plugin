rootProject.name = "OpenRewriteIssues"

includeBuild("recipes") {
    dependencySubstitution {
        substitute(module("org.example:recipes")).using(project(":"))
    }
}
