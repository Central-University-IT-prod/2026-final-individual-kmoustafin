package com.teils.detekt.rules

import com.teils.detekt.rules.rules.MaxLinesLimitRule
import com.teils.detekt.rules.rules.PublicNonAbstractClassesRule
import io.gitlab.arturbosch.detekt.api.Config
import io.gitlab.arturbosch.detekt.api.RuleSet
import io.gitlab.arturbosch.detekt.api.RuleSetProvider

internal class CustomRuleSetProvider : RuleSetProvider {

    override val ruleSetId = "custom-rules"

    override fun instance(config: Config) = RuleSet(
        id = ruleSetId,
        rules = listOf(
            MaxLinesLimitRule(config),
            PublicNonAbstractClassesRule(config),
        )
    )
}