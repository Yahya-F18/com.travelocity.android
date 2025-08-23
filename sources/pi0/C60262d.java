package pi0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.gson.AbstractC19433k;
import com.google.gson.C19435m;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qi0.InterfaceC62433a;
import qi0.RumContext;

/* compiled from: WebViewRumEventMapper.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lpi0/d;", "", "Lqi0/a;", "nativeRumViewsCache", "<init>", "(Lqi0/a;)V", "Lcom/google/gson/m;", "event", "Lqi0/c;", "rumContext", "", "timeOffset", "", "sessionReplayEnabled", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;Lqi0/c;JZ)Lcom/google/gson/m;", "Lqi0/a;", "b", "dd-sdk-android-webview_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: pi0.d */
/* loaded from: classes17.dex */
public final class C60262d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC62433a nativeRumViewsCache;

    public C60262d(@NotNull InterfaceC62433a nativeRumViewsCache) {
        Intrinsics.checkNotNullParameter(nativeRumViewsCache, "nativeRumViewsCache");
        this.nativeRumViewsCache = nativeRumViewsCache;
    }

    @NotNull
    /* renamed from: a */
    public final C19435m m188161a(@NotNull C19435m event, RumContext rumContext, long timeOffset, boolean sessionReplayEnabled) throws IllegalStateException, NumberFormatException, ClassCastException {
        Intrinsics.checkNotNullParameter(event, "event");
        C19435m c19435m = new C19435m();
        c19435m.m53962A("source", "android");
        AbstractC19433k abstractC19433kM53965D = event.m53965D("date");
        if (abstractC19433kM53965D != null) {
            long jMo53947m = abstractC19433kM53965D.mo53947m();
            String strMo194491b = this.nativeRumViewsCache.mo194491b(jMo53947m);
            if (strMo194491b != null) {
                C19435m c19435m2 = new C19435m();
                c19435m2.m53962A("id", strMo194491b);
                Unit unit = Unit.f159932a;
                c19435m.m53972u("view", c19435m2);
            }
            event.m53975y("date", Long.valueOf(jMo53947m + timeOffset));
        }
        event.m53972u("container", c19435m);
        AbstractC19433k abstractC19433kM53965D2 = event.m53965D("_dd");
        C19435m c19435mM53956k = abstractC19433kM53965D2 != null ? abstractC19433kM53965D2.m53956k() : null;
        if (c19435mM53956k != null) {
            AbstractC19433k abstractC19433kM53965D3 = c19435mM53956k.m53965D("session");
            C19435m c19435mM53956k2 = abstractC19433kM53965D3 != null ? abstractC19433kM53965D3.m53956k() : null;
            if (c19435mM53956k2 == null) {
                c19435mM53956k2 = new C19435m();
            }
            c19435mM53956k.m53972u("session", c19435mM53956k2);
            if (!sessionReplayEnabled) {
                c19435mM53956k.m53971K("replay_stats");
            }
        }
        if (rumContext != null) {
            C19435m c19435mM53967F = event.m53967F("application");
            C19435m c19435mM53956k3 = c19435mM53967F != null ? c19435mM53967F.m53956k() : null;
            if (c19435mM53956k3 == null) {
                c19435mM53956k3 = new C19435m();
            }
            C19435m c19435mM53967F2 = event.m53967F("session");
            C19435m c19435mM53956k4 = c19435mM53967F2 != null ? c19435mM53967F2.m53956k() : null;
            if (c19435mM53956k4 == null) {
                c19435mM53956k4 = new C19435m();
            }
            c19435mM53956k3.m53962A("id", rumContext.getApplicationId());
            c19435mM53956k4.m53962A("id", rumContext.getSessionId());
            if (!sessionReplayEnabled) {
                c19435mM53956k4.m53971K("has_replay");
            }
            event.m53972u("application", c19435mM53956k3);
            event.m53972u("session", c19435mM53956k4);
        }
        return event;
    }
}
