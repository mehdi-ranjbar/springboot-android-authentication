package com.example.mehdi

import android.animation.ObjectAnimator
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.animation.OvershootInterpolator
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.core.animation.doOnEnd
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.mehdi.navigation.HomeRoute
import com.example.mehdi.navigation.LoginRoute
import com.example.mehdi.navigation.RegisterRoute
import com.example.mehdi.presentation.auth.login.LoginScreen
import com.example.mehdi.presentation.auth.login.components.LoginViewModel
import com.example.mehdi.presentation.auth.register.RegisterScreen
import com.example.mehdi.presentation.auth.register.components.RegisterViewModel
import com.example.mehdi.presentation.auth.session.MainPage
import com.example.mehdi.presentation.auth.session.SessionState
import com.example.mehdi.presentation.auth.session.SessionViewModel
import com.example.mehdi.ui.theme.MehdiTheme
import org.koin.androidx.viewmodel.ext.android.viewModel
import org.koin.compose.viewmodel.koinViewModel

class MainActivity : ComponentActivity() {
    val sessionViewModel : SessionViewModel by viewModel()
    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        splashScreen.apply {
            setKeepOnScreenCondition {
                sessionViewModel.state.value == SessionState.Checking
            }
            setOnExitAnimationListener { screen ->
                val zoomX = ObjectAnimator.ofFloat(
                    screen.iconView,
                    View.SCALE_X,
                    0.1f,
                    0.0f
                )
                zoomX.interpolator = OvershootInterpolator()
                zoomX.duration = 500L
                zoomX.doOnEnd { screen.remove() }

                val zoomY = ObjectAnimator.ofFloat(
                    screen.iconView,
                    View.SCALE_Y,
                    0.1f,
                    0.0f
                )
                zoomY.interpolator = OvershootInterpolator()
                zoomY.duration = 500L
                zoomY.doOnEnd { screen.remove() }

                zoomX.start()
                zoomY.start()
            }
        }

        setContent {
            MehdiTheme {
                val navBack = rememberNavBackStack(HomeRoute)
                val sessionState = sessionViewModel.state.collectAsStateWithLifecycle()
                Scaffold(modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                ) { innerPadding ->
                    Surface(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.primaryContainer,
                        shadowElevation = 4.dp
                    ) {
                        NavDisplay(
                            backStack = navBack,
                            onBack = {
                                if (navBack.size > 1) navBack.removeAt(navBack.lastIndex)
                            },
                            entryProvider = entryProvider {
                                entry<LoginRoute> {
                                    val loginViewmodel: LoginViewModel = koinViewModel()
                                    LoginScreen(
                                        viewModel = loginViewmodel,
                                        registerNavigation = {
                                            navBack.removeAll {
                                                it is RegisterRoute || it is LoginRoute
                                            }
                                            navBack.add(RegisterRoute)
                                        },
                                        onLoginSuccess = {
                                            sessionViewModel.checkSession()
                                            navBack.removeAll {
                                                it is RegisterRoute
                                                it is LoginRoute
                                                it is HomeRoute
                                            }
                                            navBack.add(0, HomeRoute)
                                        }
                                    )
                                }
                                entry<RegisterRoute> {
                                    val registerViewModel: RegisterViewModel = koinViewModel()

                                    RegisterScreen(
                                        viewModel = registerViewModel,
                                        loginNavigation = {
                                            navBack.removeAll {
                                                it is RegisterRoute || it is LoginRoute
                                            }
                                            navBack.add(LoginRoute)
                                        },

                                        onRegisterSuccess = {
                                            sessionViewModel.checkSession()

                                            navBack.removeAll {
                                                it is LoginRoute || it is RegisterRoute || it is HomeRoute
                                            }
                                            navBack.add(0 , HomeRoute)
                                        }
                                    )
                                }


                                entry<HomeRoute> {
                                    MainPage(
                                        loginNavigation = {
                                            navBack.add(LoginRoute)
                                        },
                                        state = sessionState.value,
                                        onLogoutClick = sessionViewModel::logout,
                                        onCheckSession = sessionViewModel::checkSession
                                    )
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}


