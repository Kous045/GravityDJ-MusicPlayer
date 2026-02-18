package com.gravitydj.musicplayer

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import com.google.android.gms.ads.nativead.MediaView
import com.google.android.gms.ads.nativead.NativeAd
import com.google.android.gms.ads.nativead.NativeAdView
import io.flutter.plugins.googlemobileads.GoogleMobileAdsPlugin.NativeAdFactory
import com.gravitydj.musicplayer.R

class NativeAdFactoryExample(private val context: Context) : NativeAdFactory {

    override fun createNativeAd(
        nativeAd: NativeAd,
        customOptions: Map<String, Any>?
    ): NativeAdView {
        val nativeAdView = LayoutInflater.from(context)
            .inflate(R.layout.native_ad_layout, null) as NativeAdView

        // Attribution
        val attributionViewSmall = nativeAdView.findViewById<TextView>(R.id.ad_attribution)
        attributionViewSmall.visibility = View.VISIBLE

        // Icon
        nativeAdView.iconView = nativeAdView.findViewById(R.id.ad_app_icon)
        val icon = nativeAd.icon
        if (icon == null) {
            nativeAdView.iconView?.visibility = View.INVISIBLE
        } else {
            (nativeAdView.iconView as ImageView).setImageDrawable(icon.drawable)
            nativeAdView.iconView?.visibility = View.VISIBLE
        }

        // Headline
        nativeAdView.headlineView = nativeAdView.findViewById(R.id.ad_headline)
        (nativeAdView.headlineView as TextView).text = nativeAd.headline

        // Body
        nativeAdView.bodyView = nativeAdView.findViewById(R.id.ad_body)
        if (nativeAd.body == null) {
            nativeAdView.bodyView?.visibility = View.INVISIBLE
        } else {
            nativeAdView.bodyView?.visibility = View.VISIBLE
            (nativeAdView.bodyView as TextView).text = nativeAd.body
        }

        // Media
        nativeAdView.mediaView = nativeAdView.findViewById(R.id.ad_media)
        
        // Call To Action
        nativeAdView.callToActionView = nativeAdView.findViewById(R.id.ad_call_to_action)
        if (nativeAd.callToAction == null) {
            nativeAdView.callToActionView?.visibility = View.INVISIBLE
        } else {
            nativeAdView.callToActionView?.visibility = View.VISIBLE
            (nativeAdView.callToActionView as Button).text = nativeAd.callToAction
        }

        nativeAdView.setNativeAd(nativeAd)

        return nativeAdView
    }
}
