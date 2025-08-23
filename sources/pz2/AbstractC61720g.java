package pz2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74589u;
import yz2.EnumC86408b;
import yz2.SystemEvent;

/* compiled from: ExperimentProviderProxy.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001B\u001f\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0013\u0010\u0010J\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\u0014\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0005H$¢\u0006\u0004\b\u0016\u0010\u0012J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\fH$¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lpz2/g;", "", "Ltz2/u;", "telemetryProvider", "", "", "whitelistedExperimentIds", "<init>", "(Ltz2/u;Ljava/util/List;)V", "id", "", "logExperiment", "Lpz2/d;", "resolveProxy", "(Ljava/lang/String;Z)Lpz2/d;", "resolveExperimentCompose", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)Lpz2/d;", "resolveExperiment", "(Ljava/lang/String;)Lpz2/d;", "resolveExperimentAndLogCompose", "resolveExperimentAndLog", "experimentId", "resolve", "experiment", "", "log", "(Lpz2/d;)V", "Ltz2/u;", "getTelemetryProvider", "()Ltz2/u;", "Ljava/util/List;", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pz2.g */
/* loaded from: classes2.dex */
public abstract class AbstractC61720g {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC74589u telemetryProvider;

    @NotNull
    private final List<String> whitelistedExperimentIds;

    public AbstractC61720g(@NotNull InterfaceC74589u telemetryProvider, @NotNull List<String> whitelistedExperimentIds) {
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(whitelistedExperimentIds, "whitelistedExperimentIds");
        this.telemetryProvider = telemetryProvider;
        this.whitelistedExperimentIds = whitelistedExperimentIds;
    }

    private final InterfaceC61717d resolveProxy(String id4, boolean logExperiment) {
        if (this.whitelistedExperimentIds.contains(id4)) {
            InterfaceC61717d interfaceC61717dResolve = resolve(id4);
            if (logExperiment) {
                log(interfaceC61717dResolve);
            }
            return interfaceC61717dResolve;
        }
        InterfaceC74589u.a.m234666c(this.telemetryProvider, new SystemEvent("ExperimentProvider", EnumC86408b.f356602g), C41076s.m123584f(new Pair("Validation Failure", "Your experiment is not whitelisted. @See " + Reflection.m123839c(InterfaceC61718e.class))), null, null, 12, null);
        return new C61715b(id4);
    }

    public static /* synthetic */ InterfaceC61717d resolveProxy$default(AbstractC61720g abstractC61720g, String str, boolean z14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resolveProxy");
        }
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        return abstractC61720g.resolveProxy(str, z14);
    }

    @NotNull
    public final InterfaceC74589u getTelemetryProvider() {
        return this.telemetryProvider;
    }

    public abstract void log(@NotNull InterfaceC61717d experiment);

    @NotNull
    public abstract InterfaceC61717d resolve(@NotNull String experimentId);

    @NotNull
    public final InterfaceC61717d resolveExperiment(@NotNull String id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        return resolveProxy$default(this, id4, false, 2, null);
    }

    @NotNull
    public final InterfaceC61717d resolveExperimentAndLog(@NotNull String id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        return resolveProxy(id4, true);
    }

    @NotNull
    public final InterfaceC61717d resolveExperimentAndLogCompose(@NotNull String id4, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(id4, "id");
        interfaceC3048a.mo12271u(512182365);
        if (C3049b.m12463J()) {
            C3049b.m12472S(512182365, i14, -1, "com.eg.shareduicore.experimentation.ExperimentProviderProxy.resolveExperimentAndLogCompose (ExperimentProviderProxy.kt:39)");
        }
        InterfaceC61717d interfaceC61717dResolveProxy = resolveProxy(id4, true);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC61717dResolveProxy;
    }

    @NotNull
    public final InterfaceC61717d resolveExperimentCompose(@NotNull String id4, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(id4, "id");
        interfaceC3048a.mo12271u(1807894474);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1807894474, i14, -1, "com.eg.shareduicore.experimentation.ExperimentProviderProxy.resolveExperimentCompose (ExperimentProviderProxy.kt:26)");
        }
        InterfaceC61717d interfaceC61717dResolveProxy$default = resolveProxy$default(this, id4, false, 2, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC61717dResolveProxy$default;
    }
}
