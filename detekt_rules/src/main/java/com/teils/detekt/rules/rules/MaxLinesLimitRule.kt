package com.teils.detekt.rules.rules

import io.gitlab.arturbosch.detekt.api.CodeSmell
import io.gitlab.arturbosch.detekt.api.Config
import io.gitlab.arturbosch.detekt.api.Debt
import io.gitlab.arturbosch.detekt.api.Entity
import io.gitlab.arturbosch.detekt.api.Issue
import io.gitlab.arturbosch.detekt.api.Rule
import io.gitlab.arturbosch.detekt.api.Severity
import org.jetbrains.kotlin.psi.KtFile

internal class MaxLinesLimitRule(config: Config = Config.empty) : Rule(config) {

    companion object {
        private const val MAX_LINES = 150
    }

    override val issue = Issue(
        id = "MaxLinesLimit",
        severity = Severity.Style,
        description = "Kotlin files should not exceed $MAX_LINES lines",
        debt = Debt.FIVE_MINS
    )

    override fun visitKtFile(file: KtFile) {
        super.visitKtFile(file)

        val lineCount = file.text.lines().size

        if (lineCount > MAX_LINES) {
            report(
                CodeSmell(
                    issue = issue,
                    entity = Entity.from(file),
                    message = "File has $lineCount lines, which exceeds the maximum allowed $MAX_LINES lines"
                )
            )
        }
    }
}