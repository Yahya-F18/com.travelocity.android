package ji3;

import android.util.Log;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.C18749v;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import oi3.C57569k0;
import oi3.C57578p;
import oi3.C57583t;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import ti3.C72602a;

/* compiled from: RestrictiveDataManager.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\tJ-\u0010\f\u001a\u00020\u00042\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J!\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015R\u001c\u0010\u0019\u001a\n \u0017*\u0004\u0018\u00010\u00060\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001cR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001f¨\u0006!"}, m122960d2 = {"Lji3/a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "", "eventName", "e", "(Ljava/lang/String;)Ljava/lang/String;", "", "parameters", PhoneLaunchActivity.TAG, "(Ljava/util/Map;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "paramKey", "b", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "d", "(Ljava/lang/String;)Z", "Z", "enabled", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "TAG", "", "Lji3/a$a;", "Ljava/util/List;", "restrictiveParamFilters", "", "Ljava/util/Set;", "restrictedEvents", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: ji3.a */
/* loaded from: classes7.dex */
public final class C36682a {

    /* renamed from: b, reason: from kotlin metadata */
    public static boolean enabled;

    /* renamed from: a */
    @NotNull
    public static final C36682a f140880a = new C36682a();

    /* renamed from: c, reason: from kotlin metadata */
    public static final String TAG = C36682a.class.getCanonicalName();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<a> restrictiveParamFilters = new ArrayList();

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Set<String> restrictedEvents = new CopyOnWriteArraySet();

    /* compiled from: RestrictiveDataManager.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n\"\u0004\b\u000b\u0010\fR0\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lji3/a$a;", "", "", "eventName", "", "restrictiveParams", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "()Ljava/lang/String;", "setEventName", "(Ljava/lang/String;)V", "b", "Ljava/util/Map;", "()Ljava/util/Map;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/Map;)V", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: ji3.a$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public String eventName;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public Map<String, String> restrictiveParams;

        public a(@NotNull String eventName, @NotNull Map<String, String> restrictiveParams) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(restrictiveParams, "restrictiveParams");
            this.eventName = eventName;
            this.restrictiveParams = restrictiveParams;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getEventName() {
            return this.eventName;
        }

        @NotNull
        /* renamed from: b */
        public final Map<String, String> m109613b() {
            return this.restrictiveParams;
        }

        /* renamed from: c */
        public final void m109614c(@NotNull Map<String, String> map) {
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            this.restrictiveParams = map;
        }
    }

    @JvmStatic
    /* renamed from: a */
    public static final void m109606a() {
        if (C72602a.m228783d(C36682a.class)) {
            return;
        }
        try {
            enabled = true;
            f140880a.m109610c();
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C36682a.class);
        }
    }

    @JvmStatic
    @NotNull
    /* renamed from: e */
    public static final String m109607e(@NotNull String eventName) {
        if (C72602a.m228783d(C36682a.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            if (enabled) {
                if (f140880a.m109611d(eventName)) {
                    return "_removed_";
                }
            }
            return eventName;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C36682a.class);
            return null;
        }
    }

    @JvmStatic
    /* renamed from: f */
    public static final void m109608f(@NotNull Map<String, String> parameters, @NotNull String eventName) {
        if (C72602a.m228783d(C36682a.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            if (enabled) {
                HashMap map = new HashMap();
                for (String str : new ArrayList(parameters.keySet())) {
                    String strM109609b = f140880a.m109609b(eventName, str);
                    if (strM109609b != null) {
                        map.put(str, strM109609b);
                        parameters.remove(str);
                    }
                }
                if (map.isEmpty()) {
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    for (Map.Entry entry : map.entrySet()) {
                        jSONObject.put((String) entry.getKey(), (String) entry.getValue());
                    }
                    parameters.put("_restrictedParams", jSONObject.toString());
                } catch (JSONException unused) {
                }
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C36682a.class);
        }
    }

    /* renamed from: b */
    public final String m109609b(String eventName, String paramKey) {
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            try {
                for (a aVar : new ArrayList(restrictiveParamFilters)) {
                    if (aVar != null && Intrinsics.m123810e(eventName, aVar.getEventName())) {
                        for (String str : aVar.m109613b().keySet()) {
                            if (Intrinsics.m123810e(paramKey, str)) {
                                return aVar.m109613b().get(str);
                            }
                        }
                    }
                }
            } catch (Exception e14) {
                Log.w(TAG, "getMatchedRuleType failed", e14);
            }
            return null;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }

    /* renamed from: c */
    public final void m109610c() {
        String restrictiveDataSetting;
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            C57583t c57583t = C57583t.f228915a;
            C57578p c57578pM180042n = C57583t.m180042n(C18749v.m49443m(), false);
            if (c57578pM180042n == null || (restrictiveDataSetting = c57578pM180042n.getRestrictiveDataSetting()) == null || restrictiveDataSetting.length() == 0) {
                return;
            }
            JSONObject jSONObject = new JSONObject(restrictiveDataSetting);
            restrictiveParamFilters.clear();
            restrictedEvents.clear();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                JSONObject jSONObject2 = jSONObject.getJSONObject(key);
                if (jSONObject2 != null) {
                    JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("restrictive_param");
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    a aVar = new a(key, new HashMap());
                    if (jSONObjectOptJSONObject != null) {
                        aVar.m109614c(C57569k0.m179945o(jSONObjectOptJSONObject));
                        restrictiveParamFilters.add(aVar);
                    }
                    if (jSONObject2.has("process_event_name")) {
                        restrictedEvents.add(aVar.getEventName());
                    }
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    /* renamed from: d */
    public final boolean m109611d(String eventName) {
        if (C72602a.m228783d(this)) {
            return false;
        }
        try {
            return restrictedEvents.contains(eventName);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return false;
        }
    }
}
