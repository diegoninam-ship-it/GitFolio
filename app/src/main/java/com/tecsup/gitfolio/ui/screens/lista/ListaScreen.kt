package com.tecsup.gitfolio.ui.screens.lista

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.tecsup.gitfolio.data.model.RepoGuardado

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaScreen(
    onNuevoRepo:    () -> Unit,
    onVerDetalle:   (Int) -> Unit,
    onEstadisticas: () -> Unit,
    vm: ListaViewModel = viewModel()
) {
    val state by vm.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("GitFolio", fontWeight = FontWeight.Bold) },
                actions = {
                    IconButton(onClick = onEstadisticas) {
                        Icon(Icons.Default.BarChart, contentDescription = "Estadísticas")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onNuevoRepo) {
                Icon(Icons.Default.Add, contentDescription = "Agregar repositorio")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            // Filtros por estado
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    FilterChip(
                        selected = state.filtroEstado == null,
                        onClick  = { vm.filtrarPorEstado(null) },
                        label    = { Text("Todos") }
                    )
                }
                items(RepoGuardado.Estado.todos) { estado ->
                    FilterChip(
                        selected = state.filtroEstado == estado,
                        onClick  = { vm.filtrarPorEstado(estado) },
                        label    = { Text(estado) }
                    )
                }
            }

            when {
                state.cargando -> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }
                state.repos.isEmpty() -> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(
                            text  = "No hay repositorios guardados.\nPresiona + para agregar uno.",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                else -> {
                    LazyColumn(
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(state.repos, key = { it.id }) { repo ->
                            RepoCard(
                                repo      = repo,
                                onClick   = { onVerDetalle(repo.id) },
                                onEliminar = { vm.eliminar(repo.id) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun RepoCard(
    repo: RepoGuardado,
    onClick: () -> Unit,
    onEliminar: () -> Unit
) {
    var confirmarEliminar by remember { mutableStateOf(false) }

    Card(
        onClick   = onClick,
        modifier  = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Avatar del owner
            AsyncImage(
                model             = repo.avatarUrl,
                contentDescription = repo.owner,
                modifier          = Modifier.size(48.dp)
            )
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text  = repo.nombre,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold
                )
                if (repo.descripcion.isNotBlank()) {
                    Text(
                        text  = repo.descripcion,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2
                    )
                }
                Spacer(Modifier.height(4.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    // Badge de estado
                    SuggestionChip(
                        onClick = {},
                        label   = { Text(repo.estado, style = MaterialTheme.typography.labelSmall) }
                    )
                    // Lenguaje
                    repo.lenguaje?.let {
                        SuggestionChip(
                            onClick = {},
                            label   = { Text(it, style = MaterialTheme.typography.labelSmall) }
                        )
                    }
                }
            }
            IconButton(onClick = { confirmarEliminar = true }) {
                Icon(
                    Icons.Default.Delete,
                    contentDescription = "Eliminar",
                    tint = MaterialTheme.colorScheme.error
                )
            }
        }
    }

    if (confirmarEliminar) {
        AlertDialog(
            onDismissRequest = { confirmarEliminar = false },
            title   = { Text("Eliminar repositorio") },
            text    = { Text("¿Deseas eliminar \"${repo.nombre}\"?") },
            confirmButton = {
                TextButton(onClick = { confirmarEliminar = false; onEliminar() }) {
                    Text("Eliminar", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { confirmarEliminar = false }) {
                    Text("Cancelar")
                }
            }
        )
    }
}