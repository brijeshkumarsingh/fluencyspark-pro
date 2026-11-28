package com.fluencyspark.pro;

import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.getcapacitor.BridgeActivity;
import java.util.Locale;

public class MainActivity extends BridgeActivity {
    private TextToSpeech nativeTts;
    private boolean ttsReady = false;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Initialize native offline Android Text-to-Speech for English & Hindi
        nativeTts = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                ttsReady = true;
                nativeTts.setLanguage(new Locale("en", "IN"));
            }
        });

        // Harden Android WebView for permanent localStorage, Web Audio API & CSV picker
        if (this.bridge != null && this.bridge.getWebView() != null) {
            WebView webView = this.bridge.getWebView();
            WebSettings settings = webView.getSettings();
            settings.setDomStorageEnabled(true);
            settings.setDatabaseEnabled(true);
            settings.setJavaScriptEnabled(true);
            settings.setAllowFileAccess(true);
            settings.setAllowContentAccess(true);
            settings.setMediaPlaybackRequiresUserGesture(false);

            // Expose native TTS JavaScriptInterface as window.AndroidTTS
            webView.addJavascriptInterface(new AndroidTtsBridge(), "AndroidTTS");
        }
    }

    @Override
    public void onDestroy() {
        if (nativeTts != null) {
            nativeTts.stop();
            nativeTts.shutdown();
        }
        super.onDestroy();
    }

    public class AndroidTtsBridge {
        @JavascriptInterface
        public boolean isReady() {
            return ttsReady;
        }

        @JavascriptInterface
        public void speak(final String text, final String langCode, final float rate) {
            if (!ttsReady || nativeTts == null || text == null || text.trim().isEmpty()) {
                return;
            }
            runOnUiThread(() -> {
                try {
                    Locale targetLocale = "hi".equalsIgnoreCase(langCode)
                        ? new Locale("hi", "IN")
                        : new Locale("en", "IN");

                    int result = nativeTts.setLanguage(targetLocale);
                    if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                        // Fall back cleanly if Hindi voice pack is not downloaded yet
                        nativeTts.setLanguage("hi".equalsIgnoreCase(langCode)
                            ? new Locale("hi")
                            : Locale.US);
                    }
                    nativeTts.setSpeechRate(rate > 0f ? rate : 0.96f);
                    nativeTts.setPitch(1.03f);
                    nativeTts.speak(text, TextToSpeech.QUEUE_FLUSH, null, "fluencyspark_tts");
                } catch (Exception ignored) {
                }
            });
        }

        @JavascriptInterface
        public void stop() {
            if (nativeTts != null) {
                runOnUiThread(() -> {
                    try {
                        nativeTts.stop();
                    } catch (Exception ignored) {
                    }
                });
            }
        }
    }
}
