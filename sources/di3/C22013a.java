package di3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.C18749v;
import com.p063eg.clickstream.serde.Key;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import oi3.C57569k0;
import oi3.C57578p;
import oi3.C57583t;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;
import ti3.C72602a;
import yh3.C85457d;

/* compiled from: EventDeactivationManager.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003J\u001d\u0010\t\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ-\u0010\u000f\u001a\u00020\u00042\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\u0006\u0010\u000e\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003R\u0016\u0010\u0014\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00150\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0016R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Ldi3/a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "", "Lyh3/d;", Key.EVENTS, "d", "(Ljava/util/List;)V", "", "", "parameters", "eventName", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/Map;Ljava/lang/String;)V", "b", "", "Z", "enabled", "Ldi3/a$a;", "Ljava/util/List;", "deprecatedParamFilters", "", "Ljava/util/Set;", "deprecatedEvents", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: di3.a */
/* loaded from: classes7.dex */
public final class C22013a {

    /* renamed from: b, reason: from kotlin metadata */
    public static boolean enabled;

    /* renamed from: a */
    @NotNull
    public static final C22013a f76118a = new C22013a();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<a> deprecatedParamFilters = new ArrayList();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Set<String> deprecatedEvents = new HashSet();

    /* compiled from: EventDeactivationManager.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000e\u001a\u0004\b\b\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Ldi3/a$a;", "", "", "eventName", "", "deprecateParams", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "()Ljava/lang/String;", "setEventName", "(Ljava/lang/String;)V", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;)V", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: di3.a$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public String eventName;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public List<String> deprecateParams;

        public a(@NotNull String eventName, @NotNull List<String> deprecateParams) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(deprecateParams, "deprecateParams");
            this.eventName = eventName;
            this.deprecateParams = deprecateParams;
        }

        @NotNull
        /* renamed from: a */
        public final List<String> m64596a() {
            return this.deprecateParams;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getEventName() {
            return this.eventName;
        }

        /* renamed from: c */
        public final void m64598c(@NotNull List<String> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.deprecateParams = list;
        }
    }

    @JvmStatic
    /* renamed from: a */
    public static final void m64592a() {
        if (C72602a.m228783d(C22013a.class)) {
            return;
        }
        try {
            enabled = true;
            f76118a.m64595b();
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C22013a.class);
        }
    }

    @JvmStatic
    /* renamed from: c */
    public static final void m64593c(@NotNull Map<String, String> parameters, @NotNull String eventName) {
        if (C72602a.m228783d(C22013a.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            if (enabled) {
                ArrayList<String> arrayList = new ArrayList(parameters.keySet());
                for (a aVar : new ArrayList(deprecatedParamFilters)) {
                    if (Intrinsics.m123810e(aVar.getEventName(), eventName)) {
                        for (String str : arrayList) {
                            if (aVar.m64596a().contains(str)) {
                                parameters.remove(str);
                            }
                        }
                    }
                }
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C22013a.class);
        }
    }

    @JvmStatic
    /* renamed from: d */
    public static final void m64594d(@NotNull List<C85457d> events) {
        if (C72602a.m228783d(C22013a.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(events, "events");
            if (enabled) {
                Iterator<C85457d> it = events.iterator();
                while (it.hasNext()) {
                    if (deprecatedEvents.contains(it.next().getName())) {
                        it.remove();
                    }
                }
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C22013a.class);
        }
    }

    /* renamed from: b */
    public final synchronized void m64595b() {
        C57578p c57578pM180042n;
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            C57583t c57583t = C57583t.f228915a;
            c57578pM180042n = C57583t.m180042n(C18749v.m49443m(), false);
        } catch (Exception unused) {
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return;
        }
        if (c57578pM180042n == null) {
            return;
        }
        String restrictiveDataSetting = c57578pM180042n.getRestrictiveDataSetting();
        if (restrictiveDataSetting != null && restrictiveDataSetting.length() > 0) {
            JSONObject jSONObject = new JSONObject(restrictiveDataSetting);
            deprecatedParamFilters.clear();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                JSONObject jSONObject2 = jSONObject.getJSONObject(key);
                if (jSONObject2 != null) {
                    if (jSONObject2.optBoolean("is_deprecated_event")) {
                        Set<String> set = deprecatedEvents;
                        Intrinsics.checkNotNullExpressionValue(key, "key");
                        set.add(key);
                    } else {
                        JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("deprecated_param");
                        Intrinsics.checkNotNullExpressionValue(key, "key");
                        a aVar = new a(key, new ArrayList());
                        if (jSONArrayOptJSONArray != null) {
                            aVar.m64598c(C57569k0.m179941m(jSONArrayOptJSONArray));
                        }
                        deprecatedParamFilters.add(aVar);
                    }
                }
            }
        }
    }
}
