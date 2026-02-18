package com.gravitydj.musicplayer

import com.ryanheise.audioservice.AudioServiceActivity
import io.flutter.embedding.engine.FlutterEngine
import io.flutter.plugins.googlemobileads.GoogleMobileAdsPlugin
import android.content.Intent
import com.ryanheise.audioservice.AudioService

class MainActivity : AudioServiceActivity() {
    override fun configureFlutterEngine(flutterEngine: FlutterEngine) {
        super.configureFlutterEngine(flutterEngine)

        // Register the NativeAdFactory
        GoogleMobileAdsPlugin.registerNativeAdFactory(
            flutterEngine,
            "adFactoryExample",
            NativeAdFactoryExample(context)
        )
    }

    /**
     * Uygulama tamamen yok edilirken tüm donanım kodlayıcılarını (MediaPlayer, GPU) serbest bırak.
     */
    override fun onDestroy() {
        // Native Ad Factory ve diğer ağır kaynakları temizle
        GoogleMobileAdsPlugin.unregisterNativeAdFactory(flutterEngine, "adFactoryExample")
        super.onDestroy()
    }
}
