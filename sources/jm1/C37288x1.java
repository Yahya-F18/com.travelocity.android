package jm1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vj0.InterfaceC77835d;

/* compiled from: SignalPublisher.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvj0/d;", "signalProvider", "", "moduleName", "Ljm1/a2;", "payload", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lvj0/d;Ljava/lang/String;Ljm1/a2;)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jm1.x1 */
/* loaded from: classes18.dex */
public final class C37288x1 {
    /* renamed from: a */
    public static final void m111477a(@NotNull InterfaceC77835d signalProvider, @NotNull String moduleName, @NotNull UpdateSignalPayload payload) {
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(payload, "payload");
        signalProvider.publish(new C37284w0(moduleName, payload));
    }
}
