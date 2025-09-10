package com.example.cryptoapp.presentation.coin_details

import com.example.cryptoapp.domain.model.CoinDetail

data class CoinDetailsState(

    val isLoading : Boolean = false,
    val coins : CoinDetail? = null,
    val error: String = ""
)
