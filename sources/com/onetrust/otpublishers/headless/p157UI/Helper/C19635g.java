package com.onetrust.otpublishers.headless.p157UI.Helper;

import android.content.SharedPreferences;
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
import com.onetrust.otpublishers.headless.p157UI.fragment.ViewOnClickListenerC19759j0;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19827c;

/* renamed from: com.onetrust.otpublishers.headless.UI.Helper.g */
/* loaded from: classes11.dex */
public class C19635g {
    /* renamed from: a */
    public boolean m55579a(@NonNull FragmentActivity fragmentActivity, @NonNull C19541a c19541a, OTConfiguration oTConfiguration, @NonNull OTUIDisplayReason oTUIDisplayReason, @NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        boolean z14;
        SharedPreferences sharedPreferences;
        SharedPreferences sharedPreferences2;
        SharedPreferencesC19595f sharedPreferencesC19595f2;
        boolean z15;
        boolean z16;
        if (C19598b.m55447l(fragmentActivity, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG)) {
            return false;
        }
        OTLogger.m55341a(4, "OneTrust", "Showing Preference Center");
        OTLogger.m55341a(4, "OneTrust", oTUIDisplayReason.logReason());
        C19542b c19542b = new C19542b(5);
        c19542b.f64781f = oTUIDisplayReason;
        SharedPreferences sharedPreferences3 = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        SharedPreferences sharedPreferencesM55392a = new C19593d(fragmentActivity, "OTT_DEFAULT_USER", false).m55392a();
        Boolean bool = Boolean.FALSE;
        SharedPreferencesC19595f sharedPreferencesC19595f3 = null;
        if (C19573z.m55339y(sharedPreferencesM55392a.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
            sharedPreferencesC19595f = new SharedPreferencesC19595f(fragmentActivity, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
            z14 = true;
        } else {
            sharedPreferencesC19595f = null;
            z14 = false;
        }
        StringBuilder sb4 = new StringBuilder();
        boolean z17 = z14;
        sb4.append("ui type ");
        if (z17) {
            sharedPreferences2 = sharedPreferences3;
            sharedPreferences = sharedPreferencesC19595f;
        } else {
            sharedPreferences = sharedPreferences3;
            sharedPreferences2 = sharedPreferences;
        }
        SharedPreferencesC19595f sharedPreferencesC19595f4 = sharedPreferencesC19595f;
        sb4.append(sharedPreferences.getInt("OT_UI_MODE_TYPE", 102));
        OTLogger.m55341a(4, "OneTrust", sb4.toString());
        if ((z17 ? sharedPreferencesC19595f4 : sharedPreferences2).getInt("OT_UI_MODE_TYPE", 102) == 101) {
            C19827c.m56035f(fragmentActivity, C5144j.m24186g(OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG, c19541a, 1, oTConfiguration), OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
        } else {
            ViewOnClickListenerC19759j0 viewOnClickListenerC19759j0M55878e = ViewOnClickListenerC19759j0.m55878e(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG, c19541a, oTConfiguration);
            if (oTConfiguration != null && oTConfiguration.issSncOTUIWithBYOUIMethodsEnabled()) {
                viewOnClickListenerC19759j0M55878e.f65930A = oTPublishersHeadlessSDK;
            }
            C19827c.m56035f(fragmentActivity, viewOnClickListenerC19759j0M55878e, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
        }
        if (c19541a != null) {
            c19541a.m55080a(c19542b);
        } else {
            OTLogger.m55341a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
        SharedPreferences sharedPreferences4 = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (C19573z.m55339y(fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
            sharedPreferencesC19595f2 = new SharedPreferencesC19595f(fragmentActivity, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
            z15 = true;
        } else {
            sharedPreferencesC19595f2 = null;
            z15 = false;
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
        }
        if (z16) {
            sharedPreferences5 = sharedPreferencesC19595f3;
        }
        sharedPreferences5.edit().putInt("OneTrustBannerShownToUser", 1).apply();
        return true;
    }
}
