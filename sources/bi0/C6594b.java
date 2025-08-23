package bi0;

import af0.C0755b;
import bf0.InterfaceC6449b;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import df0.InterfaceC21725e;
import di0.C21885a;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Trace.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lbi0/b;", "", "<init>", "()V", "Lbi0/c;", "traceConfiguration", "Lbf0/b;", "sdkCore", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lbi0/c;Lbf0/b;)V", "dd-sdk-android-trace_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: bi0.b */
/* loaded from: classes17.dex */
public final class C6594b {

    /* renamed from: a */
    @NotNull
    public static final C6594b f34687a = new C6594b();

    @JvmStatic
    @JvmOverloads
    /* renamed from: a */
    public static final void m28652a(@NotNull TraceConfiguration traceConfiguration, @NotNull InterfaceC6449b sdkCore) {
        Intrinsics.checkNotNullParameter(traceConfiguration, "traceConfiguration");
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        InterfaceC21725e interfaceC21725e = (InterfaceC21725e) sdkCore;
        interfaceC21725e.mo63817p(new C21885a(interfaceC21725e, traceConfiguration.getCustomEndpointUrl(), traceConfiguration.getEventMapper(), traceConfiguration.getNetworkInfoEnabled()));
    }

    /* renamed from: b */
    public static /* synthetic */ void m28653b(TraceConfiguration traceConfiguration, InterfaceC6449b interfaceC6449b, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            interfaceC6449b = C0755b.m2488b(null, 1, null);
        }
        m28652a(traceConfiguration, interfaceC6449b);
    }
}
