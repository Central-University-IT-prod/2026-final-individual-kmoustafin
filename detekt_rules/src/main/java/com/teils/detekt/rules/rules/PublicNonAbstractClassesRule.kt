package com.teils.detekt.rules.rules

import io.gitlab.arturbosch.detekt.api.CodeSmell
import io.gitlab.arturbosch.detekt.api.Config
import io.gitlab.arturbosch.detekt.api.Debt
import io.gitlab.arturbosch.detekt.api.Entity
import io.gitlab.arturbosch.detekt.api.Issue
import io.gitlab.arturbosch.detekt.api.Rule
import io.gitlab.arturbosch.detekt.api.Severity
import org.jetbrains.kotlin.lexer.KtTokens
import org.jetbrains.kotlin.psi.KtClass

internal class PublicNonAbstractClassesRule(config: Config = Config.empty) : Rule(config) {

    override val issue = Issue(
        id = "PublicNonAbstractClasses",
        severity = Severity.Style,
        description = "Non-abstract classes should not be public.",
        debt = Debt.TEN_MINS
    )

    override fun visitClass(klass: KtClass) {
        super.visitClass(klass)

        if (!klass.isAbstract() && !klass.isInterface() && klass.isTopLevel() && klass.isPublic()) {
            report(
                CodeSmell(
                    issue = issue,
                    entity = Entity.from(klass),
                    message = "Non-abstract class '${klass.name}' should not be public."
                )
            )
        }
    }

    private fun KtClass.isPublic(): Boolean {
        val modifierList = this.modifierList
        return modifierList == null || modifierList.hasModifier(KtTokens.PUBLIC_KEYWORD)
    }

    private fun KtClass.isAbstract(): Boolean {
        return this.modifierList?.hasModifier(KtTokens.ABSTRACT_KEYWORD) == true
    }
}