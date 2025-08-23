package oi3;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.facebook.C18749v;
import com.facebook.GraphRequest;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pi3.C60270b;
import pi3.GateKeeper;

/* compiled from: FetchedAppGateKeepersManager.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u00012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0011\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\rH\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0003J#\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b0\u00182\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0003J\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b \u0010!R\u0016\u0010$\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010&R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00040(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010)R \u0010-\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\r0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010,R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010.R\u0018\u00101\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u00100¨\u00063"}, m122960d2 = {"Loi3/o;", "", "<init>", "()V", "Loi3/o$a;", "callback", "", "h", "(Loi3/o$a;)V", "", "applicationId", "", "forceRequery", "Lorg/json/JSONObject;", "m", "(Ljava/lang/String;Z)Lorg/json/JSONObject;", "name", "defaultValue", "d", "(Ljava/lang/String;Ljava/lang/String;Z)Z", "gateKeepersJSON", "j", "(Ljava/lang/String;Lorg/json/JSONObject;)Lorg/json/JSONObject;", "g", "", "e", "(Ljava/lang/String;)Ljava/util/Map;", "k", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Lorg/json/JSONObject;", "", "timestamp", PhoneLaunchActivity.TAG, "(Ljava/lang/Long;)Z", "b", "Ljava/lang/String;", "TAG", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isLoading", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "callbacks", "", "Ljava/util/Map;", "fetchedAppGateKeepers", "Ljava/lang/Long;", "Lpi3/b;", "Lpi3/b;", "gateKeeperRuntimeCache", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: oi3.o */
/* loaded from: classes8.dex */
public final class C57576o {

    /* renamed from: a */
    @NotNull
    public static final C57576o f228872a = new C57576o();

    /* renamed from: b, reason: from kotlin metadata */
    public static final String TAG = Reflection.m123839c(C57576o.class).mo123794y();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final AtomicBoolean isLoading = new AtomicBoolean(false);

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final ConcurrentLinkedQueue<a> callbacks = new ConcurrentLinkedQueue<>();

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Map<String, JSONObject> fetchedAppGateKeepers = new ConcurrentHashMap();

    /* renamed from: f, reason: from kotlin metadata */
    public static Long timestamp;

    /* renamed from: g, reason: from kotlin metadata */
    public static C60270b gateKeeperRuntimeCache;

    /* compiled from: FetchedAppGateKeepersManager.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Loi3/o$a;", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: oi3.o$a */
    public interface a {
        /* renamed from: a */
        void mo179991a();
    }

