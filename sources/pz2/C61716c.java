package pz2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41063f;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tz2.AbstractC74583o;
import tz2.C74572d;
import tz2.InterfaceC74589u;
import yz2.EnumC86408b;
import yz2.SystemEvent;

/* compiled from: ExperimentProviderProxy.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lpz2/c;", "Ltz2/o;", "Ltz2/u;", "telemetryProvider", "", "", "whitelistedExperimentIds", "<init>", "(Ltz2/u;Ljava/util/List;)V", "experimentId", "Lpz2/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lpz2/b;", "Lpz2/d;", "experiment", "", "log", "(Lpz2/d;)V", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pz2.c */
/* loaded from: classes2.dex */
public final class C61716c extends AbstractC74583o {
    public /* synthetic */ C61716c(InterfaceC74589u interfaceC74589u, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new C74572d() : interfaceC74589u, (i14 & 2) != 0 ? C41063f.m123527n() : list);
    }

    @Override // pz2.AbstractC61720g
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C61715b resolve(@NotNull String experimentId) {
        Intrinsics.checkNotNullParameter(experimentId, "experimentId");
        return new C61715b(experimentId);
    }

    @Override // pz2.AbstractC61720g
    public void log(@NotNull InterfaceC61717d experiment) {
        Intrinsics.checkNotNullParameter(experiment, "experiment");
        InterfaceC74589u.a.m234666c(getTelemetryProvider(), new SystemEvent("ExperimentProvider", EnumC86408b.f356599d), C41076s.m123584f(new Pair("Experiment Evaluation Logger", experiment.toString())), null, null, 12, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C61716c(@NotNull InterfaceC74589u telemetryProvider, @NotNull List<String> whitelistedExperimentIds) {
        super(telemetryProvider, whitelistedExperimentIds);
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(whitelistedExperimentIds, "whitelistedExperimentIds");
    }
}
