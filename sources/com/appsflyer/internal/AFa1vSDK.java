package com.appsflyer.internal;

import com.appsflyer.AFLogger;

@Deprecated
/* loaded from: classes12.dex */
public final class AFa1vSDK {
    private final AFa1ySDK AFAdRevenueData = new AFa1ySDK() { // from class: com.appsflyer.internal.AFa1vSDK.5
        @Override // com.appsflyer.internal.AFa1vSDK.AFa1ySDK
        public final Class<?> getMonetizationNetwork(String str) throws ClassNotFoundException {
            return Class.forName(str);
        }
    };

    public interface AFa1ySDK {
        Class<?> getMonetizationNetwork(String str) throws ClassNotFoundException;
    }

    public enum AFa1zSDK {
        ADOBE_AIR("android_adobe_air", "com.appsflyer.adobeair.AppsFlyerExtension"),
        ADOBE_MOBILE_SDK("android_adobe_mobile", "com.appsflyer.adobeextension.AppsFlyerAdobeExtension"),
        COCOS2DX("android_cocos2dx", "org.cocos2dx.lib.Cocos2dxActivity"),
        CORDOVA("android_cordova", "com.appsflyer.cordova.plugin.AppsFlyerPlugin"),
        DEFAULT("android_native", "android_native"),
        FLUTTER("android_flutter", "com.appsflyer.appsflyersdk.AppsflyerSdkPlugin"),
        M_PARTICLE("android_mparticle", "com.mparticle.kits.AppsFlyerKit"),
        NATIVE_SCRIPT("android_native_script", "com.tns.NativeScriptActivity"),
        EXPO("android_expo", "expo.modules.devmenu.react.DevMenuAwareReactActivity"),
        REACT_NATIVE("android_reactNative", "com.appsflyer.reactnative.RNAppsFlyerModule"),
        UNITY("android_unity", "com.appsflyer.unity.AppsFlyerAndroidWrapper"),
        UNREAL_ENGINE("android_unreal", "com.epicgames.ue4.GameActivity"),
        XAMARIN("android_xamarin", "mono.android.Runtime"),
        CAPACITOR("android_capacitor", "capacitor.plugin.appsflyer.sdk.AppsFlyerPlugin");

        final String getCurrencyIso4217Code;
        final String getMonetizationNetwork;

        AFa1zSDK(String str, String str2) {
            this.getCurrencyIso4217Code = str;
            this.getMonetizationNetwork = str2;
        }
    }

    private boolean AFAdRevenueData(String str) {
        try {
            this.AFAdRevenueData.getMonetizationNetwork(str);
            StringBuilder sb4 = new StringBuilder("Class: ");
            sb4.append(str);
            sb4.append(" is found.");
            AFLogger.afRDLog(sb4.toString());
            return true;
        } catch (ClassNotFoundException e14) {
            StringBuilder sb5 = new StringBuilder("Class: ");
            sb5.append(str);
            sb5.append(" is  not found. (Platform extension)");
            AFLogger.afErrorLogForExcManagerOnly(sb5.toString(), e14, true);
            return false;
        } catch (Throwable th4) {
            AFLogger.afErrorLog(th4.getMessage(), th4);
            return false;
        }
    }

    public final String getMonetizationNetwork() {
        for (AFa1zSDK aFa1zSDK : AFa1zSDK.values()) {
            if (AFAdRevenueData(aFa1zSDK.getMonetizationNetwork)) {
                return aFa1zSDK.getCurrencyIso4217Code;
            }
        }
        return AFa1zSDK.DEFAULT.getCurrencyIso4217Code;
    }
}
