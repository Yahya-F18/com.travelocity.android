package oi3;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import ci3.C8255e;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.C18749v;
import com.facebook.GraphRequest;
import gi3.C30162i;
import gi3.C30163j;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C76896e1;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import oi3.C57564i;
import oi3.C57578p;
import okhttp3.internal.http2.Http2;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: FetchedAppSettingsManager.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u00027!B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003J\u001b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u0017\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J1\u0010\u001e\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001d0\u001c0\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u001c\u0010#\u001a\n  *\u0004\u0018\u00010\u00060\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00060$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R \u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010(R\"\u0010-\u001a\u0010\u0012\f\u0012\n  *\u0004\u0018\u00010+0+0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010,R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u000b0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010/R\u0016\u00102\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u00101R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00068"}, m122960d2 = {"Loi3/t;", "", "<init>", "()V", "", "g", "", "applicationId", "Loi3/p;", PhoneLaunchActivity.TAG, "(Ljava/lang/String;)Loi3/p;", "Loi3/t$b;", "callback", "d", "(Loi3/t$b;)V", "", "forceRequery", "n", "(Ljava/lang/String;Z)Loi3/p;", "Lorg/json/JSONObject;", "settingsJSON", "i", "(Ljava/lang/String;Lorg/json/JSONObject;)Loi3/p;", "k", "e", "(Ljava/lang/String;)Lorg/json/JSONObject;", "dialogConfigResponse", "", "", "Loi3/p$b;", "j", "(Lorg/json/JSONObject;)Ljava/util/Map;", "kotlin.jvm.PlatformType", "b", "Ljava/lang/String;", "TAG", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "APP_SETTING_FIELDS", "Ljava/util/Map;", "fetchedAppSettings", "Ljava/util/concurrent/atomic/AtomicReference;", "Loi3/t$a;", "Ljava/util/concurrent/atomic/AtomicReference;", "loadingState", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "fetchedAppSettingsCallbacks", "Z", "printedSDKUpdatedMessage", "Lorg/json/JSONArray;", "h", "Lorg/json/JSONArray;", "unityEventBindings", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: oi3.t */
/* loaded from: classes8.dex */
public final class C57583t {

    /* renamed from: a */
    @NotNull
    public static final C57583t f228915a = new C57583t();

    /* renamed from: b, reason: from kotlin metadata */
    public static final String TAG = C57583t.class.getSimpleName();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<String> APP_SETTING_FIELDS = C41063f.m123530q("supports_implicit_sdk_logging", "gdpv4_nux_content", "gdpv4_nux_enabled", "android_dialog_configs", "android_sdk_error_categories", "app_events_session_timeout", "app_events_feature_bitmask", "auto_event_mapping_android", "seamless_login", "smart_login_bookmark_icon_url", "smart_login_menu_icon_url", "restrictive_data_filter_params", "aam_rules", "suggested_events_setting");

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Map<String, C57578p> fetchedAppSettings = new ConcurrentHashMap();

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final AtomicReference<a> loadingState = new AtomicReference<>(a.NOT_LOADED);

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final ConcurrentLinkedQueue<b> fetchedAppSettingsCallbacks = new ConcurrentLinkedQueue<>();

    /* renamed from: g, reason: from kotlin metadata */
    public static boolean printedSDKUpdatedMessage;

    /* renamed from: h, reason: from kotlin metadata */
    public static JSONArray unityEventBindings;

    /* compiled from: FetchedAppSettingsManager.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Loi3/t$a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: oi3.t$a */
    public enum a {
        NOT_LOADED,
        LOADING,
        SUCCESS,
        ERROR;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static a[] valuesCustom() {
            a[] aVarArrValuesCustom = values();
            return (a[]) Arrays.copyOf(aVarArrValuesCustom, aVarArrValuesCustom.length);
        }
    }

    /* compiled from: FetchedAppSettingsManager.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Loi3/t$b;", "", "Loi3/p;", "fetchedAppSettings", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Loi3/p;)V", "onError", "()V", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: oi3.t$b */
    public interface b {
        /* renamed from: a */
        void mo180048a(C57578p fetchedAppSettings);

        void onError();
    }

    @JvmStatic
    /* renamed from: d */
    public static final void m180036d(@NotNull b callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        fetchedAppSettingsCallbacks.add(callback);
        m180038g();
    }

    @JvmStatic
    /* renamed from: f */
    public static final C57578p m180037f(String applicationId) {
        if (applicationId != null) {
            return fetchedAppSettings.get(applicationId);
        }
        return null;
    }

