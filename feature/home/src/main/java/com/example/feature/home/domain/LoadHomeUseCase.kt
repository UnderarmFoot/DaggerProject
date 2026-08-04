package com.example.feature.home.domain

import javax.inject.Inject

class LoadHomeUseCase @Inject constructor(
    private val homeRepository: HomeRepository
) {
    operator fun invoke(): HomeResult {
        return homeRepository.loadHome()
    }
}
