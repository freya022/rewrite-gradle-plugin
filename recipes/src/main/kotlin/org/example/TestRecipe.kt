package org.example

import org.openrewrite.ExecutionContext
import org.openrewrite.NlsRewrite
import org.openrewrite.Recipe
import org.openrewrite.TreeVisitor
import org.openrewrite.java.JavaIsoVisitor
import java.time.Duration

class TestRecipe : Recipe() {
    override fun getDisplayName(): @NlsRewrite.DisplayName String {
        return "Test"
    }

    override fun getDescription(): @NlsRewrite.Description String {
        return "Test"
    }

    override fun getEstimatedEffortPerOccurrence(): Duration {
        return Duration.ofSeconds(1)
    }

    override fun getVisitor(): TreeVisitor<*, ExecutionContext> {
        println("$javaClass => ${System.identityHashCode(javaClass)}")
        println("${javaClass.classLoader} => ${System.identityHashCode(javaClass.classLoader)}")
        println("${javaClass.classLoader.javaClass.protectionDomain.codeSource.location} => ${System.identityHashCode(javaClass.classLoader.javaClass)}")

        println("Test 1")
        println()
        return object : JavaIsoVisitor<ExecutionContext>() {

        }
    }
}
