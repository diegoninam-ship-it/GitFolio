package com.tecsup.gitfolio.ui.screens.detalle

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalleScreen(
    repoId:   Int,
    onEditar: () -> Unit,
    onVolver: () -> Unit,
    vm: DetalleViewModel = viewModel()
) {
    val state by vm.uiState.collectAsState()

    LaunchedEffect(repoId) { vm.cargar(repoId) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(state.repo?.nombre ?: "Detalle") },
                navigationIcon = {
                    IconButton(onClick = onVolver) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Volver")
                    }
                },
                actions = {
                    IconButton(onClick = onEditar) {
                        Icon(Icons.Default.Edit, "Editar")
                    }
                }
            )
        }
    ) { padding ->
        when {
            state.cargando -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
            state.error.isNotBlank() -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(state.error, color = MaterialTheme.colorScheme.error)
                }
            }
            state.repo != null -> {
                val repo = state.repo!!
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Header con avatar
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        AsyncImage(
                            model             = repo.avatarUrl,
                            contentDescription = repo.owner,
                            modifier          = Modifier.size(64.dp)
                        )
                        Spacer(Modifier.width(16.dp))
                        Column {
                            Text(
                                repo.nombre,
                                style      = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                repo.owner,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    // Descripción
                    if (repo.descripcion.isNotBlank()) {
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Text(
                                text     = repo.descripcion,
                                modifier = Modifier.padding(16.dp),
                                style    = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }

                    // Métricas
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        AssistChip(
                            onClick = {},
                            label   = { Text("⭐ ${repo.estrellas}") }
                        )
                        repo.lenguaje?.let {
                            AssistChip(onClick = {}, label = { Text(it) })
                        }
                        SuggestionChip(
                            onClick = {},
                            label   = { Text(repo.estado) }
                        )
                    }

                    // Notas personales
                    Text(
                        "Notas personales",
                        style      = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold
                    )
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text     = repo.notas.ifBlank { "Sin notas aún." },
                            modifier = Modifier.padding(16.dp),
                            style    = MaterialTheme.typography.bodyMedium,
                            color    = if (repo.notas.isBlank())
                                MaterialTheme.colorScheme.onSurfaceVariant
                            else MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}