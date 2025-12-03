package br.com.alexandrenavarro.crypto_pulse.domain.model

sealed class CryptoPulseError {
    data object NetworkError: CryptoPulseError()
    data class ServerError(val code: Int): CryptoPulseError()
    data object UnknownError: CryptoPulseError()
}