    @JvmStatic
    /* renamed from: g */
    public static final void m180038g() {
        final Context contextM49442l = C18749v.m49442l();
        final String strM49443m = C18749v.m49443m();
        if (C57569k0.m179918X(strM49443m)) {
            loadingState.set(a.ERROR);
            f228915a.m180046k();
            return;
        }
        if (fetchedAppSettings.containsKey(strM49443m)) {
            loadingState.set(a.SUCCESS);
            f228915a.m180046k();
            return;
        }
        AtomicReference<a> atomicReference = loadingState;
        a aVar = a.NOT_LOADED;
        a aVar2 = a.LOADING;
        if (!C76896e1.m240924a(atomicReference, aVar, aVar2) && !C76896e1.m240924a(atomicReference, a.ERROR, aVar2)) {
            f228915a.m180046k();
            return;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
        final String str = String.format("com.facebook.internal.APP_SETTINGS.%s", Arrays.copyOf(new Object[]{strM49443m}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
        C18749v.m49450t().execute(new Runnable() { // from class: oi3.q
            @Override // java.lang.Runnable
            public final void run() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
                C57583t.m180039h(contextM49442l, str, strM49443m);
            }
        });
    }

    /* renamed from: h */
    public static final void m180039h(Context context, String settingsKey, String applicationId) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(settingsKey, "$settingsKey");
        Intrinsics.checkNotNullParameter(applicationId, "$applicationId");
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.internal.preferences.APP_SETTINGS", 0);
        C57578p c57578pM180044i = null;
        String string = sharedPreferences.getString(settingsKey, null);
        if (!C57569k0.m179918X(string)) {
            if (string == null) {
                throw new IllegalStateException("Required value was null.");
            }
            try {
                jSONObject = new JSONObject(string);
            } catch (JSONException e14) {
                C57569k0.m179926d0("FacebookSDK", e14);
                jSONObject = null;
            }
            if (jSONObject != null) {
                c57578pM180044i = f228915a.m180044i(applicationId, jSONObject);
            }
        }
        C57583t c57583t = f228915a;
        JSONObject jSONObjectM180043e = c57583t.m180043e(applicationId);
        if (jSONObjectM180043e != null) {
            c57583t.m180044i(applicationId, jSONObjectM180043e);
            sharedPreferences.edit().putString(settingsKey, jSONObjectM180043e.toString()).apply();
        }
        if (c57578pM180044i != null) {
            String sdkUpdateMessage = c57578pM180044i.getSdkUpdateMessage();
            if (!printedSDKUpdatedMessage && sdkUpdateMessage != null && sdkUpdateMessage.length() > 0) {
                printedSDKUpdatedMessage = true;
                Log.w(TAG, sdkUpdateMessage);
            }
        }
        C57576o.m180011m(applicationId, true);
        C30162i.m90019d();
        loadingState.set(fetchedAppSettings.containsKey(applicationId) ? a.SUCCESS : a.ERROR);
        c57583t.m180046k();
    }

    /* renamed from: l */
    public static final void m180040l(b bVar) {
        bVar.onError();
    }

    /* renamed from: m */
    public static final void m180041m(b bVar, C57578p c57578p) {
        bVar.mo180048a(c57578p);
    }

    @JvmStatic
    /* renamed from: n */
    public static final C57578p m180042n(@NotNull String applicationId, boolean forceRequery) {
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        if (!forceRequery) {
            Map<String, C57578p> map = fetchedAppSettings;
            if (map.containsKey(applicationId)) {
                return map.get(applicationId);
            }
        }
        C57583t c57583t = f228915a;
        JSONObject jSONObjectM180043e = c57583t.m180043e(applicationId);
        if (jSONObjectM180043e == null) {
            return null;
        }
        C57578p c57578pM180044i = c57583t.m180044i(applicationId, jSONObjectM180043e);
        if (Intrinsics.m123810e(applicationId, C18749v.m49443m())) {
            loadingState.set(a.SUCCESS);
            c57583t.m180046k();
        }
        return c57578pM180044i;
    }

    /* renamed from: e */
    public final JSONObject m180043e(String applicationId) {
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(APP_SETTING_FIELDS);
        bundle.putString("fields", TextUtils.join(",", arrayList));
        GraphRequest graphRequestM48786x = GraphRequest.INSTANCE.m48786x(null, "app", null);
        graphRequestM48786x.m48717E(true);
        graphRequestM48786x.m48720H(bundle);
        JSONObject jsonObject = graphRequestM48786x.m48725k().getJsonObject();
        return jsonObject == null ? new JSONObject() : jsonObject;
    }

    @NotNull
    /* renamed from: i */
    public final C57578p m180044i(@NotNull String applicationId, @NotNull JSONObject settingsJSON) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        Intrinsics.checkNotNullParameter(settingsJSON, "settingsJSON");
        JSONArray jSONArrayOptJSONArray = settingsJSON.optJSONArray("android_sdk_error_categories");
        C57564i.Companion companion = C57564i.INSTANCE;
        C57564i c57564iM179893a = companion.m179893a(jSONArrayOptJSONArray);
        if (c57564iM179893a == null) {
            c57564iM179893a = companion.m179894b();
        }
        C57564i c57564i = c57564iM179893a;
        int iOptInt = settingsJSON.optInt("app_events_feature_bitmask", 0);
        boolean z14 = (iOptInt & 8) != 0;
        boolean z15 = (iOptInt & 16) != 0;
        boolean z16 = (iOptInt & 32) != 0;
        boolean z17 = (iOptInt & 256) != 0;
        boolean z18 = (iOptInt & Http2.INITIAL_MAX_FRAME_SIZE) != 0;
        JSONArray jSONArrayOptJSONArray2 = settingsJSON.optJSONArray("auto_event_mapping_android");
        unityEventBindings = jSONArrayOptJSONArray2;
        if (jSONArrayOptJSONArray2 != null && C57587x.m180059b()) {
            C8255e c8255e = C8255e.f42283a;
            C8255e.m33746c(jSONArrayOptJSONArray2 == null ? null : jSONArrayOptJSONArray2.toString());
        }
        boolean zOptBoolean = settingsJSON.optBoolean("supports_implicit_sdk_logging", false);
        String strOptString = settingsJSON.optString("gdpv4_nux_content", "");
        Intrinsics.checkNotNullExpressionValue(strOptString, "settingsJSON.optString(APP_SETTING_NUX_CONTENT, \"\")");
        boolean zOptBoolean2 = settingsJSON.optBoolean("gdpv4_nux_enabled", false);
        int iOptInt2 = settingsJSON.optInt("app_events_session_timeout", C30163j.m90027a());
        EnumSet<EnumC57563h0> enumSetM179888a = EnumC57563h0.INSTANCE.m179888a(settingsJSON.optLong("seamless_login"));
        Map<String, Map<String, C57578p.b>> mapM180045j = m180045j(settingsJSON.optJSONObject("android_dialog_configs"));
        String strOptString2 = settingsJSON.optString("smart_login_bookmark_icon_url");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "settingsJSON.optString(SMART_LOGIN_BOOKMARK_ICON_URL)");
        String strOptString3 = settingsJSON.optString("smart_login_menu_icon_url");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "settingsJSON.optString(SMART_LOGIN_MENU_ICON_URL)");
        String strOptString4 = settingsJSON.optString("sdk_update_message");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "settingsJSON.optString(SDK_UPDATE_MESSAGE)");
        C57578p c57578p = new C57578p(zOptBoolean, strOptString, zOptBoolean2, iOptInt2, enumSetM179888a, mapM180045j, z14, c57564i, strOptString2, strOptString3, z15, z16, jSONArrayOptJSONArray2, strOptString4, z17, z18, settingsJSON.optString("aam_rules"), settingsJSON.optString("suggested_events_setting"), settingsJSON.optString("restrictive_data_filter_params"));
        fetchedAppSettings.put(applicationId, c57578p);
        return c57578p;
    }

    /* renamed from: j */
    public final Map<String, Map<String, C57578p.b>> m180045j(JSONObject dialogConfigResponse) {
        JSONArray jSONArrayOptJSONArray;
        int length;
        HashMap map = new HashMap();
        if (dialogConfigResponse != null && (jSONArrayOptJSONArray = dialogConfigResponse.optJSONArray("data")) != null && (length = jSONArrayOptJSONArray.length()) > 0) {
            int i14 = 0;
            while (true) {
                int i15 = i14 + 1;
                C57578p.b.Companion companion = C57578p.b.INSTANCE;
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i14);
                Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject, "dialogConfigData.optJSONObject(i)");
                C57578p.b bVarM180031a = companion.m180031a(jSONObjectOptJSONObject);
                if (bVarM180031a != null) {
                    String dialogName = bVarM180031a.getDialogName();
                    Map map2 = (Map) map.get(dialogName);
                    if (map2 == null) {
                        map2 = new HashMap();
                        map.put(dialogName, map2);
                    }
                    map2.put(bVarM180031a.getFeatureName(), bVarM180031a);
                }
                if (i15 >= length) {
                    break;
                }
                i14 = i15;
            }
        }
        return map;
    }

    /* renamed from: k */
    public final synchronized void m180046k() {
        a aVar = loadingState.get();
        if (a.NOT_LOADED != aVar && a.LOADING != aVar) {
            final C57578p c57578p = fetchedAppSettings.get(C18749v.m49443m());
            Handler handler = new Handler(Looper.getMainLooper());
            if (a.ERROR == aVar) {
                while (true) {
                    ConcurrentLinkedQueue<b> concurrentLinkedQueue = fetchedAppSettingsCallbacks;
                    if (concurrentLinkedQueue.isEmpty()) {
                        return;
                    }
                    final b bVarPoll = concurrentLinkedQueue.poll();
                    handler.post(new Runnable() { // from class: oi3.r
                        @Override // java.lang.Runnable
                        public final void run() {
                            C57583t.m180040l(bVarPoll);
                        }
                    });
                }
            } else {
                while (true) {
                    ConcurrentLinkedQueue<b> concurrentLinkedQueue2 = fetchedAppSettingsCallbacks;
                    if (concurrentLinkedQueue2.isEmpty()) {
                        return;
                    }
                    final b bVarPoll2 = concurrentLinkedQueue2.poll();
                    handler.post(new Runnable() { // from class: oi3.s
                        @Override // java.lang.Runnable
                        public final void run() {
                            C57583t.m180041m(bVarPoll2, c57578p);
                        }
                    });
                }
            }
        }
    }
}
