package com.example.model

import androidx.compose.runtime.Immutable

@Immutable
data class StrokePoint(
    val x: Float,
    val y: Float
)

@Immutable
data class CharacterStrokeData(
    val character: String,
    val strokes: List<List<StrokePoint>>
)
