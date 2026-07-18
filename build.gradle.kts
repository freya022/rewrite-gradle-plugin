plugins {
    id("java")
    alias(libs.plugins.openrewrite)
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

rewrite {
    failOnDryRunResults = true
    throwOnParseFailures = true

    activeRecipe("org.example.TestRecipe")

    exclusion("*.kts", "**/*.kts", "**/*.kt")
}

dependencies {
    // OpenRewrite
    rewrite(platform(libs.openrewrite.bom))

    // Needed for rewrite gradle tasks
    rewrite("org.openrewrite.recipe:rewrite-static-analysis")
    rewrite("org.example:recipes")
}
