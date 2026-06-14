package com.example.webrestdemoproject.data

import java.nio.charset.StandardCharsets
import java.util.Base64
import javax.crypto.Mac
import javax.crypto.spec.SecretKeySpec

object DemoJwtProvider {
    private const val SECRET = "mobil-programlama-rest-demo-secret"
    private const val ISSUER = "rest-demo-mobile-app"
    private const val AUDIENCE = "rest-demo-api"

    @Volatile
    private var currentDetails: JwtTokenDetails = createToken(
        subject = "student-42",
        role = "mobile-programming-student",
        ttlSeconds = 60 * 60
    )

    fun currentToken(): String = currentDetails.token

    fun currentTokenDetails(): JwtTokenDetails = currentDetails

    fun refreshToken(
        subject: String = "student-42",
        role: String = "mobile-programming-student",
        ttlSeconds: Long = 60 * 60
    ): JwtTokenDetails {
        currentDetails = createToken(subject, role, ttlSeconds)
        return currentDetails
    }

    private fun createToken(
        subject: String,
        role: String,
        ttlSeconds: Long
    ): JwtTokenDetails {
        val issuedAt = System.currentTimeMillis() / 1000
        val expiresAt = issuedAt + ttlSeconds
        val headerJson = """{"alg":"HS256","typ":"JWT"}"""
        val payloadJson = """{"sub":"$subject","role":"$role","iss":"$ISSUER","aud":"$AUDIENCE","iat":$issuedAt,"exp":$expiresAt}"""

        val encodedHeader = base64Url(headerJson.toByteArray(StandardCharsets.UTF_8))
        val encodedPayload = base64Url(payloadJson.toByteArray(StandardCharsets.UTF_8))
        val signingInput = "$encodedHeader.$encodedPayload"
        val signature = hmacSha256(signingInput)

        return JwtTokenDetails(
            token = "$signingInput.$signature",
            headerJson = headerJson,
            payloadJson = payloadJson,
            issuedAtEpochSeconds = issuedAt,
            expiresAtEpochSeconds = expiresAt
        )
    }

    private fun hmacSha256(data: String): String {
        val mac = Mac.getInstance("HmacSHA256")
        val key = SecretKeySpec(SECRET.toByteArray(StandardCharsets.UTF_8), "HmacSHA256")
        mac.init(key)
        return base64Url(mac.doFinal(data.toByteArray(StandardCharsets.UTF_8)))
    }

    private fun base64Url(bytes: ByteArray): String {
        return Base64.getUrlEncoder()
            .withoutPadding()
            .encodeToString(bytes)
    }
}
