package yh3;

import android.content.Context;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.C18749v;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import oi3.C57548a;
import org.jetbrains.annotations.NotNull;

/* compiled from: AppEventCollection.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\n\u001a\u00020\tH\u0086\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0014R \u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00120\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018R\u0011\u0010\u001d\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Lyh3/e;", "", "<init>", "()V", "Lyh3/d0;", "persistedEvents", "", "b", "(Lyh3/d0;)V", "Lyh3/a;", "accessTokenAppIdPair", "Lyh3/d;", "appEvent", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lyh3/a;Lyh3/d;)V", "", PhoneLaunchActivity.TAG, "()Ljava/util/Set;", "Lyh3/e0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lyh3/a;)Lyh3/e0;", "accessTokenAppId", "e", "Ljava/util/HashMap;", "Ljava/util/HashMap;", "stateMap", "", "d", "()I", "eventCount", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: yh3.e */
/* loaded from: classes7.dex */
public final class C85459e {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final HashMap<C85451a, C85460e0> stateMap = new HashMap<>();

    /* renamed from: a */
    public final synchronized void m268521a(@NotNull C85451a accessTokenAppIdPair, @NotNull C85457d appEvent) {
        Intrinsics.checkNotNullParameter(accessTokenAppIdPair, "accessTokenAppIdPair");
        Intrinsics.checkNotNullParameter(appEvent, "appEvent");
        C85460e0 c85460e0M268525e = m268525e(accessTokenAppIdPair);
        if (c85460e0M268525e != null) {
            c85460e0M268525e.m268527a(appEvent);
        }
    }

    /* renamed from: b */
    public final synchronized void m268522b(C85458d0 persistedEvents) {
        if (persistedEvents == null) {
            return;
        }
        for (Map.Entry<C85451a, List<C85457d>> entry : persistedEvents.m268520b()) {
            C85460e0 c85460e0M268525e = m268525e(entry.getKey());
            if (c85460e0M268525e != null) {
                Iterator<C85457d> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    c85460e0M268525e.m268527a(it.next());
                }
            }
        }
    }

    /* renamed from: c */
    public final synchronized C85460e0 m268523c(@NotNull C85451a accessTokenAppIdPair) {
        Intrinsics.checkNotNullParameter(accessTokenAppIdPair, "accessTokenAppIdPair");
        return this.stateMap.get(accessTokenAppIdPair);
    }

    /* renamed from: d */
    public final synchronized int m268524d() {
        int iM268529c;
        Iterator<C85460e0> it = this.stateMap.values().iterator();
        iM268529c = 0;
        while (it.hasNext()) {
            iM268529c += it.next().m268529c();
        }
        return iM268529c;
    }

    /* renamed from: e */
    public final synchronized C85460e0 m268525e(C85451a accessTokenAppId) {
        Context contextM49442l;
        C57548a c57548aM179775e;
        C85460e0 c85460e0 = this.stateMap.get(accessTokenAppId);
        if (c85460e0 == null && (c57548aM179775e = C57548a.INSTANCE.m179775e((contextM49442l = C18749v.m49442l()))) != null) {
            c85460e0 = new C85460e0(c57548aM179775e, C85472o.INSTANCE.m268574c(contextM49442l));
        }
        if (c85460e0 == null) {
            return null;
        }
        this.stateMap.put(accessTokenAppId, c85460e0);
        return c85460e0;
    }

    @NotNull
    /* renamed from: f */
    public final synchronized Set<C85451a> m268526f() {
        Set<C85451a> setKeySet;
        setKeySet = this.stateMap.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "stateMap.keys");
        return setKeySet;
    }
}
