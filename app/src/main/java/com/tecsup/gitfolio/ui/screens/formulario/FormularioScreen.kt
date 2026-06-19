package com.tecsup.gitfolio.ui.screens.formulario

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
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
fun FormularioScreen(
    repoId:   Int?,
    onVolver: () -> Unit,
    vm: FormularioViewModel = viewModel()
) {
    val state by vm.uiState.collectAsState()
    val esEdicion = repoId != null

    LaunchedEffect(repoId) {
        if (repoId != null) vm.cargarParaEditar(repoId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (esEdicion) "Editar repositorio" else "Agregar repositorio") },
                navigationIcon = {
                    IconButton(onClick = onVolver) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Volver")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Campo de búsqueda en GitHub
            Text("Buscar en GitHub", style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold)

            OutlinedTextField(
                value         = state.queryBusqueda,
                onValueChange = vm::onQueryChange,
                label         = { Text("Nombre del repositorio") },
                modifier      = Modifier.fillMaxWidth(),
                singleLine    = true,
                trailingIcon  = {
                    if (state.buscando) CircularProgressIndicator(modifier = Modifier.size(20.dp))
                }
            )

            // Error de búsqueda
            if (state.errorBusqueda.isNotBlank()) {
                Text(
                    state.errorBusqueda,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            // Sugerencias de la API
            if (state.sugerencias.isNotEmpty()) {
                Card(modifier = Modifier.fillMaxWidth()) {
                    LazyColumn(modifier = Modifier.heightIn(max = 240.dp)) {
                        items(state.sugerencias) { dto ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { vm.seleccionarSugerencia(dto) }
                                    .padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                AsyncImage(
                                    model             = dto.owner.avatarUrl,
                                    contentDescription = dto.owner.login,
                                    modifier          = Modifier.size(36.dp)
                                )
                                Spacer(Modifier.width(10.dp))
                                Column {
                                    Text(dto.fullName,
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.SemiBold)
                                    Text("⭐ ${dto.stars}  •  ${dto.language ?: ""}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                            HorizontalDivider()
                        }
                    }
                }
            }

            HorizontalDivider()
            Text("Datos del repositorio", style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold)

            // Campos manuales
            OutlinedTextField(
                value         = state.nombre,
                onValueChange = vm::onNombreChange,
                label         = { Text("Nombre (owner/repo) *") },
                modifier      = Modifier.fillMaxWidth(),
                singleLine    = true
            )
            OutlinedTextField(
                value         = state.descripcion,
                onValueChange = vm::onDescripcionChange,
                label         = { Text("Descripción") },
                modifier      = Modifier.fillMaxWidth(),
                maxLines      = 3
            )

            // Selector de estado
            Text("Estado de progreso", style = MaterialTheme.typography.bodyMedium)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                com.tecsup.gitfolio.data.model.RepoGuardado.Estado.todos.forEach { est ->
                    FilterChip(
                        selected = state.estado == est,
                        onClick  = { vm.onEstadoChange(est) },
                        label    = { Text(est) }
                    )
                }
            }

            OutlinedTextField(
                value         = state.notas,
                onValueChange = vm::onNotasChange,
                label         = { Text("Notas personales") },
                modifier      = Modifier.fillMaxWidth(),
                maxLines      = 4
            )

            if (state.error.isNotBlank()) {
                Text(state.error, color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall)
            }

            Button(
                onClick  = { vm.guardar(repoId) { onVolver() } },
                enabled  = !state.guardando,
                modifier = Modifier.fillMaxWidth()
            ) {
                if (state.guardando) {
                    CircularProgressIndicator(modifier = Modifier.size(20.dp),
                        color = MaterialTheme.colorScheme.onPrimary)
                } else {
                    Text(if (esEdicion) "Guardar cambios" else "Agregar repositorio")
                }
            }
        }
    }
}