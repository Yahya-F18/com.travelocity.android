package tz2;

import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pz2.AbstractC61720g;

/* compiled from: ExperimentProvider.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Ltz2/o;", "Lpz2/g;", "Ltz2/u;", "telemetry", "", "", "whitelistedExperimentIds", "<init>", "(Ltz2/u;Ljava/util/List;)V", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tz2.o */
/* loaded from: classes2.dex */
public abstract class AbstractC74583o extends AbstractC61720g {
    public static final int $stable = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC74583o(@NotNull InterfaceC74589u telemetry, @NotNull List<String> whitelistedExperimentIds) {
        super(telemetry, whitelistedExperimentIds);
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        Intrinsics.checkNotNullParameter(whitelistedExperimentIds, "whitelistedExperimentIds");
    }
}
