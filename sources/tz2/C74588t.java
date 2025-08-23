package tz2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import tz2.AbstractC74587s;
import tz2.InterfaceC74589u;
import yz2.EnumC86408b;
import yz2.SystemEvent;

/* compiled from: TelemetryComponentState.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Ltz2/u;", "Ltz2/s;", "state", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltz2/u;Ltz2/s;)V", "shared-ui-core_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tz2.t */
/* loaded from: classes2.dex */
public final class C74588t {
    /* renamed from: a */
    public static final void m234663a(@NotNull InterfaceC74589u interfaceC74589u, @NotNull AbstractC74587s state) {
        String stateName;
        Intrinsics.checkNotNullParameter(interfaceC74589u, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        String extraMessage = state.getExtraMessage();
        if (extraMessage == null || StringsKt.m130339n0(extraMessage)) {
            stateName = state.getStateName();
        } else {
            stateName = state.getStateName() + ": " + state.getExtraMessage();
        }
        InterfaceC74589u.a.m234666c(interfaceC74589u, new SystemEvent(state.getComponentName(), state instanceof AbstractC74587s.Error ? EnumC86408b.f356602g : EnumC86408b.f356599d), C41077t.m123597q(C41076s.m123584f(TuplesKt.m122991a("componentState", stateName)), state.mo234659a()), null, null, 12, null);
    }
}
