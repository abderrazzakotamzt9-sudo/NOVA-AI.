package com.novaai.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView
import androidx.compose.ui.viewinterop.AndroidView

private val Navy = Color(0xFF17243B)
private val Blue = Color(0xFF4569A5)
private val Page = Color(0xFFF4F6FA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        com.google.android.gms.ads.MobileAds.initialize(this) {}
        setContent { NovaApp() }
    }
}

@Composable
fun NovaApp() {
    var language by remember { mutableStateOf("ar") }
    var selected by remember { mutableStateOf("chat") }
    var prompt by remember { mutableStateOf("") }
    val isArabic = language == "ar"
    val title = if (isArabic) "مساعدك الذكي" else "Your AI assistant"

    MaterialTheme(colorScheme = lightColorScheme(primary = Blue, background = Page)) {
        Scaffold(containerColor = Page) { padding ->
            Column(
                Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState())
            ) {
                Column(
                    Modifier.fillMaxWidth().background(Navy).padding(horizontal = 20.dp, vertical = 22.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(color = Blue, shape = RoundedCornerShape(16.dp)) {
                            Text("N", Modifier.padding(horizontal = 16.dp, vertical = 9.dp),
                                color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.Black)
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text("NOVA AI", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
                            Text(if (isArabic) "ذكاؤك الاصطناعي في جيبك" else "AI in your pocket",
                                color = Color(0xFFD5E3FF), fontSize = 13.sp)
                        }
                        TextButton(onClick = { language = if (isArabic) "fr" else "ar" }) {
                            Text(if (isArabic) "FR" else "عربي", color = Color.White)
                        }
                    }
                    Spacer(Modifier.height(20.dp))
                    Text(title, color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    Text(
                        if (isArabic) "اكتب طلبك ودع NOVA يساعدك على الإبداع." else "Describe what you need and let NOVA help you create.",
                        color = Color(0xFFD5E3FF), fontSize = 14.sp
                    )
                }

                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(if (isArabic) "ماذا تريد أن تفعل؟" else "What would you like to do?",
                        fontSize = 17.sp, fontWeight = FontWeight.Bold, color = Navy)
                    FeatureCard(Icons.Default.Chat, if (isArabic) "محادثة ذكية" else "AI chat",
                        if (isArabic) "اسأل واكتب واحصل على المساعدة" else "Ask questions and get help") { selected = "chat" }
                    FeatureCard(Icons.Default.Edit, if (isArabic) "كاتب المحتوى" else "Content writer",
                        if (isArabic) "منشورات ورسائل وأفكار" else "Posts, messages and ideas") { selected = "writer" }
                    FeatureCard(Icons.Default.Movie, if (isArabic) "سيناريو الفيديو" else "Video scripts",
                        if (isArabic) "حوّل فكرتك إلى سيناريو" else "Turn your idea into a script") { selected = "video" }
                    FeatureCard(Icons.Default.Image, if (isArabic) "أوصاف الصور" else "Image prompts",
                        if (isArabic) "اكتب وصفاً احترافياً للصورة" else "Create detailed image prompts") { selected = "image" }
                    FeatureCard(Icons.Default.Translate, if (isArabic) "الترجمة" else "Translation",
                        if (isArabic) "ترجم بين عدة لغات" else "Translate between languages") { selected = "translate" }

                    Card(shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                        Column(Modifier.padding(16.dp)) {
                            Text(
                                when (selected) {
                                    "writer" -> if (isArabic) "ماذا تريد أن تكتب؟" else "What should I write?"
                                    "video" -> if (isArabic) "ما فكرة الفيديو؟" else "What is your video idea?"
                                    "image" -> if (isArabic) "صف الصورة التي تتخيلها" else "Describe your image"
                                    "translate" -> if (isArabic) "أدخل النص للترجمة" else "Enter text to translate"
                                    else -> if (isArabic) "اكتب سؤالك هنا" else "Type your question"
                                }, fontWeight = FontWeight.Bold, color = Navy)
                            Spacer(Modifier.height(8.dp))
                            OutlinedTextField(
                                value = prompt, onValueChange = { prompt = it },
                                modifier = Modifier.fillMaxWidth(), minLines = 3,
                                placeholder = { Text(if (isArabic) "اكتب هنا..." else "Write here...") },
                                shape = RoundedCornerShape(14.dp)
                            )
                            Spacer(Modifier.height(10.dp))
                            Button(onClick = { /* Connect a secure AI backend here. */ },
                                modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
                                Icon(Icons.Default.AutoAwesome, contentDescription = null)
                                Spacer(Modifier.width(8.dp))
                                Text(if (isArabic) "ابدأ الآن" else "Get started")
                            }
                            Text(
                                if (isArabic) "نسخة تجريبية: يلزم ربط خدمة الذكاء الاصطناعي لإظهار الإجابات." else "Demo: connect an AI service to generate real answers.",
                                color = Color.Gray, fontSize = 11.sp
                            )
                        }
                    }

                    Text(if (isArabic) "إعلان" else "Advertisement", color = Color.Gray, fontSize = 11.sp)
                    AndroidView(
                        factory = { context ->
                            AdView(context).apply {
                                setAdSize(AdSize.BANNER)
                                // Official Google test banner ID. Replace before release.
                                adUnitId = "ca-app-pub-3940256099942544/6300978111"
                                loadAd(AdRequest.Builder().build())
                            }
                        },
                        modifier = Modifier.fillMaxWidth().height(60.dp)
                    )
                    Text(
                        if (isArabic) "NOVA AI • نسخة أولية" else "NOVA AI • Initial version",
                        modifier = Modifier.fillMaxWidth().padding(12.dp),
                        color = Color.Gray, fontSize = 11.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun FeatureCard(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, subtitle: String, onClick: () -> Unit) {
    Card(onClick = onClick, shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Row(Modifier.fillMaxWidth().padding(15.dp), verticalAlignment = Alignment.CenterVertically) {
            Surface(color = Color(0xFFEAF0FC), shape = RoundedCornerShape(12.dp)) {
                Icon(icon, contentDescription = null, tint = Blue, modifier = Modifier.padding(11.dp).size(24.dp))
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.Bold, color = Navy)
                Text(subtitle, color = Color.Gray, fontSize = 12.sp)
            }
            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = Color.Gray)
        }
    }
}
