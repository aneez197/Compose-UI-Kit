package com.composeuikit.core.data

import com.composeuikit.core.model.ChartDataPoint
import com.composeuikit.core.model.ChatConversation
import com.composeuikit.core.model.ChatMessage
import com.composeuikit.core.model.DashboardMetric
import com.composeuikit.core.model.NotificationItem
import com.composeuikit.core.model.NotificationType
import com.composeuikit.core.model.Product
import com.composeuikit.core.model.User
import kotlin.random.Random

/**
 * Generates deterministic fake data for UI previews and demo screens.
 */
object SampleDataGenerator {

    val currentUser: User = User(
        id = "user_001",
        name = "Alexandra Chen",
        email = "alexandra.chen@composeuikit.dev",
        avatarUrl = "https://i.pravatar.cc/300?img=47",
        bio = "Senior Android Engineer · Compose enthusiast · Building beautiful mobile experiences.",
        location = "San Francisco, CA",
        joinDate = "March 2024",
    )

    fun dashboardMetrics(type: DashboardType): List<DashboardMetric> = when (type) {
        DashboardType.FINANCE -> listOf(
            DashboardMetric("1", "Total Balance", "$24,580", 12.5f),
            DashboardMetric("2", "Income", "$8,420", 8.2f),
            DashboardMetric("3", "Expenses", "$3,180", -4.1f),
            DashboardMetric("4", "Savings", "$12,400", 15.3f),
        )
        DashboardType.ANALYTICS -> listOf(
            DashboardMetric("1", "Page Views", "128.4K", 22.1f),
            DashboardMetric("2", "Sessions", "45.2K", 11.8f),
            DashboardMetric("3", "Bounce Rate", "32.4%", -2.3f),
            DashboardMetric("4", "Conversions", "3,842", 18.7f),
        )
        DashboardType.FITNESS -> listOf(
            DashboardMetric("1", "Steps", "8,432", 5.2f),
            DashboardMetric("2", "Calories", "2,180", 12.0f),
            DashboardMetric("3", "Workouts", "4", 0f),
            DashboardMetric("4", "Sleep", "7h 24m", 3.1f),
        )
        DashboardType.ECOMMERCE -> listOf(
            DashboardMetric("1", "Revenue", "$48,290", 24.5f),
            DashboardMetric("2", "Orders", "1,284", 9.8f),
            DashboardMetric("3", "Customers", "892", 6.2f),
            DashboardMetric("4", "Returns", "2.4%", -1.1f),
        )
    }

    fun chartData(count: Int = 7): List<ChartDataPoint> {
        val labels = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")
        return labels.take(count).map { label ->
            ChartDataPoint(label, Random.nextFloat() * 100f + 20f)
        }
    }

    fun pieChartData(): List<ChartDataPoint> = listOf(
        ChartDataPoint("Mobile", 45f),
        ChartDataPoint("Desktop", 30f),
        ChartDataPoint("Tablet", 15f),
        ChartDataPoint("Other", 10f),
    )

    fun products(): List<Product> = listOf(
        Product("1", "Wireless Earbuds Pro", "$149.99", "https://picsum.photos/seed/p1/400", 4.8f, "Audio"),
        Product("2", "Smart Watch Ultra", "$399.00", "https://picsum.photos/seed/p2/400", 4.6f, "Wearables"),
        Product("3", "Minimal Desk Lamp", "$79.50", "https://picsum.photos/seed/p3/400", 4.9f, "Home"),
        Product("4", "Mechanical Keyboard", "$189.00", "https://picsum.photos/seed/p4/400", 4.7f, "Tech"),
    )

    fun notifications(): List<NotificationItem> = listOf(
        NotificationItem("1", "Payment Received", "You received $250.00 from John Doe.", "2m ago", false, NotificationType.SUCCESS),
        NotificationItem("2", "New Feature", "Dark mode scheduling is now available.", "1h ago", false, NotificationType.INFO),
        NotificationItem("3", "Security Alert", "New login from San Francisco, CA.", "3h ago", true, NotificationType.WARNING),
        NotificationItem("4", "50% Off Sale", "Limited time offer on premium plans.", "1d ago", true, NotificationType.PROMO),
    )

    fun chatConversations(): List<ChatConversation> = listOf(
        ChatConversation("1", "Design Team", "Let's review the new components", "10:32 AM", "https://i.pravatar.cc/150?img=12", 3),
        ChatConversation("2", "Sarah Miller", "The dashboard looks amazing! 🎉", "Yesterday", "https://i.pravatar.cc/150?img=5", 0),
        ChatConversation("3", "Product Updates", "Sprint 24 planning starts Monday", "Mon", "https://i.pravatar.cc/150?img=33", 1),
    )

    fun chatMessages(): List<ChatMessage> = listOf(
        ChatMessage("1", "other", "Sarah", "Hey! Did you see the new Compose components?", "10:28 AM", false),
        ChatMessage("2", "me", "Me", "Yes! The glassmorphism cards are incredible.", "10:29 AM", true),
        ChatMessage("3", "other", "Sarah", "We should use them in the finance dashboard.", "10:30 AM", false),
        ChatMessage("4", "me", "Me", "Already on it. Pushing an update today.", "10:32 AM", true),
    )

    fun onboardingPages(): List<OnboardingPage> = listOf(
        OnboardingPage("Build Faster", "Production-ready Compose components that accelerate your development.", "🚀"),
        OnboardingPage("Design System", "A complete Material 3 design system with dark mode and dynamic colors.", "🎨"),
        OnboardingPage("Ship with Confidence", "MVVM architecture, Hilt DI, and comprehensive previews.", "✨"),
    )
}

data class OnboardingPage(
    val title: String,
    val description: String,
    val emoji: String,
)

enum class DashboardType {
    FINANCE,
    ANALYTICS,
    FITNESS,
    ECOMMERCE,
}
