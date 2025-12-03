package br.com.alexandrenavarro.crypto_pulse.data

import br.com.alexandrenavarro.crypto_pulse.domain.model.Coin
import retrofit2.Response
import retrofit2.http.GET

interface CoinApi {

    @GET("/coins/markets?vs_currency=usd&order=market_cap_desc&per_page=20&page=1")
    suspend fun fetchCoins(): Response<List<Coin>>
}