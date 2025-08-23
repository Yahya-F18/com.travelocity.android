package hh0;

import android.content.Context;
import android.os.Looper;
import android.util.Printer;
import bf0.InterfaceC6449b;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import nh0.InterfaceC55128b;
import org.jetbrains.annotations.NotNull;
import xh0.InterfaceC82987q;
import zg0.C87222a;
import zg0.InterfaceC87227f;

/* compiled from: MainLooperLongTaskStrategy.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\b\u0000\u0018\u0000 ,2\u00020\u00012\u00020\u0002:\u0001-B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001f\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010!R\u0016\u0010&\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010!R\u0016\u0010)\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006."}, m122960d2 = {"Lhh0/a;", "Landroid/util/Printer;", "Lxh0/q;", "", "thresholdMs", "<init>", "(J)V", "Lbf0/b;", "sdkCore", "Landroid/content/Context;", "context", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lbf0/b;Landroid/content/Context;)V", "unregister", "(Landroid/content/Context;)V", "", "x", "println", "(Ljava/lang/String;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", GrowthMobileProviderImpl.MESSAGE, "e", "d", "J", "getThresholdMs$dd_sdk_android_rum_release", "()J", "thresholdNS", PhoneLaunchActivity.TAG, "startUptimeNs", "g", "Ljava/lang/String;", "target", "h", "Lbf0/b;", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: hh0.a, reason: from toString */
/* loaded from: classes17.dex */
public final class MainLooperLongTaskStrategy implements Printer, InterfaceC82987q {

    /* renamed from: d, reason: from kotlin metadata */
    public final long thresholdMs;

    /* renamed from: e, reason: from kotlin metadata */
    public final long thresholdNS;

    /* renamed from: f, reason: from kotlin metadata */
    public long startUptimeNs;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public String target = "";

    /* renamed from: h, reason: from kotlin metadata */
    public InterfaceC6449b sdkCore;

    public MainLooperLongTaskStrategy(long j14) {
        this.thresholdMs = j14;
        this.thresholdNS = TimeUnit.MILLISECONDS.toNanos(j14);
    }

    @Override // xh0.InterfaceC82987q
    /* renamed from: c */
    public void mo95029c(@NotNull InterfaceC6449b sdkCore, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        Intrinsics.checkNotNullParameter(context, "context");
        this.sdkCore = sdkCore;
        Looper.getMainLooper().setMessageLogging(this);
    }

    /* renamed from: e */
    public final void m95030e(String message) {
        InterfaceC6449b interfaceC6449b;
        long jNanoTime = System.nanoTime();
        if (C41405k.m130413P(message, ">>>>> Dispatching to ", false, 2, null)) {
            String strSubstring = message.substring(21);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            this.target = strSubstring;
            this.startUptimeNs = jNanoTime;
            return;
        }
        if (C41405k.m130413P(message, "<<<<< Finished to ", false, 2, null)) {
            long j14 = jNanoTime - this.startUptimeNs;
            if (j14 <= this.thresholdNS || (interfaceC6449b = this.sdkCore) == null) {
                return;
            }
            if (interfaceC6449b == null) {
                Intrinsics.m123828w("sdkCore");
                interfaceC6449b = null;
            }
            InterfaceC87227f interfaceC87227fM274015a = C87222a.m274015a(interfaceC6449b);
            InterfaceC55128b interfaceC55128b = interfaceC87227fM274015a instanceof InterfaceC55128b ? (InterfaceC55128b) interfaceC87227fM274015a : null;
            if (interfaceC55128b != null) {
                interfaceC55128b.mo171538j(j14, this.target);
            }
        }
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.m123810e(MainLooperLongTaskStrategy.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.m123813h(other, "null cannot be cast to non-null type com.datadog.android.rum.internal.instrumentation.MainLooperLongTaskStrategy");
        return this.thresholdMs == ((MainLooperLongTaskStrategy) other).thresholdMs;
    }

    public int hashCode() {
        return Long.hashCode(this.thresholdMs);
    }

    @Override // android.util.Printer
    public void println(String x14) {
        if (x14 != null) {
            m95030e(x14);
        }
    }

    @NotNull
    public String toString() {
        return "MainLooperLongTaskStrategy(" + this.thresholdMs + ")";
    }

    @Override // xh0.InterfaceC82987q
    public void unregister(Context context) {
        Looper.getMainLooper().setMessageLogging(null);
    }
}
