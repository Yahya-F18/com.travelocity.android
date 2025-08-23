package com.onetrust.otpublishers.headless.Public;

import android.app.UiModeManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import ar3.C5144j;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Event.C19541a;
import com.onetrust.otpublishers.headless.Internal.Helper.C19543a;
import com.onetrust.otpublishers.headless.Internal.Helper.C19544a0;
import com.onetrust.otpublishers.headless.Internal.Helper.C19546b0;
import com.onetrust.otpublishers.headless.Internal.Helper.C19547c;
import com.onetrust.otpublishers.headless.Internal.Helper.C19552e0;
import com.onetrust.otpublishers.headless.Internal.Helper.C19557j;
import com.onetrust.otpublishers.headless.Internal.Helper.C19560m;
import com.onetrust.otpublishers.headless.Internal.Helper.C19561n;
import com.onetrust.otpublishers.headless.Internal.Helper.C19568u;
import com.onetrust.otpublishers.headless.Internal.Helper.C19571x;
import com.onetrust.otpublishers.headless.Internal.Helper.C19573z;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Models.C19577d;
import com.onetrust.otpublishers.headless.Internal.Network.C19584g;
import com.onetrust.otpublishers.headless.Internal.Network.C19588k;
import com.onetrust.otpublishers.headless.Internal.Network.C19589l;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19591b;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19594e;
import com.onetrust.otpublishers.headless.Internal.Preferences.SharedPreferencesC19595f;
import com.onetrust.otpublishers.headless.Internal.profile.C19602d;
import com.onetrust.otpublishers.headless.Internal.upgrade.C19616a;
import com.onetrust.otpublishers.headless.Public.DataModel.OTCache;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.DataModel.OTGeolocationModel;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProfileSyncParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTRenameProfileParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTSdkParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTUXParams;
import com.onetrust.otpublishers.headless.Public.Keys.OTBroadcastServiceKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseType;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19638j;
import com.onetrust.otpublishers.headless.p157UI.adapter.C19688j;
import com.onetrust.otpublishers.headless.p157UI.fragment.OTBannerFragment;
import com.onetrust.otpublishers.headless.p157UI.fragment.OTSDKListFragment;
import com.onetrust.otpublishers.headless.p157UI.fragment.OTVendorListFragment;
import com.onetrust.otpublishers.headless.p157UI.fragment.ViewOnClickListenerC19744f1;
import com.onetrust.otpublishers.headless.p157UI.fragment.ViewOnClickListenerC19747g0;
import com.onetrust.otpublishers.headless.p157UI.fragment.ViewOnClickListenerC19759j0;
import com.onetrust.otpublishers.headless.p157UI.fragment.ViewOnClickListenerC19771m0;
import com.onetrust.otpublishers.headless.p157UI.fragment.ViewOnClickListenerC19814x;
import com.onetrust.otpublishers.headless.p157UI.fragment.ViewOnClickListenerC19821y2;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19827c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class OTPublishersHeadlessSDK {
    public static final String VENDOR_DETAILS_ERROR_MSG = "Error in getting vendorDetails , error = ";

    /* renamed from: a */
    public Context f65054a;

    /* renamed from: b */
    public C19561n f65055b;

    /* renamed from: c */
    public OTVendorUtils f65056c;

    /* renamed from: d */
    public C19552e0 f65057d;

    /* renamed from: e */
    public String f65058e;

    /* renamed from: f */
    public String f65059f;

    /* renamed from: g */
    public C19541a f65060g;

    public OTPublishersHeadlessSDK(@NonNull Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f65054a = applicationContext;
        this.f65055b = new C19561n(applicationContext);
        this.f65056c = new OTVendorUtils(getVendorListData(), getVendorListData(OTVendorListMode.GOOGLE), getVendorListData(OTVendorListMode.GENERAL));
        this.f65060g = new C19541a();
        this.f65057d = new C19552e0(this.f65054a);
    }

    @Keep
    public static void enableOTSDKLog(int i14) {
        OTLogger.f64856a = i14;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0086 A[Catch: Exception -> 0x0060, TRY_LEAVE, TryCatch #0 {Exception -> 0x0060, blocks: (B:9:0x004e, B:11:0x005a, B:18:0x0080, B:20:0x0086, B:17:0x007b, B:16:0x0063), top: B:28:0x004e, inners: #1 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m55558a(@androidx.annotation.NonNull androidx.fragment.app.FragmentActivity r12, com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r13) {
        /*
            r11 = this;
            java.lang.String r1 = "OneTrust"
            android.content.Context r0 = r11.f65054a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "com.onetrust.otpublishers.headless.preference"
            r2.append(r3)
            java.lang.String r3 = "OTT_DEFAULT_USER"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r4 = 0
            android.content.SharedPreferences r2 = r0.getSharedPreferences(r2, r4)
            com.onetrust.otpublishers.headless.Internal.Preferences.d r5 = new com.onetrust.otpublishers.headless.Internal.Preferences.d
            r5.<init>(r0, r3, r4)
            android.content.SharedPreferences r3 = r5.m55392a()
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r3 = r3.getString(r6, r5)
            boolean r3 = com.onetrust.otpublishers.headless.Internal.Helper.C19573z.m55339y(r3, r4)
            java.lang.String r5 = ""
            if (r3 == 0) goto L49
            java.lang.String r3 = "OT_ACTIVE_PROFILE_ID"
            java.lang.String r3 = r2.getString(r3, r5)
            com.onetrust.otpublishers.headless.Internal.Preferences.f r4 = new com.onetrust.otpublishers.headless.Internal.Preferences.f
            r4.<init>(r0, r2, r3)
            r0 = 1
            r10 = r4
            r4 = r0
            r0 = r10
            goto L4a
        L49:
            r0 = 0
        L4a:
            if (r4 == 0) goto L4d
            r2 = r0
        L4d:
            r3 = 6
            java.lang.String r0 = "OTT_CULTURE_DOMAIN_DATA"
            java.lang.String r0 = r2.getString(r0, r5)     // Catch: java.lang.Exception -> L60
            boolean r2 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r0)     // Catch: java.lang.Exception -> L60
            if (r2 != 0) goto L7b
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L60 org.json.JSONException -> L62
            r2.<init>(r0)     // Catch: java.lang.Exception -> L60 org.json.JSONException -> L62
            goto L80
        L60:
            r0 = move-exception
            goto L8b
        L62:
            r0 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L60
            r2.<init>()     // Catch: java.lang.Exception -> L60
            java.lang.String r4 = "error while returning culture domain data, err: "
            r2.append(r4)     // Catch: java.lang.Exception -> L60
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Exception -> L60
            r2.append(r0)     // Catch: java.lang.Exception -> L60
            java.lang.String r0 = r2.toString()     // Catch: java.lang.Exception -> L60
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.m55341a(r3, r1, r0)     // Catch: java.lang.Exception -> L60
        L7b:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L60
            r2.<init>()     // Catch: java.lang.Exception -> L60
        L80:
            int r0 = r2.length()     // Catch: java.lang.Exception -> L60
            if (r0 <= 0) goto La4
            java.lang.String r5 = r2.toString()     // Catch: java.lang.Exception -> L60
            goto La4
        L8b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "empty data as SDK not yet initialized "
            r2.append(r4)
            java.lang.String r0 = r0.getMessage()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r2 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.m55341a(r2, r1, r0)
        La4:
            boolean r0 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r5)
            if (r0 != 0) goto Lc3
            com.onetrust.otpublishers.headless.UI.Helper.f r4 = new com.onetrust.otpublishers.headless.UI.Helper.f
            r4.<init>()
            com.onetrust.otpublishers.headless.Internal.Event.a r6 = r11.f65060g
            com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason r8 = new com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason
            r0 = 110(0x6e, float:1.54E-43)
            java.lang.String r1 = com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason.getResponseMessage(r0)
            r8.<init>(r0, r1)
            r9 = r11
            r5 = r12
            r7 = r13
            r4.m55578a(r5, r6, r7, r8, r9)
            goto Lcf
        Lc3:
            r9 = r11
            android.content.Context r11 = r9.f65054a
            int r12 = com.onetrust.otpublishers.headless.C19617R.string.str_ot_renderui_error_msg
            java.lang.String r11 = r11.getString(r12)
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.m55341a(r3, r1, r11)
        Lcf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK.m55558a(androidx.fragment.app.FragmentActivity, com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration):void");
    }

    @Keep
    public void addEventListener(@NonNull FragmentActivity fragmentActivity, @NonNull OTEventListener oTEventListener) {
        if (!C19827c.m56039j(fragmentActivity, "OTPublishersHeadlessSDK")) {
            OTLogger.m55341a(5, "OneTrust", "addEventListener: activity passed - null");
            return;
        }
        addEventListener(oTEventListener);
        C19541a eventListenerSetter = this.f65060g;
        ArrayList arrayList = new ArrayList();
        arrayList.add(OTFragmentTags.OT_BANNER_FRAGMENT_TAG);
        arrayList.add(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
        arrayList.add(OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG);
        arrayList.add(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
        arrayList.add(OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
        arrayList.add(OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
        arrayList.add(OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
        arrayList.add(OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG);
        arrayList.add(OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
        for (int i14 = 0; i14 < arrayList.size(); i14++) {
            String str = (String) arrayList.get(i14);
            Fragment fragmentM18177o0 = C19598b.m55447l(fragmentActivity, str) ? fragmentActivity.getSupportFragmentManager().m18177o0(str) : null;
            if (fragmentM18177o0 instanceof OTBannerFragment) {
                OTBannerFragment oTBannerFragment = (OTBannerFragment) fragmentM18177o0;
                oTBannerFragment.getClass();
                Intrinsics.checkNotNullParameter(eventListenerSetter, "eventListenerSetter");
                oTBannerFragment.f66088g = eventListenerSetter;
            }
            if (fragmentM18177o0 instanceof ViewOnClickListenerC19759j0) {
                ((ViewOnClickListenerC19759j0) fragmentM18177o0).f65934E = eventListenerSetter;
            }
            if (fragmentM18177o0 instanceof ViewOnClickListenerC19747g0) {
                ((ViewOnClickListenerC19747g0) fragmentM18177o0).f65910v0 = eventListenerSetter;
            }
            if (fragmentM18177o0 instanceof OTVendorListFragment) {
                OTVendorListFragment oTVendorListFragment = (OTVendorListFragment) fragmentM18177o0;
                oTVendorListFragment.getClass();
                Intrinsics.checkNotNullParameter(eventListenerSetter, "eventListenerSetter");
                oTVendorListFragment.f66002f = eventListenerSetter;
            }
        }
    }

    @Keep
    public void appendCustomDataElements(@NonNull JSONObject jSONObject) {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        Context context = this.f65054a;
        new JSONObject();
        boolean z14 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (C19573z.m55339y(new C19593d(context, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z14 = true;
            sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            sharedPreferencesC19595f = null;
        }
        if (z14) {
            sharedPreferences = sharedPreferencesC19595f;
        }
        sharedPreferences.edit().putString("OT_DS_DATA_ELEMENT_OBJECT", jSONObject.toString()).apply();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0086 A[Catch: Exception -> 0x0060, TRY_LEAVE, TryCatch #0 {Exception -> 0x0060, blocks: (B:9:0x004e, B:11:0x005a, B:18:0x0080, B:20:0x0086, B:17:0x007b, B:16:0x0063), top: B:28:0x004e, inners: #1 }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m55561b(@androidx.annotation.NonNull androidx.fragment.app.FragmentActivity r12, com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r13) {
        /*
            r11 = this;
            java.lang.String r1 = "OneTrust"
            android.content.Context r0 = r11.f65054a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "com.onetrust.otpublishers.headless.preference"
            r2.append(r3)
            java.lang.String r3 = "OTT_DEFAULT_USER"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r4 = 0
            android.content.SharedPreferences r2 = r0.getSharedPreferences(r2, r4)
            com.onetrust.otpublishers.headless.Internal.Preferences.d r5 = new com.onetrust.otpublishers.headless.Internal.Preferences.d
            r5.<init>(r0, r3, r4)
            android.content.SharedPreferences r3 = r5.m55392a()
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r3 = r3.getString(r6, r5)
            boolean r3 = com.onetrust.otpublishers.headless.Internal.Helper.C19573z.m55339y(r3, r4)
            java.lang.String r5 = ""
            if (r3 == 0) goto L49
            java.lang.String r3 = "OT_ACTIVE_PROFILE_ID"
            java.lang.String r3 = r2.getString(r3, r5)
            com.onetrust.otpublishers.headless.Internal.Preferences.f r4 = new com.onetrust.otpublishers.headless.Internal.Preferences.f
            r4.<init>(r0, r2, r3)
            r0 = 1
            r10 = r4
            r4 = r0
            r0 = r10
            goto L4a
        L49:
            r0 = 0
        L4a:
            if (r4 == 0) goto L4d
            r2 = r0
        L4d:
            r3 = 6
            java.lang.String r0 = "OTT_CULTURE_DOMAIN_DATA"
            java.lang.String r0 = r2.getString(r0, r5)     // Catch: java.lang.Exception -> L60
            boolean r2 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r0)     // Catch: java.lang.Exception -> L60
            if (r2 != 0) goto L7b
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L60 org.json.JSONException -> L62
            r2.<init>(r0)     // Catch: java.lang.Exception -> L60 org.json.JSONException -> L62
            goto L80
        L60:
            r0 = move-exception
            goto L8b
        L62:
            r0 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L60
            r2.<init>()     // Catch: java.lang.Exception -> L60
            java.lang.String r4 = "error while returning culture domain data, err: "
            r2.append(r4)     // Catch: java.lang.Exception -> L60
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Exception -> L60
            r2.append(r0)     // Catch: java.lang.Exception -> L60
            java.lang.String r0 = r2.toString()     // Catch: java.lang.Exception -> L60
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.m55341a(r3, r1, r0)     // Catch: java.lang.Exception -> L60
        L7b:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L60
            r2.<init>()     // Catch: java.lang.Exception -> L60
        L80:
            int r0 = r2.length()     // Catch: java.lang.Exception -> L60
            if (r0 <= 0) goto La4
            java.lang.String r5 = r2.toString()     // Catch: java.lang.Exception -> L60
            goto La4
        L8b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "empty data as SDK not yet initialized "
            r2.append(r4)
            java.lang.String r0 = r0.getMessage()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r2 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.m55341a(r2, r1, r0)
        La4:
            boolean r0 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r5)
            if (r0 != 0) goto Lc3
            com.onetrust.otpublishers.headless.UI.Helper.g r4 = new com.onetrust.otpublishers.headless.UI.Helper.g
            r4.<init>()
            com.onetrust.otpublishers.headless.Internal.Event.a r6 = r11.f65060g
            com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason r8 = new com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason
            r0 = 210(0xd2, float:2.94E-43)
            java.lang.String r1 = com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason.getResponseMessage(r0)
            r8.<init>(r0, r1)
            r9 = r11
            r5 = r12
            r7 = r13
            r4.m55579a(r5, r6, r7, r8, r9)
            goto Lcf
        Lc3:
            r9 = r11
            android.content.Context r11 = r9.f65054a
            int r12 = com.onetrust.otpublishers.headless.C19617R.string.str_ot_renderui_error_msg
            java.lang.String r11 = r11.getString(r12)
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.m55341a(r3, r1, r11)
        Lcf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK.m55561b(androidx.fragment.app.FragmentActivity, com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x01b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void callSetupUI(@androidx.annotation.NonNull androidx.fragment.app.FragmentActivity r18, int r19, com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 635
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK.callSetupUI(androidx.fragment.app.FragmentActivity, int, com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004b A[Catch: Exception -> 0x0025, TRY_LEAVE, TryCatch #2 {Exception -> 0x0025, blocks: (B:3:0x000f, B:5:0x001f, B:12:0x0045, B:14:0x004b, B:11:0x0040, B:10:0x0028), top: B:52:0x000f, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void callShowConsentPreferencesUI(@androidx.annotation.NonNull androidx.fragment.app.FragmentActivity r7, com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r8) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK.callShowConsentPreferencesUI(androidx.fragment.app.FragmentActivity, com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration):void");
    }

    @Keep
    public void clearOTSDKConfigurationData() {
        this.f65054a.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).edit().clear().apply();
    }

    @Keep
    public void clearOTSDKData() {
        new C19598b().m55461F(this.f65054a);
        reInitiateLocalVariable();
    }

    @Keep
    public void deleteProfile(String str, @NonNull OTCallback oTCallback) {
        if (str == null || C19598b.m55455u(str)) {
            OTLogger.m55341a(5, "OneTrust", "Empty profileId passed to delete the profile.");
            oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 13, this.f65054a.getResources().getString(C19617R.string.ott_profile_delete_profile_error), ""));
            return;
        }
        new C19602d(this.f65054a).m55487i(str, this, oTCallback, this.f65054a.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getBoolean("OT_MULTI_PROFILE_DOWNLOAD_DATA_AFTER_SWITCH", false), this.f65058e, this.f65059f);
        reInitiateLocalVariable();
    }

    @Keep
    public void dismissUI(@NonNull FragmentActivity fragmentActivity) {
        if (!isOTUIPresent(fragmentActivity)) {
            OTLogger.m55341a(5, "OTPublishersHeadlessSDK", "No OneTrust UI is present.");
            return;
        }
        try {
            if (C19598b.m55447l(fragmentActivity, OTFragmentTags.OT_BANNER_FRAGMENT_TAG)) {
                Fragment fragmentM18177o0 = fragmentActivity.getSupportFragmentManager().m18177o0(OTFragmentTags.OT_BANNER_FRAGMENT_TAG);
                if (fragmentM18177o0 instanceof OTBannerFragment) {
                    ((OTBannerFragment) fragmentM18177o0).dismiss();
                }
            }
            if (C19598b.m55447l(fragmentActivity, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG)) {
                Fragment fragmentM18177o02 = fragmentActivity.getSupportFragmentManager().m18177o0(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
                if (fragmentM18177o02 instanceof ViewOnClickListenerC19759j0) {
                    ((ViewOnClickListenerC19759j0) fragmentM18177o02).dismiss();
                }
            }
            if (C19598b.m55447l(fragmentActivity, OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG)) {
                Fragment fragmentM18177o03 = fragmentActivity.getSupportFragmentManager().m18177o0(OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG);
                if (fragmentM18177o03 instanceof ViewOnClickListenerC19747g0) {
                    ((ViewOnClickListenerC19747g0) fragmentM18177o03).dismiss();
                }
            }
            if (C19598b.m55447l(fragmentActivity, OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG)) {
                Fragment fragmentM18177o04 = fragmentActivity.getSupportFragmentManager().m18177o0(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
                if (fragmentM18177o04 instanceof OTVendorListFragment) {
                    ((OTVendorListFragment) fragmentM18177o04).dismiss();
                }
            }
            if (C19598b.m55447l(fragmentActivity, OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG)) {
                Fragment fragmentM18177o05 = fragmentActivity.getSupportFragmentManager().m18177o0(OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
                if (fragmentM18177o05 instanceof ViewOnClickListenerC19821y2) {
                    ((ViewOnClickListenerC19821y2) fragmentM18177o05).dismiss();
                }
            }
            if (C19598b.m55447l(fragmentActivity, OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG)) {
                Fragment fragmentM18177o06 = fragmentActivity.getSupportFragmentManager().m18177o0(OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
                if (fragmentM18177o06 instanceof OTSDKListFragment) {
                    ((OTSDKListFragment) fragmentM18177o06).dismiss();
                }
            }
            if (C19598b.m55447l(fragmentActivity, OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG)) {
                Fragment fragmentM18177o07 = fragmentActivity.getSupportFragmentManager().m18177o0(OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
                if (fragmentM18177o07 instanceof ViewOnClickListenerC19771m0) {
                    ((ViewOnClickListenerC19771m0) fragmentM18177o07).dismiss();
                }
            }
            if (C19598b.m55447l(fragmentActivity, OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG)) {
                Fragment fragmentM18177o08 = fragmentActivity.getSupportFragmentManager().m18177o0(OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG);
                if (fragmentM18177o08 instanceof ViewOnClickListenerC19744f1) {
                    ((ViewOnClickListenerC19744f1) fragmentM18177o08).dismiss();
                }
            }
            if (C19598b.m55447l(fragmentActivity, OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG)) {
                Fragment fragmentM18177o09 = fragmentActivity.getSupportFragmentManager().m18177o0(OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
                if (fragmentM18177o09 instanceof C5144j) {
                    ((C5144j) fragmentM18177o09).dismiss();
                }
            }
            if (C19598b.m55447l(fragmentActivity, OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG)) {
                Fragment fragmentM18177o010 = fragmentActivity.getSupportFragmentManager().m18177o0(OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
                if (fragmentM18177o010 instanceof ViewOnClickListenerC19814x) {
                    ((ViewOnClickListenerC19814x) fragmentM18177o010).dismiss();
                }
            }
        } catch (Exception e14) {
            OTLogger.m55341a(6, "UIUtils", "Something went wrong while closing UI: " + e14.getMessage());
        }
    }

    @Keep
    public int getAgeGatePromptValue() {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        Context context = this.f65054a;
        boolean z14 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (C19573z.m55339y(new C19593d(context, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z14 = true;
            sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            sharedPreferencesC19595f = null;
        }
        if (z14) {
            sharedPreferences = sharedPreferencesC19595f;
        }
        int i14 = sharedPreferences.getInt("OT_AGE_GATE_USER_CONSENT_STATUS", -1);
        OTLogger.m55341a(3, "AgeGateConsentHandler", "Default Age Gate Consent status :" + i14);
        return i14;
    }

    @Keep
    public JSONObject getBannerData() {
        Context context = this.f65054a;
        C19593d c19593d = new C19593d(context, "OTT_DEFAULT_USER");
        new C19594e(context);
        new C19577d(context);
        String string = c19593d.m55392a().getString("OTT_BANNER_DATA", null);
        if (C19598b.m55455u(string)) {
            return null;
        }
        return new JSONObject(string);
    }

    @NonNull
    @Keep
    public JSONObject getCommonData() {
        String string = new C19593d(this.f65054a, "OTT_DEFAULT_USER").m55392a().getString("OTT_CULTURE_COMMON_DATA", "");
        if (!C19598b.m55455u(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "OneTrust", "error while returning common data, err: " + e14.getMessage());
            }
        }
        return new JSONObject();
    }

    @Keep
    public int getConsentStatusForGroupId(@NonNull String str) {
        return new C19594e(this.f65054a).m55400a(str);
    }

    @Keep
    public int getConsentStatusForSDKId(@NonNull String str) {
        return this.f65055b.f64830g.m55089a(str, false);
    }

    @Keep
    public String getCurrentActiveProfile() {
        return new C19593d(this.f65054a, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ACTIVE_PROFILE_ID", "");
    }

    @NonNull
    @Keep
    public JSONObject getDomainGroupData() {
        String string = new C19593d(this.f65054a, "OTT_DEFAULT_USER").m55392a().getString("OTT_CULTURE_DOMAIN_DATA", "");
        if (!C19598b.m55455u(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "OneTrust", "error while returning culture domain data, err: " + e14.getMessage());
            }
        }
        return new JSONObject();
    }

    @NonNull
    @Keep
    public JSONObject getDomainInfo() {
        String string = new C19593d(this.f65054a, "OTT_DEFAULT_USER").m55392a().getString("OTT_DOMAIN_DATA", "");
        if (!C19598b.m55455u(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "OneTrust", "error while returning domain data, err: " + e14.getMessage());
            }
        }
        return new JSONObject();
    }

    @Keep
    public OTGeolocationModel getLastDataDownloadedLocation() {
        String string = new C19593d(this.f65054a, "OTT_DEFAULT_USER").m55392a().getString("OT_DATA_DOWNLOADED_GEO_LOCATION", "");
        if (C19598b.m55455u(string)) {
            return null;
        }
        OTGeolocationModel oTGeolocationModel = new OTGeolocationModel();
        try {
            JSONObject jSONObject = new JSONObject(string);
            oTGeolocationModel.country = jSONObject.optString("country");
            oTGeolocationModel.state = jSONObject.optString("state");
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "GLDataHandler", "error in formatting ott data with err = " + e14.getMessage());
        }
        return oTGeolocationModel;
    }

    @Keep
    public OTGeolocationModel getLastUserConsentedLocation() {
        String string = new C19593d(this.f65054a, "OTT_DEFAULT_USER").m55392a().getString("OT_CONSENTED_LOCATION", "");
        if (C19598b.m55455u(string)) {
            return null;
        }
        OTGeolocationModel oTGeolocationModel = new OTGeolocationModel();
        try {
            JSONObject jSONObject = new JSONObject(string);
            oTGeolocationModel.country = jSONObject.optString("country");
            oTGeolocationModel.state = jSONObject.optString("state");
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "GLDataHandler", "error in formatting ott data with err = " + e14.getMessage());
        }
        return oTGeolocationModel;
    }

    @NonNull
    @Keep
    public OTCache getOTCache() {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        Context context = this.f65054a;
        OTCache.OTCacheBuilder oTCacheBuilderNewInstance = OTCache.OTCacheBuilder.newInstance();
        boolean z14 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (C19573z.m55339y(context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z14 = true;
            sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            sharedPreferencesC19595f = null;
        }
        if (z14) {
            sharedPreferences = sharedPreferencesC19595f;
        }
        String string = sharedPreferences.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
        oTCacheBuilderNewInstance.setDataSubjectIdentifier(string != null ? string : "");
        return oTCacheBuilderNewInstance.build();
    }

    @Keep
    public String getOTConsentJSForWebView() {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        boolean z14;
        Context context = this.f65054a;
        C19547c c19547c = new C19547c(context);
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (C19573z.m55339y(new C19593d(context, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z14 = true;
        } else {
            sharedPreferencesC19595f = null;
            z14 = false;
        }
        if (z14) {
            sharedPreferences = sharedPreferencesC19595f;
        }
        if (!"0".equals(sharedPreferences.getString("OTT_LAST_GIVEN_CONSENT", "0"))) {
            return c19547c.m55100b(true);
        }
        OTLogger.m55341a(3, "WebviewConsentHelper", "WebviewConsent : user is not interacted, returning default ccpa, groups values. ");
        return c19547c.m55100b(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x01a6  */
    @androidx.annotation.Keep
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.onetrust.otpublishers.headless.gcm.consent.OTGoogleConsentModeData getOTGoogleConsentModeData() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 667
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK.getOTGoogleConsentModeData():com.onetrust.otpublishers.headless.gcm.consent.OTGoogleConsentModeData");
    }

    @NonNull
    @Keep
    public OTVendorUtils getOtVendorUtils() {
        return this.f65056c;
    }

    @Keep
    public JSONObject getPreferenceCenterData() {
        String string = new C19593d(this.f65054a, "OTT_DEFAULT_USER").m55392a().getString("OTT_PC_DATA", null);
        if (C19598b.m55455u(string)) {
            return null;
        }
        return new JSONObject(string);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004b A[Catch: Exception -> 0x0024, TRY_LEAVE, TryCatch #1 {Exception -> 0x0024, blocks: (B:3:0x000e, B:5:0x001e, B:12:0x0045, B:14:0x004b, B:11:0x0040, B:10:0x0027), top: B:29:0x000e, inners: #0 }] */
    @androidx.annotation.Keep
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int getPurposeConsentLocal(@androidx.annotation.NonNull java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = "OneTrust"
            java.lang.String r1 = ""
            android.content.Context r2 = r6.f65054a
            com.onetrust.otpublishers.headless.Internal.Preferences.d r3 = new com.onetrust.otpublishers.headless.Internal.Preferences.d
            java.lang.String r4 = "OTT_DEFAULT_USER"
            r3.<init>(r2, r4)
            r2 = 3
            android.content.SharedPreferences r3 = r3.m55392a()     // Catch: java.lang.Exception -> L24
            java.lang.String r4 = "OTT_CULTURE_DOMAIN_DATA"
            java.lang.String r3 = r3.getString(r4, r1)     // Catch: java.lang.Exception -> L24
            boolean r4 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r3)     // Catch: java.lang.Exception -> L24
            if (r4 != 0) goto L40
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Exception -> L24 org.json.JSONException -> L26
            r4.<init>(r3)     // Catch: java.lang.Exception -> L24 org.json.JSONException -> L26
            goto L45
        L24:
            r3 = move-exception
            goto L50
        L26:
            r3 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L24
            r4.<init>()     // Catch: java.lang.Exception -> L24
            java.lang.String r5 = "error while returning culture domain data, err: "
            r4.append(r5)     // Catch: java.lang.Exception -> L24
            java.lang.String r3 = r3.getMessage()     // Catch: java.lang.Exception -> L24
            r4.append(r3)     // Catch: java.lang.Exception -> L24
            java.lang.String r3 = r4.toString()     // Catch: java.lang.Exception -> L24
            r4 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.m55341a(r4, r0, r3)     // Catch: java.lang.Exception -> L24
        L40:
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Exception -> L24
            r4.<init>()     // Catch: java.lang.Exception -> L24
        L45:
            int r3 = r4.length()     // Catch: java.lang.Exception -> L24
            if (r3 <= 0) goto L68
            java.lang.String r1 = r4.toString()     // Catch: java.lang.Exception -> L24
            goto L68
        L50:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "empty data as SDK not yet initialized "
            r4.append(r5)
            java.lang.String r3 = r3.getMessage()
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.m55341a(r2, r0, r3)
        L68:
            boolean r0 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r1)
            r1 = -1
            r3 = 5
            java.lang.String r4 = "Purpose Consent Update for id "
            java.lang.String r5 = "OTPublishersHeadlessSDK"
            if (r0 == 0) goto L8c
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r4)
            r6.append(r7)
            java.lang.String r7 = " : -1, SDK not finished processing"
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.m55341a(r3, r5, r6)
            return r1
        L8c:
            boolean r0 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r7)
            if (r0 == 0) goto L98
            java.lang.String r6 = "Empty purpose id passed to get Purpose Consent Update"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.m55341a(r3, r5, r6)
            return r1
        L98:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r4)
            r0.append(r7)
            java.lang.String r1 = " : "
            r0.append(r1)
            com.onetrust.otpublishers.headless.Internal.Helper.n r1 = r6.f65055b
            int r1 = r1.m55241p(r7)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.m55341a(r2, r5, r0)
            com.onetrust.otpublishers.headless.Internal.Helper.n r6 = r6.f65055b
            int r6 = r6.m55241p(r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK.getPurposeConsentLocal(java.lang.String):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004b A[Catch: Exception -> 0x0024, TRY_LEAVE, TryCatch #1 {Exception -> 0x0024, blocks: (B:3:0x000e, B:5:0x001e, B:12:0x0045, B:14:0x004b, B:11:0x0040, B:10:0x0027), top: B:35:0x000e, inners: #0 }] */
    @androidx.annotation.Keep
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int getPurposeLegitInterestLocal(@androidx.annotation.NonNull java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = "OneTrust"
            java.lang.String r1 = ""
            android.content.Context r2 = r6.f65054a
            com.onetrust.otpublishers.headless.Internal.Preferences.d r3 = new com.onetrust.otpublishers.headless.Internal.Preferences.d
            java.lang.String r4 = "OTT_DEFAULT_USER"
            r3.<init>(r2, r4)
            r2 = 3
            android.content.SharedPreferences r3 = r3.m55392a()     // Catch: java.lang.Exception -> L24
            java.lang.String r4 = "OTT_CULTURE_DOMAIN_DATA"
            java.lang.String r3 = r3.getString(r4, r1)     // Catch: java.lang.Exception -> L24
            boolean r4 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r3)     // Catch: java.lang.Exception -> L24
            if (r4 != 0) goto L40
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Exception -> L24 org.json.JSONException -> L26
            r4.<init>(r3)     // Catch: java.lang.Exception -> L24 org.json.JSONException -> L26
            goto L45
        L24:
            r3 = move-exception
            goto L50
        L26:
            r3 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L24
            r4.<init>()     // Catch: java.lang.Exception -> L24
            java.lang.String r5 = "error while returning culture domain data, err: "
            r4.append(r5)     // Catch: java.lang.Exception -> L24
            java.lang.String r3 = r3.getMessage()     // Catch: java.lang.Exception -> L24
            r4.append(r3)     // Catch: java.lang.Exception -> L24
            java.lang.String r3 = r4.toString()     // Catch: java.lang.Exception -> L24
            r4 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.m55341a(r4, r0, r3)     // Catch: java.lang.Exception -> L24
        L40:
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Exception -> L24
            r4.<init>()     // Catch: java.lang.Exception -> L24
        L45:
            int r3 = r4.length()     // Catch: java.lang.Exception -> L24
            if (r3 <= 0) goto L68
            java.lang.String r1 = r4.toString()     // Catch: java.lang.Exception -> L24
            goto L68
        L50:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "empty data as SDK not yet initialized "
            r4.append(r5)
            java.lang.String r3 = r3.getMessage()
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.m55341a(r2, r0, r3)
        L68:
            boolean r0 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r1)
            java.lang.String r1 = "Purpose Legitimate Interest Update for id "
            r3 = -1
            r4 = 5
            java.lang.String r5 = "OTPublishersHeadlessSDK"
            if (r0 == 0) goto L8c
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r1)
            r6.append(r7)
            java.lang.String r7 = " : -1, SDK not finished processing"
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.m55341a(r4, r5, r6)
            return r3
        L8c:
            boolean r0 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r7)
            if (r0 == 0) goto L98
            java.lang.String r6 = "Empty purpose id passed to get Purpose LegitInterest update."
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.m55341a(r4, r5, r6)
            return r3
        L98:
            java.lang.String r0 = "IABV2"
            boolean r0 = r7.startsWith(r0)
            if (r0 != 0) goto Lc0
            java.lang.String r0 = "IAB2V2"
            boolean r0 = r7.startsWith(r0)
            if (r0 != 0) goto Lc0
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r1)
            r6.append(r7)
            java.lang.String r7 = " : -1, Invalid purposeId"
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.m55341a(r4, r5, r6)
            return r3
        Lc0:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Purpose Legit Interest Update for id "
            r0.append(r1)
            r0.append(r7)
            java.lang.String r1 = " : "
            r0.append(r1)
            com.onetrust.otpublishers.headless.Internal.Helper.n r1 = r6.f65055b
            int r1 = r1.m55245t(r7)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.m55341a(r2, r5, r0)
            com.onetrust.otpublishers.headless.Internal.Helper.n r6 = r6.f65055b
            int r6 = r6.m55245t(r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK.getPurposeLegitInterestLocal(java.lang.String):int");
    }

    @Keep
    public int getUCPurposeConsent(@NonNull String str) {
        if (!C19598b.m55455u(str)) {
            return this.f65057d.m55182u(str);
        }
        OTLogger.m55341a(5, "OTPublishersHeadlessSDK", "Invalid id passed to get Purposes Consent Status");
        return -1;
    }

    public C19552e0 getUcpHandler() {
        return this.f65057d;
    }

    @Keep
    public int getVendorCount(@NonNull String str) {
        JSONObject jSONObject;
        String string = new C19593d(this.f65054a, "OTT_DEFAULT_USER").m55392a().getString("OT_VENDOR_COUNT_FOR_CATEGORIES", "");
        OTLogger.m55341a(3, "IAB2V2Flow", "Getting vendorCountForCategoryString = " + string);
        if (C19598b.m55455u(string)) {
            jSONObject = new JSONObject();
        } else {
            try {
                jSONObject = new JSONObject(string);
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "OTSPUtils", "Error on getting vendor count for categories : " + e14.getMessage());
            }
        }
        if (jSONObject.length() == 0) {
            OTLogger.m55341a(6, "OneTrust", "getVendorCount: Vendor count data not found");
            return -1;
        }
        if (C19598b.m55455u(str) || !jSONObject.has(str)) {
            OTLogger.m55341a(6, "OneTrust", "getVendorCount: Invalid group id passed ");
            return -1;
        }
        String strM55595i = C19638j.m55595i(jSONObject, str);
        int i14 = (C19598b.m55455u(strM55595i) || !jSONObject.has(str)) ? 0 : Integer.parseInt(strM55595i);
        OTLogger.m55341a(4, "OneTrust", "getVendorCount: Vendor count for group " + str + " - " + i14);
        return i14;
    }

    @Keep
    @Deprecated
    public JSONObject getVendorDetails(@NonNull String str, int i14) {
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            return getVendorDetails(str, String.valueOf(i14));
        }
        if (OTVendorListMode.IAB.equalsIgnoreCase(str)) {
            return getVendorDetails(i14);
        }
        return null;
    }

    @Keep
    @Deprecated
    public final JSONObject getVendorListData() {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        String str;
        Context context = this.f65054a;
        boolean z14 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (C19573z.m55339y(new C19593d(context, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z14 = true;
            sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            sharedPreferencesC19595f = null;
        }
        if (z14) {
            sharedPreferences = sharedPreferencesC19595f;
        }
        String string = sharedPreferences.getString("OT_IAB_ACTIVE_VENDORLIST", "");
        if (C19598b.m55455u(string)) {
            str = "Vendor List is empty";
        } else {
            str = "Saved IAB Active Vendor List : " + string;
        }
        OTLogger.m55341a(3, "IABHelper", str);
        if (!C19598b.m55455u(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "OTPublishersHeadlessSDK", "Error on Json object creation, error msg = " + e14.getMessage());
            }
        }
        return null;
    }

    @Keep
    @Deprecated
    public JSONObject getVendorListUI() {
        JSONObject vendorListWithUserSelection = this.f65056c.getVendorListWithUserSelection(OTVendorListMode.IAB);
        if ((vendorListWithUserSelection == null || vendorListWithUserSelection.length() <= 0) && (vendorListWithUserSelection = getVendorListData(OTVendorListMode.IAB)) == null) {
            vendorListWithUserSelection = new JSONObject();
        }
        Log.d("OTPublishersHeadlessSDK", "getVendorListUI: " + vendorListWithUserSelection.length() + "," + vendorListWithUserSelection);
        return vendorListWithUserSelection;
    }

    @Keep
    public int isBannerShown(@NonNull Context context) {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        boolean z14 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (C19573z.m55339y(new C19593d(context, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z14 = true;
            sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            sharedPreferencesC19595f = null;
        }
        if (z14) {
            sharedPreferences = sharedPreferencesC19595f;
        }
        int i14 = sharedPreferences.getInt("OneTrustBannerShownToUser", -1);
        OTLogger.m55341a(4, "OneTrust", "Banner shown status : " + i14);
        return i14;
    }

    @Keep
    public boolean isOTUIPresent(@NonNull FragmentActivity fragmentActivity) {
        return C19598b.m55447l(fragmentActivity, OTFragmentTags.OT_BANNER_FRAGMENT_TAG) || C19598b.m55447l(fragmentActivity, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG) || C19598b.m55447l(fragmentActivity, OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
    }

    public void loadData(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull OTCallback oTCallback, boolean z14) {
        if (z14) {
            OTLogger.m55341a(4, "OTPublishersHeadlessSDK", "Starting OT SDK network call.");
            if (!C19598b.m55437C(str3)) {
                OTLogger.m55341a(5, "OTPublishersHeadlessSDK", this.f65054a.getResources().getString(C19617R.string.warn_invalid_lang));
            }
            new C19584g(this.f65054a).m55370l(str, str2, str3, oTCallback, this.f65058e, this.f65059f, this);
            return;
        }
        if (new C19593d(this.f65054a, "OTT_DEFAULT_USER").m55392a().getBoolean("OTT_OFFLINE_DATA_SET_FLAG", false)) {
            OTLogger.m55341a(4, "OTPublishersHeadlessSDK", "Load offline data flag set false. Network not reachable. Offline data set. Loading offline data.");
            m55559a(oTCallback);
            return;
        }
        OTLogger.m55341a(6, "OTPublishersHeadlessSDK", "Server not reachable");
        oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 6, this.f65054a.getResources().getString(C19617R.string.err_ott_callback_failure) + " as server was not reachable", ""));
    }

    @Keep
    public void optIntoSaleOfData() {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        Context context = this.f65054a;
        boolean z14 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (C19573z.m55339y(new C19593d(context, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z14 = true;
        } else {
            sharedPreferencesC19595f = null;
        }
        if (z14) {
            sharedPreferences = sharedPreferencesC19595f;
        }
        sharedPreferences.edit().putString("INTERACTION_TYPE", OTConsentInteractionType.PC_CONFIRM).apply();
        if (new C19557j(this.f65054a).m55209e(true, true)) {
            Context context2 = this.f65054a;
            OTLogger.m55341a(4, "OTConsentChanges", "Sending OTConsentUpdated action broadcast. Interaction type = " + OTConsentInteractionType.PC_CONFIRM);
            Intent intent = new Intent();
            intent.setAction(OTBroadcastServiceKeys.OT_CONSENT_UPDATED);
            intent.setPackage(context2.getApplicationContext().getPackageName());
            context2.sendBroadcast(intent);
        }
    }

    @Keep
    public void optOutOfSaleOfData() {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        boolean z14;
        Context context = this.f65054a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (C19573z.m55339y(new C19593d(context, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z14 = true;
        } else {
            sharedPreferencesC19595f = null;
            z14 = false;
        }
        if (z14) {
            sharedPreferences = sharedPreferencesC19595f;
        }
        sharedPreferences.edit().putString("INTERACTION_TYPE", OTConsentInteractionType.PC_CONFIRM).apply();
        if (new C19557j(this.f65054a).m55209e(false, true)) {
            Context context2 = this.f65054a;
            OTLogger.m55341a(4, "OTConsentChanges", "Sending OTConsentUpdated action broadcast. Interaction type = " + OTConsentInteractionType.PC_CONFIRM);
            Intent intent = new Intent();
            intent.setAction(OTBroadcastServiceKeys.OT_CONSENT_UPDATED);
            intent.setPackage(context2.getApplicationContext().getPackageName());
            context2.sendBroadcast(intent);
        }
    }

    @Keep
    @Deprecated
    public boolean overrideDataSubjectIdentifier(@NonNull String str) throws JSONException {
        if (str == null) {
            OTLogger.m55341a(4, "OTPublishersHeadlessSDK", "overrideDataSubjectIdentifier: Pass a valid identifier!!");
            return false;
        }
        C19602d c19602d = new C19602d(this.f65054a);
        if (c19602d.m55500x()) {
            OTLogger.m55341a(5, "OTPublishersHeadlessSDK", "This method is now deprecated and replaced with renameProfile().");
            return C19598b.m55455u(str) ? switchUserProfile(str) : c19602d.m55484e(OTRenameProfileParams.OTRenameProfileParamsBuilder.newInstance().setOldProfileID("").setNewProfileID(str).build());
        }
        if (!str.isEmpty()) {
            try {
                C19560m c19560m = new C19560m(this.f65054a);
                c19560m.m55222c(this.f65054a, str);
                c19560m.m55221b(2);
                return true;
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "OTPublishersHeadlessSDK", "error in updating consent : " + e14.getMessage());
                return false;
            }
        }
        Context context = this.f65054a;
        C19560m c19560m2 = new C19560m(context);
        if (str.isEmpty()) {
            C19593d c19593d = new C19593d(context, "OTT_DEFAULT_USER", false);
            String string = c19593d.m55392a().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
            if (C19598b.m55455u(string)) {
                string = UUID.randomUUID().toString();
                c19593d.m55392a().edit().putString("OT_GENERIC_PROFILE_IDENTIFIER", string).apply();
            }
            str = string;
            OTLogger.m55341a(4, "OTUtils", "Generated identifier = " + str);
            c19560m2.m55221b(1);
        } else {
            c19560m2.m55221b(2);
        }
        c19560m2.m55224e(str);
        c19560m2.m55225f();
        return true;
    }

    public void reInitVendorArray() {
        this.f65056c = new OTVendorUtils(getVendorListData(OTVendorListMode.IAB), getVendorListData(OTVendorListMode.GOOGLE), getVendorListData(OTVendorListMode.GENERAL));
    }

    public void reInitiateLocalVariable() {
        this.f65055b = new C19561n(this.f65054a);
        this.f65057d = new C19552e0(this.f65054a);
        reInitVendorArray();
    }

    @Keep
    public void refreshUI(@NonNull AppCompatActivity appCompatActivity) {
        if (C19598b.m55447l(appCompatActivity, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG)) {
            try {
                ViewOnClickListenerC19759j0 viewOnClickListenerC19759j0 = (ViewOnClickListenerC19759j0) appCompatActivity.getSupportFragmentManager().m18177o0(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
                if (viewOnClickListenerC19759j0 != null) {
                    viewOnClickListenerC19759j0.mo55773a();
                } else {
                    OTLogger.m55341a(4, "UIUtils", "OTPcFragment not attached to the activity, refreshUI call failed.");
                }
                ViewOnClickListenerC19747g0 viewOnClickListenerC19747g0 = (ViewOnClickListenerC19747g0) appCompatActivity.getSupportFragmentManager().m18177o0(OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG);
                if (viewOnClickListenerC19747g0 == null) {
                    OTLogger.m55341a(4, "UIUtils", "OTPCDetailsFragment not attached to the activity, refreshUI call failed.");
                    return;
                }
                viewOnClickListenerC19747g0.m55862r0();
                C19688j c19688j = viewOnClickListenerC19747g0.f65861F;
                if (c19688j != null) {
                    c19688j.notifyDataSetChanged();
                }
            } catch (Exception e14) {
                OTLogger.m55341a(6, "UIUtils", "Exception on refreshing the OT UI. Error: " + e14.getMessage());
            }
        }
    }

    @Keep
    public void renameProfile(@NonNull OTRenameProfileParams oTRenameProfileParams, @NonNull OTCallback oTCallback) {
        if (new C19602d(this.f65054a).m55484e(oTRenameProfileParams)) {
            oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 16, this.f65054a.getResources().getString(C19617R.string.ott_profile_rename_profile_success), ""));
        } else {
            oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 15, this.f65054a.getResources().getString(C19617R.string.ott_profile_rename_profile_error), ""));
        }
    }

    @Keep
    public void resetUpdatedConsent() {
        OTLogger.m55341a(4, "OTPublishersHeadlessSDK", "Clearing user selections/local variables.");
        reInitiateLocalVariable();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03a9 A[Catch: JSONException -> 0x03ca, TryCatch #11 {JSONException -> 0x03ca, blocks: (B:141:0x0394, B:144:0x03a9, B:145:0x03b0, B:147:0x03b6, B:156:0x03db, B:159:0x03e9), top: B:248:0x0394 }] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x062a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01b8  */
    @androidx.annotation.Keep
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void saveConsent(@androidx.annotation.NonNull java.lang.String r27) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1752
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK.saveConsent(java.lang.String):void");
    }

    @Keep
    public void setEnvironment(@NonNull String str) {
        this.f65058e = str;
    }

    @Keep
    public void setFetchDataURL(@NonNull String str) {
        this.f65059f = str;
    }

    public boolean setMultiProfileConfig(OTSdkParams oTSdkParams, @NonNull OTCallback oTCallback, @NonNull C19602d c19602d) {
        String strM55480a = c19602d.m55480a(oTSdkParams);
        if (!c19602d.m55496t(strM55480a)) {
            c19602d.m55497u(c19602d.m55480a(oTSdkParams));
            OTLogger.m55341a(3, "MultiprofileConsent", "Downloading the data for dsid = " + c19602d.m55491o());
            return true;
        }
        SharedPreferences sharedPreferences = this.f65054a.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (!sharedPreferences.getBoolean("OT_MULTI_PROFILE_CONSENT_ENABLED", false)) {
            String strM55491o = c19602d.m55491o();
            OTLogger.m55341a(4, "MultiprofileConsent", "Multi Profile Consent is disabled.");
            if (c19602d.m55497u(c19602d.m55480a(oTSdkParams)) <= 0 || strM55491o == null || C19598b.m55455u(strM55491o)) {
                return true;
            }
            sharedPreferences.edit().putString("OT_MULTI_PROFILE_DELETE_ID", strM55491o).apply();
            return true;
        }
        int iM55495s = c19602d.m55495s();
        int i14 = sharedPreferences.getInt("OT_MULTI_PROFILE_MAXIMUM_PROFILES_LIMIT", 6);
        if (iM55495s < i14) {
            OTLogger.m55341a(3, "MultiprofileConsent", "setMultiProfileConfig: profile created and set to " + strM55480a);
            c19602d.m55497u(c19602d.m55480a(oTSdkParams));
            return true;
        }
        OTLogger.m55341a(5, "MultiprofileConsent", "Max number of profiles already created. Please delete one of the profiles to be able to add a new one.");
        OTLogger.m55341a(3, "MultiprofileConsent", "multiProfileCount = " + iM55495s + ", multiProfileLimit = " + i14);
        oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 8, this.f65054a.getResources().getString(C19617R.string.err_ott_empty_parameters), ""));
        return false;
    }

    @Keep
    public boolean setOTCache(@NonNull OTCache oTCache) {
        return new C19571x().m55307a(this.f65054a, this, oTCache);
    }

    @Keep
    public void setOTOfflineData(@NonNull JSONObject jSONObject) {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        boolean z14;
        SharedPreferencesC19595f sharedPreferencesC19595f2 = null;
        boolean z15 = true;
        try {
            new C19589l().m55382a(this.f65054a, this, jSONObject);
            Context context = this.f65054a;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (C19573z.m55339y(context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z14 = true;
            } else {
                sharedPreferencesC19595f = null;
                z14 = false;
            }
            if (z14) {
                sharedPreferences = sharedPreferencesC19595f;
            }
            sharedPreferences.edit().putBoolean("OTT_OFFLINE_DATA_SET_FLAG", true).apply();
        } catch (JSONException unused) {
            OTLogger.m55341a(6, "OTPublishersHeadlessSDK", "Error on setting offline data.");
            OTLogger.m55341a(3, "OTPublishersHeadlessSDK", "Setting OfflineDataSetFlag to false.");
            Context context2 = this.f65054a;
            SharedPreferences sharedPreferences2 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (C19573z.m55339y(context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                sharedPreferencesC19595f2 = new SharedPreferencesC19595f(context2, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            } else {
                z15 = false;
            }
            if (z15) {
                sharedPreferences2 = sharedPreferencesC19595f2;
            }
            sharedPreferences2.edit().putBoolean("OTT_OFFLINE_DATA_SET_FLAG", false).apply();
        }
    }

    @Keep
    public boolean setOTUXParams(@NonNull OTUXParams oTUXParams) {
        return new C19544a0().m55088a(this.f65054a, oTUXParams);
    }

    @Keep
    public void setupUI(@NonNull AppCompatActivity appCompatActivity, int i14) throws JSONException {
        callSetupUI(appCompatActivity, i14, null);
    }

    @Keep
    public boolean shouldShowBanner() {
        return showBannerReason() > -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004b A[Catch: Exception -> 0x0025, TRY_LEAVE, TryCatch #1 {Exception -> 0x0025, blocks: (B:4:0x000f, B:6:0x001f, B:13:0x0045, B:15:0x004b, B:12:0x0040, B:11:0x0028), top: B:28:0x000f, outer: #2, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int showBannerReason() {
        /*
            r7 = this;
            java.lang.String r0 = "OneTrust"
            java.lang.String r1 = ""
            r2 = 6
            r3 = -1
            android.content.Context r4 = r7.f65054a     // Catch: org.json.JSONException -> L80
            com.onetrust.otpublishers.headless.Internal.Preferences.d r5 = new com.onetrust.otpublishers.headless.Internal.Preferences.d     // Catch: org.json.JSONException -> L80
            java.lang.String r6 = "OTT_DEFAULT_USER"
            r5.<init>(r4, r6)     // Catch: org.json.JSONException -> L80
            android.content.SharedPreferences r4 = r5.m55392a()     // Catch: java.lang.Exception -> L25
            java.lang.String r5 = "OTT_CULTURE_DOMAIN_DATA"
            java.lang.String r4 = r4.getString(r5, r1)     // Catch: java.lang.Exception -> L25
            boolean r5 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r4)     // Catch: java.lang.Exception -> L25
            if (r5 != 0) goto L40
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: java.lang.Exception -> L25 org.json.JSONException -> L27
            r5.<init>(r4)     // Catch: java.lang.Exception -> L25 org.json.JSONException -> L27
            goto L45
        L25:
            r4 = move-exception
            goto L50
        L27:
            r4 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L25
            r5.<init>()     // Catch: java.lang.Exception -> L25
            java.lang.String r6 = "error while returning culture domain data, err: "
            r5.append(r6)     // Catch: java.lang.Exception -> L25
            java.lang.String r4 = r4.getMessage()     // Catch: java.lang.Exception -> L25
            r5.append(r4)     // Catch: java.lang.Exception -> L25
            java.lang.String r4 = r5.toString()     // Catch: java.lang.Exception -> L25
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.m55341a(r2, r0, r4)     // Catch: java.lang.Exception -> L25
        L40:
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: java.lang.Exception -> L25
            r5.<init>()     // Catch: java.lang.Exception -> L25
        L45:
            int r4 = r5.length()     // Catch: java.lang.Exception -> L25
            if (r4 <= 0) goto L69
            java.lang.String r1 = r5.toString()     // Catch: java.lang.Exception -> L25
            goto L69
        L50:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: org.json.JSONException -> L80
            r5.<init>()     // Catch: org.json.JSONException -> L80
            java.lang.String r6 = "empty data as SDK not yet initialized "
            r5.append(r6)     // Catch: org.json.JSONException -> L80
            java.lang.String r4 = r4.getMessage()     // Catch: org.json.JSONException -> L80
            r5.append(r4)     // Catch: org.json.JSONException -> L80
            java.lang.String r4 = r5.toString()     // Catch: org.json.JSONException -> L80
            r5 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.m55341a(r5, r0, r4)     // Catch: org.json.JSONException -> L80
        L69:
            boolean r0 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r1)     // Catch: org.json.JSONException -> L80
            if (r0 == 0) goto L70
            return r3
        L70:
            com.onetrust.otpublishers.headless.Internal.Models.d r0 = new com.onetrust.otpublishers.headless.Internal.Models.d     // Catch: org.json.JSONException -> L80
            android.content.Context r1 = r7.f65054a     // Catch: org.json.JSONException -> L80
            r0.<init>(r1)     // Catch: org.json.JSONException -> L80
            org.json.JSONObject r7 = r7.getBannerData()     // Catch: org.json.JSONException -> L80
            int r3 = r0.m55353d(r7)     // Catch: org.json.JSONException -> L80
            goto L9b
        L80:
            r7 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Error while computing show banner status,returning default value as false: "
            r0.append(r1)
            java.lang.String r7 = r7.getMessage()
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            java.lang.String r0 = "OTPublishersHeadlessSDK"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.m55341a(r2, r0, r7)
        L9b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK.showBannerReason():int");
    }

    @Keep
    public void showBannerUI(@NonNull AppCompatActivity appCompatActivity) {
        m55558a(appCompatActivity, null);
    }

    @Keep
    public void showConsentPurposesUI(@NonNull FragmentActivity fragmentActivity) {
        callShowConsentPreferencesUI(fragmentActivity, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004b A[Catch: Exception -> 0x0025, TRY_LEAVE, TryCatch #3 {Exception -> 0x0025, blocks: (B:3:0x000f, B:5:0x001f, B:12:0x0045, B:14:0x004b, B:11:0x0040, B:10:0x0028), top: B:47:0x000f, inners: #1 }] */
    @androidx.annotation.Keep
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void showConsentUI(@androidx.annotation.NonNull androidx.fragment.app.FragmentActivity r7, int r8, com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r9, @androidx.annotation.NonNull com.onetrust.otpublishers.headless.Public.OTConsentUICallback r10) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK.showConsentUI(androidx.fragment.app.FragmentActivity, int, com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration, com.onetrust.otpublishers.headless.Public.OTConsentUICallback):void");
    }

    @Keep
    public void showPreferenceCenterUI(@NonNull AppCompatActivity appCompatActivity) {
        m55561b(appCompatActivity, null);
    }

    @Keep
    public void startSDK(@NonNull String str, @NonNull String str2, @NonNull String str3, OTSdkParams oTSdkParams, @NonNull OTCallback oTCallback) throws JSONException, NumberFormatException {
        m55560a(str, str2, str3, oTSdkParams, false, oTCallback);
    }

    @Keep
    @Deprecated
    public boolean switchUserProfile(@NonNull String str) {
        boolean zM55490n = new C19602d(this.f65054a).m55490n(str, this, null, false, this.f65058e, this.f65059f);
        if (zM55490n) {
            reInitiateLocalVariable();
        }
        return zM55490n;
    }

    public void updateAllSDKConsentStatus(@NonNull JSONArray jSONArray, boolean z14) throws JSONException {
        C19546b0 c19546b0 = this.f65055b.f64830g;
        String string = c19546b0.f64783a.getString("OT_INTERNAL_SDK_STATUS_MAP", "");
        if (C19598b.m55455u(string)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            for (int i14 = 0; i14 < jSONArray.length(); i14++) {
                String string2 = jSONArray.get(i14).toString();
                if (jSONObject.has(string2) && 2 != jSONObject.getInt(string2)) {
                    c19546b0.f64785c.put(string2, z14 ? 1 : 0);
                }
            }
            OTLogger.m55341a(4, "SdkListHelper", "Updated All SDK status for  - " + c19546b0.f64785c);
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "SdkListHelper", "Error while updating all sdk status " + e14.getMessage());
        }
    }

    @Keep
    public void updateAllVendorsConsentLocal(@NonNull String str, boolean z14) {
        this.f65056c.updateAllVendorsConsentLocal(str, z14);
        this.f65056c.updateVendorObjectLocalState(str);
    }

    @Keep
    public void updatePurposeConsent(@NonNull String str, boolean z14) {
        if (this.f65055b.m55244s(str, z14)) {
            try {
                this.f65055b.m55229d(OTVendorListMode.GENERAL, str, z14, this.f65056c, this);
            } catch (JSONException unused) {
                OTLogger.m55341a(6, "OTPublishersHeadlessSDK", "Error on updating general vendor status.");
            }
        }
    }

    @Keep
    public void updatePurposeLegitInterest(@NonNull String str, boolean z14) throws JSONException {
        if (C19598b.m55455u(str)) {
            OTLogger.m55341a(5, "OTPublishersHeadlessSDK", "Empty purpose id passed to update Purpose LegitInterest method.");
            return;
        }
        if (!str.startsWith("IABV2") && !str.startsWith("IAB2V2")) {
            OTLogger.m55341a(5, "OTPublishersHeadlessSDK", "Invalid ID " + str + " passed to update Purpose LegitInterest");
            return;
        }
        C19561n c19561n = this.f65055b;
        try {
            if (!new JSONObject(c19561n.f64827d.getString("OTT_IAB_CONSENTABLE_PURPOSES", "")).getJSONObject("purposeLegitimateInterests").has(C19568u.m55270s(str))) {
                OTLogger.m55341a(5, "CustomGroupDetails", "Legitimate Interest value not updated for Purpose " + str);
                return;
            }
            c19561n.f64826c.put(str, z14 ? 1 : 0);
            OTLogger.m55341a(4, "CustomGroupDetails", "Legitimate Interest value updated for Purpose " + str + " with value : " + z14);
        } catch (Exception e14) {
            OTLogger.m55341a(6, "CustomGroupDetails", "error in updating purpose legitimate interest status. err = " + e14.getMessage());
        }
    }

    public void updateSDKConsentStatus(@NonNull String str, boolean z14) {
        this.f65055b.f64830g.m55097i(str, z14);
    }

    @Keep
    public void updateUCPurposeConsent(@NonNull String str, @NonNull String str2, @NonNull String str3, boolean z14) {
        if (C19598b.m55455u(str3) || C19598b.m55455u(str2) || C19598b.m55455u(str)) {
            OTLogger.m55341a(5, "OTPublishersHeadlessSDK", "Invalid id passed to update Custom Preference Options");
            return;
        }
        if (getUCPurposeConsent(str3) < 1) {
            OTLogger.m55341a(5, "OTPublishersHeadlessSDK", "Purpose consent for " + str3 + " is disabled, thus Custom Preference cannot be enabled");
            return;
        }
        this.f65057d.m55169g(str2, str.trim() + str3.trim() + str2.trim(), z14, str);
    }

    @Keep
    public void updateVendorConsent(@NonNull String str, @NonNull String str2, boolean z14) {
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str) || OTVendorListMode.IAB.equalsIgnoreCase(str)) {
            if (C19598b.m55455u(str2)) {
                OTLogger.m55341a(5, "OTPublishersHeadlessSDK", "Empty vendor id passed to updateVendorConsent method.");
                return;
            }
        } else {
            if (!OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
                return;
            }
            if (C19598b.m55455u(str2)) {
                OTLogger.m55341a(5, "GeneralVendors", "Empty vendor id passed to updateVendorConsent method.");
                return;
            }
            C19591b c19591b = new C19591b(new C19593d(this.f65054a, "OTT_DEFAULT_USER"));
            if (!c19591b.m55390c() || !c19591b.m55391d()) {
                OTLogger.m55341a(5, "GeneralVendors", "Cannot update consent for the Vendor ID:General Vendor data with opt-out not found in template settings");
                return;
            }
        }
        this.f65056c.updateVendorConsentStatus(str, str2, z14);
    }

    @Keep
    public void updateVendorLegitInterest(@NonNull String str, @NonNull String str2, boolean z14) {
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            OTLogger.m55341a(5, "OTPublishersHeadlessSDK", "Legitimate Interest not supported for Google vendors.");
        } else {
            updateVendorLegitInterest(str2, z14);
        }
    }

    @Keep
    public void writeLogsToFile(boolean z14, boolean z15) throws IOException {
        if (z14) {
            OTLogger.open(this.f65054a.getFilesDir() + "/OTPublisherHeadlessSDKLogs.log", 2, 1000000);
        } else if (z15 && !z14) {
            OTLogger.m55341a(4, "OTPublishersHeadlessSDK", "Write To File Should be Enabled!");
        }
        OTLogger.f64862g = z14;
        OTLogger.f64863h = z15;
    }

    @Keep
    public int getConsentStatusForGroupId(@NonNull String str, @NonNull String str2) {
        if (!C19598b.m55455u(str)) {
            int iM55400a = new C19594e(this.f65054a).m55400a(str);
            return iM55400a == -1 ? AppMeasurementSdk.ConditionalUserProperty.ACTIVE.equalsIgnoreCase(str2) ? 1 : 0 : iM55400a;
        }
        OTLogger.m55341a(4, "OTPublishersHeadlessSDK", "Invalid custom group Id passed - " + str);
        return -1;
    }

    @Keep
    @Deprecated
    public JSONObject getVendorDetails(int i14) {
        try {
            JSONObject vendorListWithUserSelectionWithoutFallback = this.f65056c.getVendorListWithUserSelectionWithoutFallback(OTVendorListMode.IAB);
            if (vendorListWithUserSelectionWithoutFallback == null) {
                vendorListWithUserSelectionWithoutFallback = getVendorListData(OTVendorListMode.IAB);
            }
            if (vendorListWithUserSelectionWithoutFallback == null) {
                vendorListWithUserSelectionWithoutFallback = new JSONObject();
            }
            return new C19543a().m55083a(this.f65054a, i14, OTVendorUtils.getVendorsListObject(vendorListWithUserSelectionWithoutFallback, String.valueOf(i14)));
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OTPublishersHeadlessSDK", VENDOR_DETAILS_ERROR_MSG + e14.getMessage());
            return null;
        }
    }

    @Keep
    public JSONObject getVendorListUI(@NonNull String str) {
        if (!OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            return OTVendorListMode.IAB.equalsIgnoreCase(str) ? getVendorListUI() : this.f65056c.getVendorListWithUserSelection(OTVendorListMode.GENERAL);
        }
        JSONObject vendorListWithUserSelection = this.f65056c.getVendorListWithUserSelection(str);
        if (vendorListWithUserSelection.length() > 0) {
            return vendorListWithUserSelection;
        }
        JSONObject vendorListData = getVendorListData(str);
        return vendorListData == null ? new JSONObject() : vendorListData;
    }

    @Keep
    @Deprecated
    public void renameProfile(@NonNull String str, @NonNull String str2, @NonNull OTCallback oTCallback) {
        renameProfile(OTRenameProfileParams.OTRenameProfileParamsBuilder.newInstance().setOldProfileID(str).setNewProfileID(str2).build(), oTCallback);
    }

    @Keep
    public void setupUI(@NonNull FragmentActivity fragmentActivity, int i14) throws JSONException {
        callSetupUI(fragmentActivity, i14, null);
    }

    @Keep
    public void showBannerUI(@NonNull FragmentActivity fragmentActivity) {
        m55558a(fragmentActivity, null);
    }

    @Keep
    public void showPreferenceCenterUI(@NonNull FragmentActivity fragmentActivity) {
        m55561b(fragmentActivity, null);
    }

    @Keep
    public void startSDK(@NonNull String str, @NonNull String str2, @NonNull String str3, OTSdkParams oTSdkParams, boolean z14, @NonNull OTCallback oTCallback) throws JSONException, NumberFormatException {
        m55560a(str, str2, str3, oTSdkParams, z14, oTCallback);
    }

    @Keep
    public void switchUserProfile(@NonNull String str, @NonNull OTCallback oTCallback) {
        if (new C19602d(this.f65054a).m55490n(str, this, oTCallback, this.f65054a.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getBoolean("OT_MULTI_PROFILE_DOWNLOAD_DATA_AFTER_SWITCH", false), this.f65058e, this.f65059f)) {
            reInitiateLocalVariable();
        }
    }

    @Keep
    public void updateAllVendorsConsentLocal(boolean z14) {
        this.f65056c.updateAllVendorsConsentLocal(OTVendorListMode.IAB, z14);
    }

    @Keep
    public int getUCPurposeConsent(@NonNull String str, @NonNull String str2) {
        if (!C19598b.m55455u(str2) && !C19598b.m55455u(str)) {
            return this.f65057d.m55163a(str, str2);
        }
        OTLogger.m55341a(5, "OTPublishersHeadlessSDK", "Invalid id passed to get UCP Topic Consent Status");
        return -1;
    }

    @Keep
    public JSONObject getVendorDetails(@NonNull String str, @NonNull String str2) {
        try {
            if (OTVendorListMode.IAB.equalsIgnoreCase(str)) {
                JSONObject vendorDetails = getVendorDetails(Integer.parseInt(str2));
                OTLogger.m55341a(3, "OTPublishersHeadlessSDK", "Vendor mode = " + str + ", Vendor details for ID:" + str2 + " " + vendorDetails);
                return vendorDetails;
            }
            if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
                JSONObject vendorListWithUserSelectionWithoutFallback = this.f65056c.getVendorListWithUserSelectionWithoutFallback(str);
                if (vendorListWithUserSelectionWithoutFallback == null) {
                    vendorListWithUserSelectionWithoutFallback = getVendorListData(str);
                }
                if (vendorListWithUserSelectionWithoutFallback == null) {
                    vendorListWithUserSelectionWithoutFallback = new JSONObject();
                }
                JSONObject vendorsListObject = OTVendorUtils.getVendorsListObject(vendorListWithUserSelectionWithoutFallback, str2);
                OTLogger.m55341a(3, "OTPublishersHeadlessSDK", "Vendor mode = " + str + ", Vendor details for ID:" + str2 + " " + vendorsListObject);
                return vendorsListObject;
            }
            JSONObject vendorListWithUserSelectionWithoutFallback2 = this.f65056c.getVendorListWithUserSelectionWithoutFallback(str);
            if (vendorListWithUserSelectionWithoutFallback2 == null) {
                vendorListWithUserSelectionWithoutFallback2 = getVendorListData(str);
            }
            if (vendorListWithUserSelectionWithoutFallback2 == null) {
                vendorListWithUserSelectionWithoutFallback2 = new JSONObject();
            }
            JSONObject vendorsListObject2 = OTVendorUtils.getVendorsListObject(vendorListWithUserSelectionWithoutFallback2, str2);
            OTLogger.m55341a(3, "OTPublishersHeadlessSDK", "Vendor mode = " + str + ", Vendor details for ID:" + str2 + " " + vendorsListObject2);
            return vendorsListObject2;
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OTPublishersHeadlessSDK", VENDOR_DETAILS_ERROR_MSG + e14.getMessage());
            return null;
        }
    }

    @Keep
    public void setupUI(@NonNull FragmentActivity fragmentActivity, int i14, @NonNull OTConfiguration oTConfiguration) throws JSONException {
        callSetupUI(fragmentActivity, i14, oTConfiguration);
    }

    public void showBannerUI(@NonNull FragmentActivity fragmentActivity, @NonNull OTConfiguration oTConfiguration) {
        m55558a(fragmentActivity, oTConfiguration);
    }

    @Keep
    public void showPreferenceCenterUI(@NonNull FragmentActivity fragmentActivity, @NonNull OTConfiguration oTConfiguration) {
        m55561b(fragmentActivity, oTConfiguration);
    }

    @Keep
    public void updatePurposeConsent(@NonNull String str, boolean z14, boolean z15) throws JSONException {
        if (z15) {
            C19561n c19561n = this.f65055b;
            OTVendorUtils oTVendorUtils = this.f65056c;
            if (c19561n.m55244s(str, z14)) {
                if (C19598b.m55455u(c19561n.f64829f)) {
                    try {
                        c19561n.f64829f = c19561n.m55226a();
                    } catch (JSONException unused) {
                        OTLogger.m55341a(6, "CustomGroupDetails", "Error on creating valid consent able parent child map.");
                    }
                }
                String str2 = c19561n.f64829f;
                if (!C19598b.m55455u(str2)) {
                    try {
                        JSONObject jSONObject = new JSONObject(str2);
                        boolean z16 = false;
                        if (jSONObject.has(str)) {
                            JSONArray jSONArray = jSONObject.getJSONArray(str);
                            for (int i14 = 0; i14 < jSONArray.length(); i14++) {
                                c19561n.m55244s(jSONArray.get(i14).toString(), z14);
                            }
                        } else {
                            String strM55227b = c19561n.m55227b(str);
                            if (strM55227b != null && !C19598b.m55455u(strM55227b)) {
                                JSONArray jSONArray2 = jSONObject.getJSONArray(strM55227b);
                                int i15 = 0;
                                while (true) {
                                    if (i15 >= jSONArray2.length()) {
                                        z16 = true;
                                        break;
                                    } else if (c19561n.m55241p(jSONArray2.get(i15).toString()) != 1) {
                                        break;
                                    } else {
                                        i15++;
                                    }
                                }
                                c19561n.m55244s(strM55227b, z16);
                            }
                        }
                    } catch (JSONException e14) {
                        OTLogger.m55341a(6, "CustomGroupDetails", "Error on getting parent child JSON. Error message = " + e14.getMessage());
                    }
                }
                try {
                    c19561n.m55229d(OTVendorListMode.GENERAL, str, z14, oTVendorUtils, this);
                    return;
                } catch (JSONException unused2) {
                    OTLogger.m55341a(6, "CustomGroupDetails", "Error on updating general vendor status.");
                    return;
                }
            }
            return;
        }
        updatePurposeConsent(str, z14);
    }

    @Keep
    @Deprecated
    public void updateVendorLegitInterest(@NonNull String str, boolean z14) {
        if (C19598b.m55455u(str)) {
            OTLogger.m55341a(5, "OTPublishersHeadlessSDK", "Empty vendor id passed to updateVendorLegitInterest method.");
            return;
        }
        try {
            if (getDomainGroupData().isNull("LegIntSettings")) {
                return;
            }
            if (getDomainGroupData().getJSONObject("LegIntSettings").getBoolean("PAllowLI")) {
                this.f65056c.updateVendorLegitInterest(OTVendorListMode.IAB, str, z14);
                return;
            }
            OTLogger.m55341a(5, "OTPublishersHeadlessSDK", "Not updated LI value for vendor ID " + str + ", LI not configured for this vendor Id.");
        } catch (Exception e14) {
            OTLogger.m55341a(6, "OTPublishersHeadlessSDK", "Error while checking LI feature toggle" + e14.getMessage());
        }
    }

    @Keep
    public int getUCPurposeConsent(@NonNull String str, @NonNull String str2, @NonNull String str3) {
        if (!C19598b.m55455u(str3) && !C19598b.m55455u(str2) && !C19598b.m55455u(str)) {
            return this.f65057d.m55164b(str, str3, str2);
        }
        OTLogger.m55341a(5, "OTPublishersHeadlessSDK", "Invalid id passed to get UCP Custom Preference Option Consent Status");
        return -1;
    }

    @Keep
    public void updateUCPurposeConsent(@NonNull String str, @NonNull String str2, boolean z14) {
        if (C19598b.m55455u(str2) || C19598b.m55455u(str)) {
            OTLogger.m55341a(5, "OTPublishersHeadlessSDK", "Invalid id passed to update Topics");
            return;
        }
        if (getUCPurposeConsent(str2) < 1) {
            OTLogger.m55341a(5, "OTPublishersHeadlessSDK", "Purpose consent for " + str2 + " is disabled, thus topic cannot be enabled");
            return;
        }
        this.f65057d.m55181t(str.trim() + str2.trim(), str, z14);
    }

    @Keep
    @Deprecated
    public boolean deleteProfile(String str) {
        if (str == null || C19598b.m55455u(str)) {
            OTLogger.m55341a(5, "OneTrust", "Empty profileId passed to delete the profile.");
            return false;
        }
        boolean zM55487i = new C19602d(this.f65054a).m55487i(str, this, null, false, this.f65058e, this.f65059f);
        reInitiateLocalVariable();
        return zM55487i;
    }

    @Keep
    public void updateUCPurposeConsent(@NonNull String str, boolean z14) {
        if (C19598b.m55455u(str)) {
            OTLogger.m55341a(5, "OTPublishersHeadlessSDK", "Invalid id passed to update Purposes");
        } else {
            this.f65057d.m55170h(str, z14);
        }
    }

    @Keep
    public JSONObject getVendorListData(@NonNull String str) {
        C19593d c19593d = new C19593d(this.f65054a, "OTT_DEFAULT_USER");
        C19591b c19591b = new C19591b(c19593d);
        if (OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
            JSONObject jSONObjectM55389a = c19591b.m55389a();
            OTLogger.m55341a(4, "OTPublishersHeadlessSDK", "Saved General Vendors : " + jSONObjectM55389a);
            return jSONObjectM55389a;
        }
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            try {
                String string = c19593d.m55392a().getString("OT_GOOGLE_ACTIVE_VENDOR_LIST", null);
                if (!C19598b.m55455u(string)) {
                    return new JSONObject(string);
                }
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "OneTrust", "error while getting culture data json on getActiveGoogleVendors, err: " + e14.getMessage());
            }
            return null;
        }
        return getVendorListData();
    }

    @Keep
    public void refreshUI(@NonNull FragmentActivity fragmentActivity) {
        if (C19598b.m55447l(fragmentActivity, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG)) {
            try {
                ViewOnClickListenerC19759j0 viewOnClickListenerC19759j0 = (ViewOnClickListenerC19759j0) fragmentActivity.getSupportFragmentManager().m18177o0(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
                if (viewOnClickListenerC19759j0 != null) {
                    viewOnClickListenerC19759j0.mo55773a();
                } else {
                    OTLogger.m55341a(4, "UIUtils", "OTPcFragment not attached to the activity, refreshUI call failed.");
                }
                ViewOnClickListenerC19747g0 viewOnClickListenerC19747g0 = (ViewOnClickListenerC19747g0) fragmentActivity.getSupportFragmentManager().m18177o0(OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG);
                if (viewOnClickListenerC19747g0 != null) {
                    viewOnClickListenerC19747g0.m55862r0();
                    C19688j c19688j = viewOnClickListenerC19747g0.f65861F;
                    if (c19688j != null) {
                        c19688j.notifyDataSetChanged();
                        return;
                    }
                    return;
                }
                OTLogger.m55341a(4, "UIUtils", "OTPCDetailsFragment not attached to the activity, refreshUI call failed.");
            } catch (Exception e14) {
                OTLogger.m55341a(6, "UIUtils", "Exception on refreshing the OT UI. Error: " + e14.getMessage());
            }
        }
    }

    @Keep
    @Deprecated
    public void updateVendorConsent(@NonNull String str, boolean z14) {
        if (C19598b.m55455u(str)) {
            OTLogger.m55341a(5, "OTPublishersHeadlessSDK", "Empty vendor id passed to updateVendorConsent method.");
        } else {
            this.f65056c.updateVendorConsentStatus(OTVendorListMode.IAB, str, z14);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x008b A[Catch: Exception -> 0x0064, TRY_LEAVE, TryCatch #1 {Exception -> 0x0064, blocks: (B:9:0x0052, B:11:0x005e, B:18:0x0085, B:20:0x008b, B:17:0x0080, B:16:0x0067), top: B:44:0x0052, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a8  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m55559a(@androidx.annotation.NonNull com.onetrust.otpublishers.headless.Public.OTCallback r13) {
        /*
            Method dump skipped, instructions count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK.m55559a(com.onetrust.otpublishers.headless.Public.OTCallback):void");
    }

    @Keep
    public void addEventListener(@NonNull OTEventListener oTEventListener) {
        C19541a c19541a = this.f65060g;
        c19541a.getClass();
        OTLogger.m55341a(3, "EventListenerSetter", "clear OTEventListener.");
        c19541a.f64775a.clear();
        C19541a c19541a2 = this.f65060g;
        c19541a2.getClass();
        if (oTEventListener == null) {
            OTLogger.m55341a(3, "EventListenerSetter", "OtEventListener set with null called.");
            return;
        }
        OTLogger.m55341a(3, "EventListenerSetter", "Add OtEventListener, value = " + oTEventListener);
        c19541a2.f64775a.add(oTEventListener);
    }

    /* renamed from: a */
    public final void m55560a(@NonNull String str, @NonNull String str2, @NonNull String str3, OTSdkParams oTSdkParams, boolean z14, @NonNull OTCallback oTCallback) throws JSONException, NumberFormatException {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        boolean z15;
        SharedPreferencesC19595f sharedPreferencesC19595f2;
        boolean z16;
        SharedPreferences sharedPreferences;
        int i14;
        String str4;
        OTSdkParams oTSdkParams2;
        boolean multiProfileConfig;
        String str5;
        String str6;
        SharedPreferencesC19595f sharedPreferencesC19595f3;
        boolean z17;
        boolean z18;
        SharedPreferencesC19595f sharedPreferencesC19595f4;
        boolean z19;
        int i15;
        boolean z24;
        SharedPreferencesC19595f sharedPreferencesC19595f5;
        OTProfileSyncParams otProfileSyncParams;
        boolean z25;
        SharedPreferencesC19595f sharedPreferencesC19595f6;
        if (C19598b.m55455u(str) || C19598b.m55455u(str2)) {
            OTLogger.m55341a(5, "OTPublishersHeadlessSDK", "empty parameters passed");
            oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 4, this.f65054a.getResources().getString(C19617R.string.err_ott_empty_parameters), ""));
        }
        new C19616a(this.f65054a).m55526c();
        Context context = this.f65054a;
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        SharedPreferences sharedPreferencesM55392a = new C19593d(context, "OTT_DEFAULT_USER", false).m55392a();
        Boolean bool = Boolean.FALSE;
        if (C19573z.m55339y(sharedPreferencesM55392a.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
            sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            z15 = true;
        } else {
            sharedPreferencesC19595f = null;
            z15 = false;
        }
        String str7 = "0";
        SharedPreferences sharedPreferences3 = sharedPreferencesC19595f;
        if (oTSdkParams != null && C19573z.m55339y(oTSdkParams.getCreateProfile(), false) && (otProfileSyncParams = oTSdkParams.getOtProfileSyncParams()) != null && C19573z.m55339y(otProfileSyncParams.getSyncProfile(), false) && !C19598b.m55455u(otProfileSyncParams.getSyncProfileAuth())) {
            String identifier = otProfileSyncParams.getIdentifier();
            if (!C19598b.m55455u(identifier)) {
                SharedPreferences sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                if (C19573z.m55339y(context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                    sharedPreferencesC19595f6 = new SharedPreferencesC19595f(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z25 = true;
                } else {
                    z25 = false;
                    sharedPreferencesC19595f6 = null;
                }
                String string = (z25 ? sharedPreferencesC19595f6 : sharedPreferences4).getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                String string2 = (z25 ? sharedPreferencesC19595f6 : sharedPreferences4).getString("OT_ACTIVE_PROFILE_ID", "");
                boolean z26 = z25;
                SharedPreferencesC19595f sharedPreferencesC19595f7 = sharedPreferencesC19595f6;
                String string3 = (z15 ? sharedPreferences3 : sharedPreferences2).getString("OTT_LAST_GIVEN_CONSENT", "0");
                long j14 = C19598b.m55455u(string3) ? 0L : Long.parseLong(string3);
                if (j14 > 0 && !C19598b.m55455u(string2) && string2 != null && !C19598b.m55455u(string) && string2.equalsIgnoreCase(string) && !identifier.equalsIgnoreCase(string)) {
                    str7 = "1";
                } else if (j14 > 0 && !C19598b.m55455u(string2) && identifier.equalsIgnoreCase(string2)) {
                    String string4 = (z26 ? sharedPreferencesC19595f7 : sharedPreferences4).getString("OTT_CREATE_CONSENT_PROFILE_STRING", null);
                    String string5 = (z26 ? sharedPreferencesC19595f7 : sharedPreferences4).getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                    if (z26) {
                        sharedPreferences4 = sharedPreferencesC19595f7;
                    }
                    String string6 = sharedPreferences4.getString("OTT_PROFILE_SYNC_PROFILE_AUTH", null);
                    if (!C19573z.m55339y(string4, false) || !C19573z.m55339y(string5, false) || C19598b.m55455u(string6)) {
                        str7 = "2";
                    }
                }
            }
        }
        OTLogger.m55341a(3, "authenticatedConsentFlow", "saveOTSDKAuthenticatedConsentConfiguration = " + str7);
        if (!z15) {
            sharedPreferences3 = sharedPreferences2;
        }
        sharedPreferences3.edit().putString("OT_SDK_AUTHENTICATED_CONSENT_CONFIGURATION", str7).apply();
        C19598b c19598b = new C19598b();
        Context context2 = this.f65054a;
        SharedPreferences sharedPreferences5 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (C19573z.m55339y(context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
            sharedPreferencesC19595f2 = new SharedPreferencesC19595f(context2, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
            z16 = true;
        } else {
            sharedPreferencesC19595f2 = null;
            z16 = false;
        }
        String string7 = (z16 ? sharedPreferencesC19595f2 : sharedPreferences5).getString("OTT_BLOBLOCATION", "");
        if (z16) {
            sharedPreferences5 = sharedPreferencesC19595f2;
            sharedPreferences = sharedPreferences5;
        } else {
            sharedPreferences = sharedPreferencesC19595f2;
        }
        String string8 = sharedPreferences5.getString("OTT_DOMAIN", "");
        boolean z27 = z16;
        String string9 = (z16 ? sharedPreferences : sharedPreferences5).getString("OTT_LANG_CODE", "");
        String str8 = string7.trim() + string8.trim();
        String str9 = str.trim() + str2.trim();
        OTLogger.m55341a(4, "OTUtils", "OTT data parameters" + str8 + "," + str9);
        boolean zEquals = str8.equals(str9);
        if (C19598b.m55455u(string7) && C19598b.m55455u(string8) && C19598b.m55455u(string9)) {
            SharedPreferences.Editor editorEdit = (z27 ? sharedPreferences : sharedPreferences5).edit();
            editorEdit.putString("OTT_BLOBLOCATION", str);
            editorEdit.putString("OTT_DOMAIN", str2);
            editorEdit.putString("OTT_LANG_CODE", str3);
            editorEdit.apply();
            OTLogger.m55341a(4, "OTUtils", "saving init parameters to preferences");
        } else {
            if (zEquals) {
                i14 = 4;
                str4 = "OTT data parameters not changed";
            } else {
                c19598b.m55461F(context2);
                reInitiateLocalVariable();
                SharedPreferences.Editor editorEdit2 = (z27 ? sharedPreferences : sharedPreferences5).edit();
                editorEdit2.putString("OTT_BLOBLOCATION", str);
                editorEdit2.putString("OTT_DOMAIN", str2);
                editorEdit2.putString("OTT_LANG_CODE", str3);
                editorEdit2.apply();
                i14 = 4;
                OTLogger.m55341a(4, "OTUtils", "saving init parameters to preferences");
                str4 = "OTT data parameters changed";
            }
            OTLogger.m55341a(i14, "OTUtils", str4);
        }
        C19602d c19602d = new C19602d(this.f65054a);
        if (C19598b.m55455u(c19602d.m55491o()) || c19602d.m55495s() == 0) {
            oTSdkParams2 = oTSdkParams;
            OTLogger.m55341a(3, "MultiprofileConsent", "Setting first profile configuration.");
            if (c19602d.m55497u(c19602d.m55480a(oTSdkParams2)) >= 0 && !c19602d.m55500x()) {
                OTLogger.m55341a(3, "multiProfileEnabled", "startOTSDKFlow flow ,calling enableMultiProfile.");
                SharedPreferences sharedPreferences6 = this.f65054a.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                OTLogger.m55341a(3, "multiProfileEnabled", "enableMultiProfile called.");
                sharedPreferences6.edit().putString("OT_ENABLE_MULTI_PROFILE", Boolean.TRUE.toString()).apply();
                OTLogger.m55341a(3, "multiProfileEnabled", "startOTSDKFlow flow ,reinitializing  the shared preference related variables.");
                reInitiateLocalVariable();
            }
            multiProfileConfig = true;
        } else {
            oTSdkParams2 = oTSdkParams;
            multiProfileConfig = setMultiProfileConfig(oTSdkParams2, oTCallback, c19602d);
        }
        if (multiProfileConfig) {
            Context context3 = this.f65054a;
            SharedPreferences sharedPreferences7 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (C19573z.m55339y(context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                str5 = "";
                str6 = "OT_ACTIVE_PROFILE_ID";
                sharedPreferencesC19595f3 = new SharedPreferencesC19595f(context3, sharedPreferences7, sharedPreferences7.getString(str6, str5));
                z17 = true;
            } else {
                str5 = "";
                str6 = "OT_ACTIVE_PROFILE_ID";
                sharedPreferencesC19595f3 = null;
                z17 = false;
            }
            if (z17) {
                sharedPreferences7 = sharedPreferencesC19595f3;
            }
            SharedPreferences.Editor editorEdit3 = sharedPreferences7.edit();
            if (oTSdkParams2 != null) {
                if (oTSdkParams2.getCreateProfile() != null) {
                    editorEdit3.putString("OTT_CREATE_CONSENT_PROFILE_STRING", oTSdkParams2.getCreateProfile());
                }
                if (oTSdkParams2.getOTCountryCode() != null) {
                    editorEdit3.putString("OTT_COUNTRY_CODE", oTSdkParams2.getOTCountryCode());
                }
                if (oTSdkParams2.getOTRegionCode() != null) {
                    editorEdit3.putString("OTT_REGION_CODE", oTSdkParams2.getOTRegionCode());
                }
                if (oTSdkParams2.getOTSdkAPIVersion() != null) {
                    editorEdit3.putString("OTT_SDK_API_VERSION", oTSdkParams2.getOTSdkAPIVersion());
                }
                if (oTSdkParams2.getOtBannerHeight() != null) {
                    editorEdit3.putString("OTT_BANNER_POSITION", oTSdkParams2.getOtBannerHeight());
                } else {
                    editorEdit3.putString("OTT_BANNER_POSITION", str5);
                }
                boolean syncWebSDKConsent = oTSdkParams2.getSyncWebSDKConsent();
                SharedPreferences sharedPreferences8 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                if (C19573z.m55339y(context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                    sharedPreferencesC19595f5 = new SharedPreferencesC19595f(context3, sharedPreferences8, sharedPreferences8.getString(str6, str5));
                    z24 = true;
                } else {
                    z24 = false;
                    sharedPreferencesC19595f5 = null;
                }
                if (!syncWebSDKConsent) {
                    if (z24) {
                        sharedPreferences8 = sharedPreferencesC19595f5;
                    }
                    sharedPreferences8.edit().putInt("OT_MIGRATION_STATUS", 5).apply();
                    OTLogger.m55341a(4, "OTUtils", "syncWebSDKConsent Disabled.");
                } else {
                    boolean z28 = z24;
                    String string10 = (z24 ? sharedPreferencesC19595f5 : sharedPreferences8).getString("OTT_DOMAIN", str5);
                    SharedPreferences sharedPreferences9 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    SharedPreferencesC19595f sharedPreferencesC19595f8 = sharedPreferencesC19595f5;
                    if (C19573z.m55339y(new C19593d(context3, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                        new SharedPreferencesC19595f(context3, sharedPreferences9, sharedPreferences9.getString(str6, str5));
                    }
                    if (!string10.trim().equals(context3.getSharedPreferences("com.onetrust.otpublisherssdk.Internal.preference", 0).getString("APPLICATION_ID_TO_LOAD", str5).trim())) {
                        if (z28) {
                            sharedPreferences8 = sharedPreferencesC19595f8;
                        }
                        sharedPreferences8.edit().putInt("OT_MIGRATION_STATUS", 4).apply();
                        OTLogger.m55341a(5, "OneTrust", "No data found in Web SDK for the domain id passed. Hence cannot sync Web SDK consent data. \nTo sync Web SDK consent data, please pass same appID as Web SDK.");
                    } else {
                        if ((z28 ? sharedPreferencesC19595f8 : sharedPreferences8).getInt("OT_MIGRATION_STATUS", 5) != 3) {
                            if (z28) {
                                sharedPreferences8 = sharedPreferencesC19595f8;
                            }
                            sharedPreferences8.edit().putInt("OT_MIGRATION_STATUS", 0).apply();
                            OTLogger.m55341a(4, "OneTrust", "Configured for Syncing data from Web SDK");
                        }
                    }
                }
                OTProfileSyncParams otProfileSyncParams2 = oTSdkParams.getOtProfileSyncParams();
                if (otProfileSyncParams2 != null) {
                    if (otProfileSyncParams2.getSyncProfile() != null) {
                        editorEdit3.putString("OTT_PROFILE_SYNC_PROFILE_STRING", otProfileSyncParams2.getSyncProfile());
                    }
                    String identifier2 = otProfileSyncParams2.getIdentifier();
                    if (identifier2 == null) {
                        OTLogger.m55341a(4, "OTUtils", "setDataSubjectIdentifier: Pass a valid identifier.");
                        z18 = true;
                        sharedPreferencesC19595f4 = null;
                    } else {
                        C19560m c19560m = new C19560m(context3);
                        if (identifier2.isEmpty()) {
                            SharedPreferences sharedPreferences10 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                            sharedPreferencesC19595f4 = null;
                            String string11 = sharedPreferences10.getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                            if (C19598b.m55455u(string11)) {
                                string11 = UUID.randomUUID().toString();
                                sharedPreferences10.edit().putString("OT_GENERIC_PROFILE_IDENTIFIER", string11).apply();
                            }
                            identifier2 = string11;
                            OTLogger.m55341a(4, "OTUtils", "Generated identifier = " + identifier2);
                            z18 = true;
                            c19560m.m55221b(1);
                        } else {
                            z18 = true;
                            sharedPreferencesC19595f4 = null;
                            c19560m.m55221b(2);
                        }
                        c19560m.m55224e(identifier2);
                        c19560m.m55225f();
                    }
                    String identifierType = otProfileSyncParams2.getIdentifierType();
                    if (identifierType != null) {
                        editorEdit3.putString("OTT_IDENTIFIER_TYPE", identifierType);
                    }
                    if (otProfileSyncParams2.getSyncProfileAuth() != null) {
                        editorEdit3.putString("OTT_PROFILE_SYNC_PROFILE_AUTH", otProfileSyncParams2.getSyncProfileAuth());
                    }
                    if (otProfileSyncParams2.getTenantId() != null) {
                        editorEdit3.putString("OTT_PROFILE_TENANT_ID", otProfileSyncParams2.getTenantId());
                    }
                    if (otProfileSyncParams2.getSyncGroupId() != null) {
                        editorEdit3.putString("OTT_PROFILE_SYNC_GROUP_ID", otProfileSyncParams2.getSyncGroupId());
                    }
                    OTLogger.m55341a(3, "OTUtils", "OTSync Profile params : " + otProfileSyncParams2.toString());
                } else {
                    z18 = true;
                    sharedPreferencesC19595f4 = null;
                }
                OTUXParams oTUXParams = oTSdkParams.getOTUXParams();
                if (oTUXParams != null) {
                    if (oTUXParams.getUxParam() != null) {
                        C19598b.m55444i(context3, oTUXParams.getUxParam());
                    }
                    if (oTUXParams.getOTSDKTheme() != null) {
                        C19598b.m55454t(context3, oTUXParams.getOTSDKTheme());
                    }
                }
            } else {
                z18 = true;
                sharedPreferencesC19595f4 = null;
            }
            editorEdit3.putBoolean("OTT_LOAD_OFFLINE_DATA", z14);
            editorEdit3.apply();
            OTLogger.m55341a(4, "OTUtils", "saving OTSDK parameters to preferences");
            Context context4 = this.f65054a;
            UiModeManager uiModeManager = (UiModeManager) context4.getSystemService("uimode");
            SharedPreferences sharedPreferences11 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (C19573z.m55339y(new C19593d(context4, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                sharedPreferencesC19595f4 = new SharedPreferencesC19595f(context4, sharedPreferences11, sharedPreferences11.getString(str6, str5));
                z19 = z18;
            } else {
                z19 = false;
            }
            if (uiModeManager.getCurrentModeType() == 4) {
                OTLogger.m55341a(4, "OneTrust", "SDK rendering on TV device");
                i15 = 101;
            } else {
                OTLogger.m55341a(4, "OneTrust", "SDK rendering on mobile device");
                i15 = 102;
            }
            if (z19) {
                sharedPreferences11 = sharedPreferencesC19595f4;
            }
            sharedPreferences11.edit().putInt("OT_UI_MODE_TYPE", i15).apply();
            if (!z14) {
                loadData(str, str2, str3, oTCallback, new C19588k().m55381a(this.f65054a));
            } else {
                OTLogger.m55341a(4, "OTPublishersHeadlessSDK", "Loading offline data.");
                m55559a(oTCallback);
            }
        }
    }
}
