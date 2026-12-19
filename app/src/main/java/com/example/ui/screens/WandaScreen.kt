package com.example.ui.screens

import com.example.ui.L10n
import com.example.ui.tr

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.speech.tts.TextToSpeech
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.automirrored.rounded.VolumeOff
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.AssistChip
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.data.ai.SpeechText
import com.example.data.ai.WandaLocalKnowledge
import com.example.data.model.AiChatMessage
import java.util.Locale

/** Wanda rang theme ke hisaab se: Light me neeli, Dark/Eye Comfort me hari. */
val WandaBlue = Color(0xFF1D4ED8)
val WandaGreen = Color(0xFF15803D)
fun wandaColorFor(themeMode: String): Color =
    if (themeMode == "dark" || themeMode == "eye") WandaGreen else WandaBlue

private fun wandaQuickPrompts(lang: String): List<String> = when (lang) {
    "english" -> listOf("How are you?", "Make my roadmap", "How do I prepare for GATE?", "Where do I start DSA?", "What should I do for a job?")
    "hindi" -> listOf("आप कैसे हैं?", "मेरा roadmap बनाओ", "GATE की तैयारी कैसे करूँ?", "DSA कहाँ से शुरू करूँ?", "नौकरी के लिए क्या करूँ?")
    else -> listOf("Tum kaise ho?", "Mera roadmap banao", "GATE ki taiyaari kaise karu?", "DSA kahan se shuru karu?", "Job ke liye kya karu?")
}

/**
 * Wanda's original mark: a red circle with a white "W" spark drawn in code.
 * Deliberately not based on any film/comic character, logo or costume.
 */
