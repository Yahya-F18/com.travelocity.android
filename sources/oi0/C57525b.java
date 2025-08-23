package oi0;

import cf0.DatadogContext;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.gson.AbstractC19433k;
import com.google.gson.C19430h;
import com.google.gson.C19435m;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import pi0.C60259a;
import qi0.RumContext;

/* compiled from: WebViewReplayEventMapper.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u0000 \u00182\u00020\u0001:\u0001\u0012B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Loi0/b;", "", "", "webViewId", "Lpi0/a;", "offsetProvider", "<init>", "(Ljava/lang/String;Lpi0/a;)V", "Lcom/google/gson/m;", "event", "Lqi0/c;", "rumContext", "Lcf0/a;", "datadogContext", "b", "(Lcom/google/gson/m;Lqi0/c;Lcf0/a;)Lcom/google/gson/m;", "record", "browserViewId", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;Ljava/lang/String;Lqi0/c;)Lcom/google/gson/m;", "Ljava/lang/String;", "Lpi0/a;", "getOffsetProvider$dd_sdk_android_webview_release", "()Lpi0/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-webview_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: oi0.b */
/* loaded from: classes17.dex */
public final class C57525b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String webViewId;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C60259a offsetProvider;

    public C57525b(@NotNull String webViewId, @NotNull C60259a offsetProvider) {
        Intrinsics.checkNotNullParameter(webViewId, "webViewId");
        Intrinsics.checkNotNullParameter(offsetProvider, "offsetProvider");
        this.webViewId = webViewId;
        this.offsetProvider = offsetProvider;
    }

    /* renamed from: a */
    public final C19435m m179703a(C19435m record, String browserViewId, RumContext rumContext) {
        C19435m c19435m = new C19435m();
        c19435m.m53962A("application_id", rumContext.getApplicationId());
        c19435m.m53962A("session_id", rumContext.getSessionId());
        c19435m.m53962A("view_id", browserViewId);
        C19430h c19430h = new C19430h();
        c19430h.m53950u(record);
        Unit unit = Unit.f159932a;
        c19435m.m53972u("records", c19430h);
        return c19435m;
    }

    @NotNull
    /* renamed from: b */
    public final C19435m m179704b(@NotNull C19435m event, @NotNull RumContext rumContext, @NotNull DatadogContext datadogContext) throws IllegalStateException, NumberFormatException, ClassCastException {
        C19435m c19435mM53956k;
        AbstractC19433k abstractC19433kM53965D;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(rumContext, "rumContext");
        Intrinsics.checkNotNullParameter(datadogContext, "datadogContext");
        AbstractC19433k abstractC19433kM53965D2 = event.m53965D("view");
        String strMo53949o = null;
        C19435m c19435mM53956k2 = abstractC19433kM53965D2 != null ? abstractC19433kM53965D2.m53956k() : null;
        if (c19435mM53956k2 != null && (abstractC19433kM53965D = c19435mM53956k2.m53965D("id")) != null) {
            strMo53949o = abstractC19433kM53965D.mo53949o();
        }
        if (strMo53949o == null) {
            throw new IllegalStateException("The bundled web Replay event does not contain the mandatory view data");
        }
        AbstractC19433k abstractC19433kM53965D3 = event.m53965D("event");
        if (abstractC19433kM53965D3 == null || (c19435mM53956k = abstractC19433kM53965D3.m53956k()) == null) {
            throw new IllegalStateException("The bundled web Replay event does not contain the record data");
        }
        long jM188150a = this.offsetProvider.m188150a(strMo53949o, datadogContext);
        AbstractC19433k abstractC19433kM53965D4 = c19435mM53956k.m53965D("timestamp");
        if (abstractC19433kM53965D4 != null) {
            Intrinsics.checkNotNullExpressionValue(abstractC19433kM53965D4, "get(TIMESTAMP_KEY)");
            c19435mM53956k.m53975y("timestamp", Long.valueOf(abstractC19433kM53965D4.mo53947m() + jM188150a));
        }
        c19435mM53956k.m53962A("slotId", this.webViewId);
        return m179703a(c19435mM53956k, strMo53949o, rumContext);
    }
}
