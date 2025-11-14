package com.example.clickbehavior

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.clickbehavior.data.LemonTextAndImage
import kotlin.random.Random

@Composable
fun LemonApp(
    modifier: Modifier = Modifier
) {
    var step by remember { mutableStateOf(1) }
    var squeezeLimit by remember { mutableStateOf(0) }
    var squeezes by remember { mutableStateOf(0) }

    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        val (textId, imageId, contentDescId) = when (step) {
            1 -> Triple(
                R.string.lemon_select,
                R.drawable.lemon_tree,
                R.string.lemon_tree_content_description
            )
            2 -> Triple(
                R.string.lemon_squeeze,
                R.drawable.lemon_squeeze,
                R.string.lemon_content_description
            )
            3 -> Triple(
                R.string.lemon_drink,
                R.drawable.lemon_drink,
                R.string.lemonade_content_description
            )
            else -> Triple(
                R.string.lemon_empty_glass,
                R.drawable.lemon_restart,
                R.string.empty_glass_content_description
            )
        }

        LemonTextAndImage(
            text = stringResource(textId),
            image = imageId,
            contentDescription = stringResource(contentDescId),
            onImageClick = {
                when (step) {
                    1 -> {
                        step = 2
                        squeezeLimit = Random.nextInt(2, 5)
                        squeezes = 0
                    }
                    2 -> {
                        squeezes++
                        if (squeezes >= squeezeLimit) {
                            step = 3
                        }
                    }
                    3 -> {
                        step = 4
                    }
                    4 -> {
                        step = 1
                    }
                }
            }
        )
    }
}