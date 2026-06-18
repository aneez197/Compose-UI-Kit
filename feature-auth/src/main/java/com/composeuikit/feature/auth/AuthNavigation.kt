package com.composeuikit.feature.auth

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation

fun NavGraphBuilder.authGraph(
    navController: NavHostController,
    onAuthComplete: () -> Unit,
) {
    navigation(startDestination = AuthRoutes.SPLASH, route = "auth") {
        composable(AuthRoutes.SPLASH) {
            SplashScreen(onFinished = { navController.navigate(AuthRoutes.ONBOARDING) { popUpTo(AuthRoutes.SPLASH) { inclusive = true } } })
        }
        composable(AuthRoutes.ONBOARDING) {
            OnboardingScreen(
                onGetStarted = { navController.navigate(AuthRoutes.LOGIN) },
                onSkip = { navController.navigate(AuthRoutes.LOGIN) },
            )
        }
        composable(AuthRoutes.LOGIN) {
            LoginScreen(
                onNavigateRegister = { navController.navigate(AuthRoutes.REGISTER) },
                onNavigateForgot = { navController.navigate(AuthRoutes.FORGOT_PASSWORD) },
                onLoginSuccess = { navController.navigate(AuthRoutes.OTP) },
            )
        }
        composable(AuthRoutes.REGISTER) {
            RegisterScreen(
                onNavigateLogin = { navController.popBackStack() },
                onRegisterSuccess = { navController.navigate(AuthRoutes.OTP) },
            )
        }
        composable(AuthRoutes.FORGOT_PASSWORD) {
            ForgotPasswordScreen(
                onNavigateBack = { navController.popBackStack() },
                onSuccess = { navController.popBackStack() },
            )
        }
        composable(AuthRoutes.OTP) {
            OtpVerificationScreen(onVerified = onAuthComplete)
        }
    }
}
