package com.adam.superheroes

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.adam.superheroes.model1.Hero
import com.adam.superheroes.model1.HeroesRepository

@Composable
fun HeroesScreen(modifier: Modifier = Modifier) {
    // Pass the modifier down so padding from Scaffold is applied
    SuperheroList(modifier = modifier)
}

@Composable
fun SuperheroList(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(4.dp)
    ) {
        items(HeroesRepository.heroes) { hero ->
            HeroCard(hero = hero)
        }
    }
}

@Composable
fun HeroCard(hero: Hero) {
    Card(
        modifier = Modifier
            .padding(8.dp)
            .height(100.dp),
        elevation = CardDefaults.cardElevation(2.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Column with text goes first (left side)
            Column(
                modifier = Modifier.weight(1f) // take remaining space
            ) {
                Text(
                    text = stringResource(id = hero.nameRes),
                    style = MaterialTheme.typography.displaySmall
                )
                Text(
                    text = stringResource(id = hero.descriptionRes),
                    style = MaterialTheme.typography.bodyLarge
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            // Image on the right side
            Image(
                painter = painterResource(id = hero.imageRes),
                contentDescription = stringResource(id = hero.nameRes),
                modifier = Modifier
                    .size(120.dp) // make image bigger
                    .clip(RoundedCornerShape(12.dp))
            )
        }
    }
}