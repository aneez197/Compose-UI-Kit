package com.composeuikit.feature.auth

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.ExperimentalFoundationApi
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
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.hilt.navigation.compose.hiltViewModel
import com.composeuikit.core.data.SampleDataGenerator
import com.composeuikit.coreui.components.button.GradientButton
import com.composeuikit.coreui.components.button.LoadingButton
import com.composeuikit.coreui.components.button.OutlineButton
import com.composeuikit.coreui.components.button.PrimaryButton
import com.composeuikit.coreui.components.button.SocialLoginButton
import com.composeuikit.coreui.components.textfield.OtpField
import com.composeuikit.coreui.components.textfield.PasswordField
import com.composeuikit.coreui.components.textfield.ValidationField
import com.composeuikit.coreui.preview.AppPreview
import com.composeuikit.coreui.preview.PreviewScreen
import com.composeuikit.coreui.theme.AppDimens
import com.composeuikit.coreui.theme.AppGradients
import com.composeuikit.coreui.theme.rememberAnimatedGradientBrush
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onFinished: () -> Unit) {
    val brush = rememberAnimatedGradientBrush()
    LaunchedEffect(Unit) {
        delay(2500)
        onFinished()
    }
    Box(
        modifier = Modifier.fillMaxSize().background(brush),
        contentAlignment = Alignment.Center,
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("✨", style = MaterialTheme.typography.displayLarge)
            Text(
                "Compose UI Kit",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                color = androidx.compose.ui.graphics.Color.White,
            )
            Text(
                "Premium Android Design System",
                style = MaterialTheme.typography.bodyLarge,
                color = androidx.compose.ui.graphics.Color.White.copy(alpha = 0.85f),
            )
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun OnboardingScreen(onGetStarted: () -> Unit, onSkip: () -> Unit) {
    val pages = SampleDataGenerator.onboardingPages()
    val pagerState = rememberPagerState { pages.size }

    Scaffold { padding ->
        Column(
            Modifier.fillMaxSize().padding(padding).padding(AppDimens.screenPaddingHorizontal),
        ) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                TextButton(onClick = onSkip) { Text("Skip") }
            }
            HorizontalPager(state = pagerState, modifier = Modifier.weight(1f)) { page ->
                val pageData = pages[page]
                Column(
                    Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                ) {
                    Text(pageData.emoji, style = MaterialTheme.typography.displayLarge)
                    Spacer(Modifier.height(AppDimens.spaceXl))
                    Text(pageData.title, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                    Spacer(Modifier.height(AppDimens.spaceMd))
                    Text(pageData.description, style = MaterialTheme.typography.bodyLarge, textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            PrimaryButton(
                text = if (pagerState.currentPage == pages.lastIndex) "Get Started" else "Next",
                onClick = {
                    if (pagerState.currentPage == pages.lastIndex) onGetStarted()
                },
            )
            Spacer(Modifier.height(AppDimens.spaceXl))
        }
    }
}

@Composable
fun LoginScreen(
    onNavigateRegister: () -> Unit,
    onNavigateForgot: () -> Unit,
    onLoginSuccess: () -> Unit,
    viewModel: AuthViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsState()
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(AppDimens.screenPaddingHorizontal),
        verticalArrangement = Arrangement.Center,
    ) {
        Text("Welcome back", style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)
        Text("Sign in to continue", style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(AppDimens.space3xl))
        ValidationField(state.email, viewModel::onEmailChange, label = "Email") { if (it.contains("@")) null else "Invalid email" }
        Spacer(Modifier.height(AppDimens.spaceLg))
        PasswordField(state.password, viewModel::onPasswordChange)
        state.error?.let { Text(it, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(top = AppDimens.spaceSm)) }
        Spacer(Modifier.height(AppDimens.spaceSm))
        TextButton(onClick = onNavigateForgot, modifier = Modifier.align(Alignment.End)) { Text("Forgot password?") }
        Spacer(Modifier.height(AppDimens.spaceXl))
        LoadingButton("Sign In", onClick = { viewModel.login(onLoginSuccess) }, isLoading = state.isLoading)
        Spacer(Modifier.height(AppDimens.spaceLg))
        SocialLoginButton("Continue with Google", Icons.Default.Email, onClick = {})
        Spacer(Modifier.height(AppDimens.spaceMd))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
            Text("Don't have an account? ")
            TextButton(onClick = onNavigateRegister) { Text("Sign Up") }
        }
    }
}

@Composable
fun RegisterScreen(
    onNavigateLogin: () -> Unit,
    onRegisterSuccess: () -> Unit,
    viewModel: AuthViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsState()
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(AppDimens.screenPaddingHorizontal)) {
        Spacer(Modifier.height(AppDimens.space3xl))
        Text("Create Account", style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(AppDimens.space3xl))
        ValidationField(state.name, viewModel::onNameChange, label = "Full Name") { if (it.isNotBlank()) null else "Name required" }
        Spacer(Modifier.height(AppDimens.spaceLg))
        ValidationField(state.email, viewModel::onEmailChange, label = "Email") { if (it.contains("@")) null else "Invalid email" }
        Spacer(Modifier.height(AppDimens.spaceLg))
        PasswordField(state.password, viewModel::onPasswordChange)
        Spacer(Modifier.height(AppDimens.spaceXl))
        LoadingButton("Create Account", onClick = { viewModel.register(onRegisterSuccess) }, isLoading = state.isLoading)
        Row(Modifier.fillMaxWidth().padding(top = AppDimens.spaceLg), horizontalArrangement = Arrangement.Center) {
            Text("Already have an account? ")
            TextButton(onClick = onNavigateLogin) { Text("Sign In") }
        }
    }
}

@Composable
fun ForgotPasswordScreen(
    onNavigateBack: () -> Unit,
    onSuccess: () -> Unit,
    viewModel: AuthViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsState()
    Column(Modifier.fillMaxSize().padding(AppDimens.screenPaddingHorizontal), verticalArrangement = Arrangement.Center) {
        Text("Reset Password", style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)
        Text("Enter your email to receive reset instructions", color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(AppDimens.space3xl))
        ValidationField(state.email, viewModel::onEmailChange, label = "Email") { if (it.contains("@")) null else "Invalid email" }
        Spacer(Modifier.height(AppDimens.spaceXl))
        LoadingButton("Send Reset Link", onClick = { viewModel.resetPassword(onSuccess) }, isLoading = state.isLoading)
        OutlineButton("Back to Login", onClick = onNavigateBack, modifier = Modifier.padding(top = AppDimens.spaceMd))
    }
}

@Composable
fun OtpVerificationScreen(
    onVerified: () -> Unit,
    viewModel: AuthViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsState()
    Column(Modifier.fillMaxSize().padding(AppDimens.screenPaddingHorizontal), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Verify OTP", style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)
        Text("Enter the 6-digit code sent to your email", textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(AppDimens.space3xl))
        OtpField(state.otp, viewModel::onOtpChange)
        state.error?.let { Text(it, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(top = AppDimens.spaceMd)) }
        Spacer(Modifier.height(AppDimens.spaceXl))
        LoadingButton("Verify", onClick = { viewModel.verifyOtp(onVerified) }, isLoading = state.isLoading, modifier = Modifier.fillMaxWidth())
    }
}

@AppPreview
@Composable
private fun LoginPreview() {
    PreviewScreen {
        Column {
            Text("Welcome back", style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(AppDimens.spaceLg))
            GradientButton("Sign In", onClick = {})
        }
    }
}
