package com.onetrust.otpublishers.headless.p157UI.Helper;

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import ar3.C5144j;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Event.C19541a;
import com.onetrust.otpublishers.headless.Internal.Event.C19542b;
import com.onetrust.otpublishers.headless.Internal.Helper.C19573z;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Internal.Preferences.SharedPreferencesC19595f;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason;
import com.onetrust.otpublishers.headless.p157UI.fragment.OTBannerFragment;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19827c;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import p308i3.C33545c;

/* renamed from: com.onetrust.otpublishers.headless.UI.Helper.f */
/* loaded from: classes11.dex */
public class C19634f {
    /* renamed from: a */
    public boolean m55578a(@NonNull FragmentActivity fragmentActivity, @NonNull C19541a eventListenerSetter, OTConfiguration oTConfiguration, @NonNull OTUIDisplayReason oTUIDisplayReason, @NonNull OTPublishersHeadlessSDK otPublishersHeadlessSDK) {
        boolean z14;
        SharedPreferences sharedPreferencesC19595f;
        SharedPreferences sharedPreferences;
        SharedPreferences sharedPreferences2;
        boolean z15;
        SharedPreferencesC19595f sharedPreferencesC19595f2;
        boolean z16;
        SharedPreferencesC19595f sharedPreferencesC19595f3;
        if (C19598b.m55447l(fragmentActivity, OTFragmentTags.OT_BANNER_FRAGMENT_TAG)) {
            return false;
        }
        SharedPreferences sharedPreferences3 = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        SharedPreferences sharedPreferencesM55392a = new C19593d(fragmentActivity, "OTT_DEFAULT_USER", false).m55392a();
        Boolean bool = Boolean.FALSE;
        if (C19573z.m55339y(sharedPreferencesM55392a.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
            sharedPreferencesC19595f = new SharedPreferencesC19595f(fragmentActivity, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
            z14 = true;
        } else {
            z14 = false;
            sharedPreferencesC19595f = null;
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append("ui type ");
        if (z14) {
            sharedPreferences2 = sharedPreferences3;
            sharedPreferences = sharedPreferencesC19595f;
        } else {
            sharedPreferences = sharedPreferences3;
            sharedPreferences2 = sharedPreferences;
        }
        boolean z17 = z14;
        sb4.append(sharedPreferences.getInt("OT_UI_MODE_TYPE", 102));
        OTLogger.m55341a(4, "OneTrust", sb4.toString());
        if (!z17) {
            sharedPreferencesC19595f = sharedPreferences2;
        }
        if (sharedPreferencesC19595f.getInt("OT_UI_MODE_TYPE", 102) == 101) {
            C19827c.m56035f(fragmentActivity, C5144j.m24186g(OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG, eventListenerSetter, 0, oTConfiguration), OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
        } else {
            OTBannerFragment.f66083o.getClass();
            Intrinsics.checkNotNullParameter(OTFragmentTags.OT_BANNER_FRAGMENT_TAG, "fragmentTag");
            Intrinsics.checkNotNullParameter(eventListenerSetter, "eventListenerSetter");
            Bundle bundleM99648b = C33545c.m99648b(TuplesKt.m122991a(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_BANNER_FRAGMENT_TAG));
            OTBannerFragment oTBannerFragment = new OTBannerFragment();
            oTBannerFragment.setArguments(bundleM99648b);
            oTBannerFragment.f66088g = eventListenerSetter;
            oTBannerFragment.f66089h = oTConfiguration;
            if (oTConfiguration != null && oTConfiguration.issSncOTUIWithBYOUIMethodsEnabled()) {
                Intrinsics.checkNotNullParameter(otPublishersHeadlessSDK, "otPublishersHeadlessSDK");
                oTBannerFragment.f66085d = otPublishersHeadlessSDK;
            }
            C19827c.m56035f(fragmentActivity, oTBannerFragment, OTFragmentTags.OT_BANNER_FRAGMENT_TAG);
        }
        OTLogger.m55341a(4, "OneTrust", "Showing Banner");
        OTLogger.m55341a(4, "OneTrust", oTUIDisplayReason.logReason());
        C19542b c19542b = new C19542b(1);
        c19542b.f64781f = oTUIDisplayReason;
        if (eventListenerSetter != null) {
            eventListenerSetter.m55080a(c19542b);
        } else {
            OTLogger.m55341a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
        SharedPreferences sharedPreferences4 = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (C19573z.m55339y(fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
            sharedPreferencesC19595f2 = new SharedPreferencesC19595f(fragmentActivity, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
            z15 = true;
        } else {
            z15 = false;
            sharedPreferencesC19595f2 = null;
        }
        if (z15) {
            sharedPreferences4 = sharedPreferencesC19595f2;
        }
        if (sharedPreferences4.getInt("OneTrustBannerShownToUser", -1) >= 1) {
            return true;
        }
        SharedPreferences sharedPreferences5 = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (C19573z.m55339y(fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
            sharedPreferencesC19595f3 = new SharedPreferencesC19595f(fragmentActivity, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
            z16 = true;
        } else {
            z16 = false;
            sharedPreferencesC19595f3 = null;
        }
        if (z16) {
            sharedPreferences5 = sharedPreferencesC19595f3;
        }
        sharedPreferences5.edit().putInt("OneTrustBannerShownToUser", 1).apply();
        return true;
    }
}
