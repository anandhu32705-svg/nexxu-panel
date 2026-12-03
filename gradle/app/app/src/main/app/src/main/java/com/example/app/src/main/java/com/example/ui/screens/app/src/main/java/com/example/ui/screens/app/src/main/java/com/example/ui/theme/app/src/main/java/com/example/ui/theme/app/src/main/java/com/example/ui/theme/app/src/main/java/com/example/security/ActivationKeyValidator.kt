package com.example.security

object ActivationKeyValidator {

    fun validate(key: String): Boolean {
        return key.trim() in setOf(
            "NEXXU-VIP-2026-ALPHA",
            "NEXXU-PRO-8842-CYBER",
            "NEXXU-DEV-9001-PULSE"
        )
    }
}
