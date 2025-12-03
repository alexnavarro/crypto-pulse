package br.com.alexandrenavarro.crypto_pulse.data

import br.com.alexandrenavarro.crypto_pulse.domain.CoinsRepository
import br.com.alexandrenavarro.crypto_pulse.domain.model.Coin

class CoinRepositoryImpl (private val api: CoinApi): CoinsRepository {

    override suspend fun fetchCoins(): Result<List<Coin>> {
        TODO("Not yet implemented")
    }
}