package br.com.alexandrenavarro.crypto_pulse.domain

import br.com.alexandrenavarro.crypto_pulse.domain.model.Coin

interface CoinsRepository {

   suspend fun fetchCoins(): Result<List<Coin>>
}