    @JvmStatic
    /* renamed from: d */
    public static final boolean m180006d(@NotNull String name, String applicationId, boolean defaultValue) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(name, "name");
        Map<String, Boolean> mapM180013e = f228872a.m180013e(applicationId);
        return (mapM180013e.containsKey(name) && (bool = mapM180013e.get(name)) != null) ? bool.booleanValue() : defaultValue;
    }

    @JvmStatic
    /* renamed from: h */
    public static final synchronized void m180007h(a callback) {
        if (callback != null) {
            try {
                callbacks.add(callback);
            } catch (Throwable th4) {
                throw th4;
            }
        }
        final String strM49443m = C18749v.m49443m();
        C57576o c57576o = f228872a;
        if (c57576o.m180014f(timestamp) && fetchedAppGateKeepers.containsKey(strM49443m)) {
            c57576o.m180016k();
            return;
        }
        final Context contextM49442l = C18749v.m49442l();
        StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
        final String str = String.format("com.facebook.internal.APP_GATEKEEPERS.%s", Arrays.copyOf(new Object[]{strM49443m}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
        if (contextM49442l == null) {
            return;
        }
        JSONObject jSONObject = null;
        String string = contextM49442l.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).getString(str, null);
        if (!C57569k0.m179918X(string)) {
            try {
                jSONObject = new JSONObject(string);
            } catch (JSONException e14) {
                C57569k0.m179926d0("FacebookSDK", e14);
            }
            if (jSONObject != null) {
                m180009j(strM49443m, jSONObject);
            }
        }
        Executor executorM49450t = C18749v.m49450t();
        if (executorM49450t == null) {
            return;
        }
        if (isLoading.compareAndSet(false, true)) {
            executorM49450t.execute(new Runnable() { // from class: oi3.m
                @Override // java.lang.Runnable
                public final void run() {
                    C57576o.m180008i(strM49443m, contextM49442l, str);
                }
            });
        }
    }

    /* renamed from: i */
    public static final void m180008i(String applicationId, Context context, String gateKeepersKey) {
        Intrinsics.checkNotNullParameter(applicationId, "$applicationId");
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(gateKeepersKey, "$gateKeepersKey");
        C57576o c57576o = f228872a;
        JSONObject jSONObjectM180012c = c57576o.m180012c(applicationId);
        if (jSONObjectM180012c.length() != 0) {
            m180009j(applicationId, jSONObjectM180012c);
            context.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).edit().putString(gateKeepersKey, jSONObjectM180012c.toString()).apply();
            timestamp = Long.valueOf(System.currentTimeMillis());
        }
        c57576o.m180016k();
        isLoading.set(false);
    }

    @JvmStatic
    @NotNull
    /* renamed from: j */
    public static final synchronized JSONObject m180009j(@NotNull String applicationId, JSONObject gateKeepersJSON) {
        JSONObject jSONObject;
        JSONArray jSONArrayOptJSONArray;
        try {
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            jSONObject = fetchedAppGateKeepers.get(applicationId);
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            int i14 = 0;
            JSONObject jSONObjectOptJSONObject = null;
            if (gateKeepersJSON != null && (jSONArrayOptJSONArray = gateKeepersJSON.optJSONArray("data")) != null) {
                jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0);
            }
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("gatekeepers");
            if (jSONArrayOptJSONArray2 == null) {
                jSONArrayOptJSONArray2 = new JSONArray();
            }
            int length = jSONArrayOptJSONArray2.length();
            if (length > 0) {
                while (true) {
                    int i15 = i14 + 1;
                    try {
                        JSONObject jSONObject2 = jSONArrayOptJSONArray2.getJSONObject(i14);
                        jSONObject.put(jSONObject2.getString(Element.JSON_PROPERTY_KEY), jSONObject2.getBoolean("value"));
                    } catch (JSONException e14) {
                        C57569k0.m179926d0("FacebookSDK", e14);
                    }
                    if (i15 >= length) {
                        break;
                    }
                    i14 = i15;
                }
            }
            fetchedAppGateKeepers.put(applicationId, jSONObject);
        } catch (Throwable th4) {
            throw th4;
        }
        return jSONObject;
    }

    /* renamed from: l */
    public static final void m180010l(a aVar) {
        aVar.mo179991a();
    }

    @JvmStatic
    @NotNull
    /* renamed from: m */
    public static final JSONObject m180011m(@NotNull String applicationId, boolean forceRequery) {
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        if (!forceRequery) {
            Map<String, JSONObject> map = fetchedAppGateKeepers;
            if (map.containsKey(applicationId)) {
                JSONObject jSONObject = map.get(applicationId);
                return jSONObject == null ? new JSONObject() : jSONObject;
            }
        }
        JSONObject jSONObjectM180012c = f228872a.m180012c(applicationId);
        Context contextM49442l = C18749v.m49442l();
        StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
        String str = String.format("com.facebook.internal.APP_GATEKEEPERS.%s", Arrays.copyOf(new Object[]{applicationId}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
        contextM49442l.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).edit().putString(str, jSONObjectM180012c.toString()).apply();
        return m180009j(applicationId, jSONObjectM180012c);
    }

    /* renamed from: c */
    public final JSONObject m180012c(String applicationId) {
        Bundle bundle = new Bundle();
        bundle.putString(C20314k.a.f69530b, "android");
        bundle.putString(C20314k.a.f69546r, C18749v.m49410B());
        bundle.putString("fields", "gatekeepers");
        GraphRequest.Companion companion = GraphRequest.INSTANCE;
        StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
        String str = String.format("app/%s", Arrays.copyOf(new Object[]{"mobile_sdk_gk"}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
        GraphRequest graphRequestM48786x = companion.m48786x(null, str, null);
        graphRequestM48786x.m48720H(bundle);
        JSONObject jsonObject = graphRequestM48786x.m48725k().getJsonObject();
        return jsonObject == null ? new JSONObject() : jsonObject;
    }

    @NotNull
    /* renamed from: e */
    public final Map<String, Boolean> m180013e(String applicationId) {
        m180015g();
        if (applicationId != null) {
            Map<String, JSONObject> map = fetchedAppGateKeepers;
            if (map.containsKey(applicationId)) {
                C60270b c60270b = gateKeeperRuntimeCache;
                List<GateKeeper> listM188181a = c60270b == null ? null : c60270b.m188181a(applicationId);
                if (listM188181a != null) {
                    HashMap map2 = new HashMap();
                    for (GateKeeper gateKeeper : listM188181a) {
                        map2.put(gateKeeper.getName(), Boolean.valueOf(gateKeeper.getValue()));
                    }
                    return map2;
                }
                HashMap map3 = new HashMap();
                JSONObject jSONObject = map.get(applicationId);
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String key = itKeys.next();
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    map3.put(key, Boolean.valueOf(jSONObject.optBoolean(key)));
                }
                C60270b c60270b2 = gateKeeperRuntimeCache;
                if (c60270b2 == null) {
                    c60270b2 = new C60270b();
                }
                ArrayList arrayList = new ArrayList(map3.size());
                for (Map.Entry entry : map3.entrySet()) {
                    arrayList.add(new GateKeeper((String) entry.getKey(), ((Boolean) entry.getValue()).booleanValue()));
                }
                c60270b2.m188182b(applicationId, arrayList);
                gateKeeperRuntimeCache = c60270b2;
                return map3;
            }
        }
        return new HashMap();
    }

    /* renamed from: f */
    public final boolean m180014f(Long timestamp2) {
        return timestamp2 != null && System.currentTimeMillis() - timestamp2.longValue() < 3600000;
    }

    /* renamed from: g */
    public final void m180015g() {
        m180007h(null);
    }

    /* renamed from: k */
    public final void m180016k() {
        Handler handler = new Handler(Looper.getMainLooper());
        while (true) {
            ConcurrentLinkedQueue<a> concurrentLinkedQueue = callbacks;
            if (concurrentLinkedQueue.isEmpty()) {
                return;
            }
            final a aVarPoll = concurrentLinkedQueue.poll();
            if (aVarPoll != null) {
                handler.post(new Runnable() { // from class: oi3.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        C57576o.m180010l(aVarPoll);
                    }
                });
            }
        }
    }
}
