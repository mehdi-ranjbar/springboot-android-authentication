package com.example.mehdi.presentation.auth.session

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Login
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Login
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainPage(
    modifier: Modifier = Modifier,
    viewModel: SessionViewModel,
    onLogoutClick: () -> Unit,
    onCheckSession: () -> Unit,
    loginNavigation: () -> Unit
) {
    var menuExpanded by remember { mutableStateOf(false) }
    val state = viewModel.state.collectAsStateWithLifecycle().value
    val snackBarHostState = remember { SnackbarHostState() }

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {

        LaunchedEffect(viewModel) {
            viewModel.events.collect { event ->
                when(event){
                    is SessionEvent.ShowSnackBar -> snackBarHostState.showSnackbar(event.message)
                }
            }
        }

        Scaffold(
            modifier = modifier.fillMaxSize(),
            containerColor = MaterialTheme.colorScheme.surface,
            snackbarHost = {
                SnackbarHost(
                    hostState = snackBarHostState
                )
            },
            topBar = {
                TopAppBar(
                    title = { Text("صفحه اصلی") },
                    actions = {
                        Box {
                            IconButton(
                                onClick = { menuExpanded = true },
                                enabled = state != SessionState.Checking
                            ) {
                                if (state is SessionState.Authenticated) {
                                    val initial = (state.user.name?.takeIf { it.isNotBlank() }
                                        ?: state.user.username)
                                        .firstOrNull()?.uppercase() ?: "؟"

                                    Box(
                                        modifier = Modifier
                                            .size(36.dp)
                                            .clip(CircleShape)
                                            .background(MaterialTheme.colorScheme.primaryContainer),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = initial,
                                            style = MaterialTheme.typography.titleMedium,
                                            color = MaterialTheme.colorScheme.onPrimaryContainer
                                        )
                                    }
                                } else {
                                    Icon(
                                        imageVector = Icons.Default.AccountCircle,
                                        contentDescription = "منوی حساب",
                                        modifier = Modifier.size(32.dp)
                                    )
                                }
                            }

                            DropdownMenu(
                                expanded = menuExpanded,
                                onDismissRequest = { menuExpanded = false },
                                modifier = Modifier.width(240.dp),
                                shape = RoundedCornerShape(16.dp),
                                tonalElevation = 4.dp,
                                shadowElevation = 8.dp,
                                containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                            ) {
                                when (state) {
                                    is SessionState.Authenticated -> {
                                        val user = state.user
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(horizontal = 16.dp, vertical = 12.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            val displayName = user.name
                                                ?.takeIf { it.isNotBlank() }
                                                ?: user.username

                                            Box(
                                                modifier = Modifier
                                                    .size(44.dp)
                                                    .clip(CircleShape)
                                                    .background(MaterialTheme.colorScheme.primaryContainer),
                                                contentAlignment = Alignment.Center
                                            ) {
                                                Text(
                                                    text = displayName.firstOrNull()?.uppercase() ?: "؟",
                                                    style = MaterialTheme.typography.titleLarge,
                                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                                )
                                            }

                                            Spacer(Modifier.width(12.dp))

                                            Column {
                                                Text(
                                                    text = displayName,
                                                    style = MaterialTheme.typography.titleSmall,
                                                    maxLines = 1,
                                                    overflow = TextOverflow.Ellipsis
                                                )
                                                Text(
                                                    text = "@${user.username}",
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                    maxLines = 1,
                                                    overflow = TextOverflow.Ellipsis
                                                )
                                            }
                                        }

                                        HorizontalDivider(
                                            modifier = Modifier.padding(horizontal = 12.dp),
                                            color = MaterialTheme.colorScheme.outlineVariant
                                        )

                                        DropdownMenuItem(
                                            text = {
                                                Text(
                                                    text = "خروج از حساب",
                                                    color = MaterialTheme.colorScheme.error
                                                )
                                            },
                                            leadingIcon = {
                                                Icon(
                                                    imageVector = Icons.AutoMirrored.Filled.Logout,
                                                    contentDescription = null,
                                                    tint = MaterialTheme.colorScheme.error
                                                )
                                            },
                                            onClick = {
                                                menuExpanded = false
                                                onLogoutClick()
                                            },
                                            modifier = Modifier.padding(top = 4.dp)
                                        )
                                    }

                                    SessionState.UnAuthenticated -> {
                                        DropdownMenuItem(
                                            text = { Text("ورود به حساب") },
                                            leadingIcon = {
                                                Icon(
                                                    imageVector = Icons.AutoMirrored.Filled.Login,
                                                    contentDescription = null
                                                )
                                            },
                                            onClick = {
                                                menuExpanded = false
                                                loginNavigation()
                                            }
                                        )
                                    }

                                    SessionState.AuthenticationFailed -> {
                                        DropdownMenuItem(
                                            text = { Text("تلاش مجدد برای بررسی حساب") },
                                            leadingIcon = {
                                                Icon(
                                                    imageVector = Icons.Default.Refresh,
                                                    contentDescription = null
                                                )
                                            },
                                            onClick = {
                                                menuExpanded = false
                                                onCheckSession()
                                            }
                                        )
                                    }

                                    SessionState.Checking -> Unit
                                }
                            }
                        }
                    }
                )
            }

        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "خوش آمدید",
                        style = MaterialTheme.typography.headlineMedium
                    )

                    Spacer(Modifier.height(8.dp))

                    Text(
                        text = when (state) {
                            is SessionState.Authenticated -> "از دیدن دوباره‌تان خوشحالیم."
                            SessionState.UnAuthenticated -> "برای استفاده از امکانات حساب، وارد شوید."
                            SessionState.AuthenticationFailed -> "وضعیت حساب مشخص نشد. دوباره تلاش کنید."
                            SessionState.Checking -> "در حال بررسی وضعیت حساب…"
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
