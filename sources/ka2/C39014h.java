package ka2;

import android.webkit.JavascriptInterface;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.gson.C19427e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import la2.PaymentIFrameData;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74589u;
import vj0.InterfaceC77835d;

/* compiled from: InsurtechPaymentWebViewHandler.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lka2/h;", "", "Lvj0/d;", "signalProvider", "Ltz2/u;", "telemetryProvider", "<init>", "(Lvj0/d;Ltz2/u;)V", "", "msg", "", "postMessage", "(Ljava/lang/String;)V", "Lla2/b;", "data", "d", "(Lla2/b;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lvj0/d;", "Ltz2/u;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ka2.h */
/* loaded from: classes19.dex */
public final class C39014h {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC77835d signalProvider;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74589u telemetryProvider;

    public C39014h(@NotNull InterfaceC77835d signalProvider, @NotNull InterfaceC74589u telemetryProvider) {
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        this.signalProvider = signalProvider;
        this.telemetryProvider = telemetryProvider;
    }

    /* renamed from: a */
    public final void m116537a(PaymentIFrameData data) {
        data.m136729a();
        throw null;
    }

    /* renamed from: b */
    public final void m116538b(PaymentIFrameData data) {
        data.m136729a();
        throw null;
    }

    /* renamed from: c */
    public final void m116539c(PaymentIFrameData data) {
        data.m136729a();
        throw null;
    }

    /* renamed from: d */
    public final void m116540d(@NotNull PaymentIFrameData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        String type = data.getType();
        if (Intrinsics.m123810e(type, EnumC39015i.f151233f.getValue())) {
            m116537a(data);
        } else if (Intrinsics.m123810e(type, EnumC39015i.f151235h.getValue())) {
            m116539c(data);
        } else if (Intrinsics.m123810e(type, EnumC39015i.f151236i.getValue())) {
            m116538b(data);
        }
    }

    @JavascriptInterface
    public final void postMessage(String msg) {
        if (msg == null) {
            return;
        }
        try {
            if (StringsKt.m130301U(msg, "type", false, 2, null)) {
                PaymentIFrameData paymentIFrameData = (PaymentIFrameData) new C19427e().m53906l(msg, PaymentIFrameData.class);
                Intrinsics.m123812g(paymentIFrameData);
                m116540d(paymentIFrameData);
            }
        } catch (Exception unused) {
        }
    }
}
