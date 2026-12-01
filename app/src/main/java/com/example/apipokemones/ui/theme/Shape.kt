package com.example.apipokemones.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

val PokeTrainerShapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp),   // OutlinedTextField
    small = RoundedCornerShape(8.dp),        // TypeChip
    medium = RoundedCornerShape(12.dp),      // Cards (PokemonCard, TrainerCard)
    large = RoundedCornerShape(16.dp),       // FAB / Diálogos
    extraLarge = RoundedCornerShape(28.dp),
)