@Composable
fun WandaMark(modifier: Modifier = Modifier, themeMode: String = "light") {
    val wandaColor = wandaColorFor(themeMode)
    Box(
        modifier = modifier
            .background(wandaColor, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize(0.62f)) {
            val w = size.width
            val h = size.height
            val path = Path().apply {
                moveTo(0f, h * 0.15f)
                lineTo(w * 0.22f, h * 0.85f)
                lineTo(w * 0.5f, h * 0.35f)
                lineTo(w * 0.78f, h * 0.85f)
                lineTo(w, h * 0.15f)
            }
            drawPath(
                path = path,
                color = Color.White,
                style = Stroke(width = w * 0.13f, cap = StrokeCap.Round)
            )
            drawCircle(
                color = Color.White,
                radius = w * 0.07f,
                center = Offset(w * 0.5f, h * 0.08f)
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WandaScreen(
    messages: List<AiChatMessage>,
    streamingText: String?,
    isLoading: Boolean,
    onSendMessage: (String) -> Unit,
    onClearChat: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    themeMode: String = "light",
    onLangChange: (String) -> Unit = {}
) {
    val wandaColor = wandaColorFor(themeMode)
    val wandaSoft = if (themeMode == "dark" || themeMode == "eye") Color(0xFFDCF2E3) else Color(0xFFE3ECFD)
    val context = LocalContext.current
    var draft by rememberSaveable { mutableStateOf("") }
    var voiceOn by rememberSaveable { mutableStateOf(true) }
    // Bhasha poore app ki ek hi hai (L10n): yahan badlo to har screen badlegi.
    val wandaLang = L10n.lang
    var isListening by remember { mutableStateOf(false) }
    var micNote by remember { mutableStateOf<String?>(null) }
    var greeted by rememberSaveable { mutableStateOf(false) }
    val listState = rememberLazyListState()

    // Free on-device voice (Android TextToSpeech). No network, no cost.
    var ttsReady by remember { mutableStateOf(false) }
    val tts = remember {
        TextToSpeech(context.applicationContext) { status ->
            ttsReady = status == TextToSpeech.SUCCESS
        }
    }
    DisposableEffect(tts) {
        onDispose {
            tts.stop()
            tts.shutdown()
        }
    }

    fun speak(text: String, lang: String = wandaLang) {
        if (!ttsReady || !voiceOn) return
        // Hindi awaaz pakki karo: hi-IN voice mile to wahi, warna Hindi bhasha,
        // wo bhi na mile to Indian English. Raftaar/pitch swabhavik rakho.
        val hindiVoice = runCatching {
            tts.voices
                ?.filter { it.locale.language == if (lang == "english") "en" else "hi" }
                ?.sortedWith(
                    compareBy(
                        { if (it.locale.country == "IN") 0 else 1 },
                        { if (it.isNetworkConnectionRequired) 1 else 0 }
                    )
                )
                ?.firstOrNull()
        }.getOrNull()
        if (hindiVoice != null) {
            tts.voice = hindiVoice
        } else {
            val result = tts.setLanguage(Locale(if (lang == "english") "en" else "hi", "IN"))
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                tts.setLanguage(Locale("en", "IN"))
            }
        }
        tts.setSpeechRate(0.95f)
        tts.setPitch(1.05f)
        // Saaf kiya hua text tukdo me bolo, taaki lamba jawab atke nahi.
        val parts = SpeechText.chunks(text, lang = lang)
        parts.forEachIndexed { index, part ->
            tts.speak(
                part,
                if (index == 0) TextToSpeech.QUEUE_FLUSH else TextToSpeech.QUEUE_ADD,
                null,
                "wanda_utterance_$index"
            )
        }
    }

    // First-open greeting, spoken once per session when voice is on.
    LaunchedEffect(ttsReady, voiceOn) {
        if (ttsReady && voiceOn && !greeted) {
            greeted = true
            speak(WandaLocalKnowledge.greeting(wandaLang))
        }
    }

    // Speak each finished Wanda answer when voice is on.
    val lastAssistantId = messages.lastOrNull { !it.isUser }?.id
    var lastSpokenId by rememberSaveable { mutableStateOf<String?>(null) }
    LaunchedEffect(lastAssistantId, isLoading, ttsReady, voiceOn) {
        if (voiceOn && ttsReady && !isLoading && lastAssistantId != null &&
            lastAssistantId != lastSpokenId && !lastAssistantId.startsWith("welcome")
        ) {
            lastSpokenId = lastAssistantId
            messages.lastOrNull { it.id == lastAssistantId }?.let { speak(it.text) }
        }
    }

    LaunchedEffect(messages.size, streamingText?.length) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.size)
        }
    }

    // Mic input via Android SpeechRecognizer; app works fully without it.
    val speechRecognizer = remember {
        if (SpeechRecognizer.isRecognitionAvailable(context)) {
            SpeechRecognizer.createSpeechRecognizer(context)
        } else {
            null
        }
    }
    DisposableEffect(speechRecognizer) {
        onDispose { speechRecognizer?.destroy() }
    }

    fun startListening() {
        val recognizer = speechRecognizer
        if (recognizer == null) {
            micNote = "Is phone par voice typing uplabdh nahi hai, likh kar poochho."
            return
        }
        micNote = null
        recognizer.setRecognitionListener(object : RecognitionListener {
            override fun onReadyForSpeech(params: Bundle?) { isListening = true }
            override fun onBeginningOfSpeech() {}
            override fun onRmsChanged(rmsdB: Float) {}
            override fun onBufferReceived(buffer: ByteArray?) {}
            override fun onEndOfSpeech() { isListening = false }
            override fun onError(error: Int) {
                isListening = false
                micNote = "Awaaz saaf nahi aayi, dobara bolo ya likh kar poochho."
            }
            override fun onResults(results: Bundle?) {
                isListening = false
                val heard = results
                    ?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                    ?.firstOrNull()
                    ?.trim()
                if (!heard.isNullOrEmpty()) {
                    draft = heard
                }
            }
            override fun onPartialResults(partialResults: Bundle?) {}
            override fun onEvent(eventType: Int, params: Bundle?) {}
        })
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(
                RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
            )
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, if (wandaLang == "english") "en-IN" else "hi-IN")
            putExtra(RecognizerIntent.EXTRA_PROMPT, if (wandaLang == "english") tr("Speak to Wanda…") else tr("Wanda se bolo…"))
        }
        recognizer.startListening(intent)
    }

    val micPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            startListening()
        } else {
            micNote = "Mic ki anumati nahi mili, koi baat nahi — likh kar poochho."
        }
    }

    fun onMicClick() {
        if (isListening) {
            speechRecognizer?.stopListening()
            isListening = false
            return
        }
        val granted = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.RECORD_AUDIO
        ) == PackageManager.PERMISSION_GRANTED
        if (granted) {
            startListening()
        } else {
            micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
        }
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(
                        onClick = {
                            tts.stop()
                            onBack()
                        },
                        modifier = Modifier.testTag("wanda_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = tr("Back")
                        )
                    }
                },
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        WandaMark(modifier = Modifier.size(34.dp), themeMode = themeMode)
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = tr("Wanda"),
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold
                                )
                            )
                            Text(
                                text = tr("Aapki DhiTekhne sathi"),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            voiceOn = !voiceOn
                            if (!voiceOn) tts.stop()
                        },
                        modifier = Modifier.testTag("wanda_voice_toggle")
                    ) {
                        Icon(
                            imageVector = if (voiceOn) {
                                Icons.AutoMirrored.Rounded.VolumeUp
                            } else {
                                Icons.AutoMirrored.Rounded.VolumeOff
                            },
                            contentDescription = if (voiceOn) {
                                tr("Wanda ki awaaz band karo")
                            } else {
                                tr("Wanda ki awaaz chalu karo")
                            },
                            tint = if (voiceOn) wandaColor else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(
                        onClick = {
                            tts.stop()
                            onClearChat()
                        },
                        enabled = !isLoading,
                        modifier = Modifier.testTag("wanda_clear_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Refresh,
                            contentDescription = tr("Nayi Wanda chat")
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(tr("Language / भाषा:"), style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                listOf("english" to "English", "hinglish" to "Hinglish", "hindi" to "भाषा").forEach { (code, label) ->
                    AssistChip(
                        onClick = {
                            // Bhasha badalna hi kaafi hai — extra boli/reply nahi.
                            onLangChange(code)
                            greeted = true
                        },
                        // Bhasha ke naam har bhasha me waisi hi rehte hain.
                    label = { Text(if (wandaLang == code) "✓ $label" else label) }
                    )
                }
            }
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(wandaQuickPrompts(wandaLang)) { prompt ->
                    AssistChip(
                        onClick = { if (!isLoading) onSendMessage("[lang:$wandaLang] " + prompt) },
                        // Prompt pehle se chuni bhasha me hai — dictionary se mat badlo.
                    label = { Text(prompt, style = MaterialTheme.typography.labelSmall) }
                    )
                }
            }

            LazyColumn(
                state = listState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(messages, key = { it.id }) { msg ->
                    // Welcome message hamesha abhi chuni bhasha me dikhe,
                    // chahe chat pehle kisi aur bhasha me shuru hui ho.
                    val displayText = when (msg.id) {
                        "welcome_wanda" -> WandaLocalKnowledge.welcome(wandaLang)
                        "welcome_wanda_reset" -> WandaLocalKnowledge.freshStart(wandaLang)
                        else -> msg.text
                    }
                    WandaBubble(isUser = msg.isUser, text = displayText, themeMode = themeMode)
                }

                if (isLoading) {
                    item(key = "wanda_streaming") {
                        if (!streamingText.isNullOrBlank()) {
                            WandaBubble(isUser = false, text = streamingText, themeMode = themeMode)
                        } else {
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = wandaSoft,
                                border = BorderStroke(1.dp, wandaColor.copy(alpha = 0.35f))
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    CircularProgressIndicator(
                                        modifier = Modifier.size(16.dp),
                                        strokeWidth = 2.dp,
                                        color = wandaColor
                                    )
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Text(
                                        text = tr("Wanda soch rahi hai…"),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = wandaColor
                                    )
                                }
                            }
                        }
                    }
                }
            }

            if (!micNote.isNullOrBlank()) {
                Text(
                    text = tr(micNote.orEmpty()),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                )
            }

            Surface(
                modifier = Modifier.fillMaxWidth(),
                tonalElevation = 2.dp,
                color = MaterialTheme.colorScheme.surface
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    IconButton(
                        onClick = { onMicClick() },
                        enabled = !isLoading,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("wanda_mic_button")
                    ) {
                        Icon(
                            imageVector = if (isListening) Icons.Rounded.Stop else Icons.Rounded.Mic,
                            contentDescription = if (isListening) {
                                tr("Sunna band karo")
                            } else {
                                tr("Bol kar poochho")
                            },
                            tint = if (isListening) wandaColor else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    OutlinedTextField(
                        value = draft,
                        onValueChange = { draft = it },
                        placeholder = { Text(tr("Wanda se poochho…")) },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("wanda_input_field"),
                        maxLines = 3,
                        shape = RoundedCornerShape(16.dp)
                    )
                    IconButton(
                        onClick = {
                            val textToSend = draft.trim()
                            if (textToSend.isNotEmpty() && !isLoading) {
                                draft = ""
                                onSendMessage("[lang:$wandaLang] " + textToSend)
                            }
                        },
                        enabled = draft.isNotBlank() && !isLoading,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("wanda_send_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.Send,
                            contentDescription = tr("Wanda ko bhejo"),
                            tint = if (draft.isNotBlank() && !isLoading) {
                                wandaColor
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun WandaBubble(isUser: Boolean, text: String, themeMode: String = "light") {
    val wandaColor = wandaColorFor(themeMode)
    val wandaSoft = if (themeMode == "dark" || themeMode == "eye") Color(0xFFDCF2E3) else Color(0xFFE3ECFD)
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start,
        verticalAlignment = Alignment.Top
    ) {
        if (!isUser) {
            WandaMark(modifier = Modifier.size(28.dp), themeMode = themeMode)
            Spacer(modifier = Modifier.width(8.dp))
        }
        Surface(
            modifier = Modifier.fillMaxWidth(0.85f),
            shape = RoundedCornerShape(
                topStart = 18.dp,
                topEnd = 18.dp,
                bottomStart = if (isUser) 18.dp else 4.dp,
                bottomEnd = if (isUser) 4.dp else 18.dp
            ),
            color = if (isUser) {
                MaterialTheme.colorScheme.surfaceContainerLow
            } else {
                wandaSoft
            },
            border = BorderStroke(
                1.dp,
                if (isUser) {
                    MaterialTheme.colorScheme.outlineVariant
                } else {
                    wandaColor.copy(alpha = 0.35f)
                }
            )
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    text = tr(if (isUser) "Aap" else "Wanda"),
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = if (isUser) MaterialTheme.colorScheme.onSurfaceVariant else wandaColor
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    // User/Wanda ka asal text hai — dictionary-translate mat karo.
                    text = text,
                    style = MaterialTheme.typography.bodySmall,
                    color = if (isUser) MaterialTheme.colorScheme.onSurface else Color(0xFF212121)
                )
            }
        }
    }
}
