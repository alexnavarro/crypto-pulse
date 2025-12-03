package br.com.alexandrenavarro.crypto_pulse.data

import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Test

class CoinRepositoryImplTest {

    private val coinApi: CoinApi = mockk()

    @Test
    fun `given fetch call is called when there is a network error then return error`() = runTest {
        coEvery { coinApi.fetchCoins() } throws Exception()

        val sut = CoinRepositoryImpl(coinApi)
        val result = sut.fetchCoins()
        assert(result.isFailure)
    }
}