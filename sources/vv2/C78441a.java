package vv2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46494q0;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74589u;
import uz2.AbstractC76863d;
import zz2.C89027h;

/* compiled from: ReportTelemetryLogs.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a?\u0010\u000b\u001a\u00020\n\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lma/q0$a;", "D", "Luz2/d;", "result", "", "loadingStartTime", "", "componentName", "Ltz2/u;", "telemetryProvider", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Luz2/d;Ljava/lang/Long;Ljava/lang/String;Ltz2/u;)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vv2.a */
/* loaded from: classes2.dex */
public final class C78441a {
    /* renamed from: a */
    public static final <D extends InterfaceC46494q0.a> void m246313a(@NotNull AbstractC76863d<? extends D> result, Long l14, @NotNull String componentName, @NotNull InterfaceC74589u telemetryProvider) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        if (result instanceof AbstractC76863d.Loading) {
            C89027h.m279702i(telemetryProvider, componentName, C78448h.m246334a());
            return;
        }
        if (result instanceof AbstractC76863d.Error) {
            C89027h.m279698e(telemetryProvider, componentName, (AbstractC76863d.Error) result, C41077t.m123597q(C89027h.m279694a(l14), C78448h.m246334a()));
        } else {
            if (!(result instanceof AbstractC76863d.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            C89027h.m279703j(telemetryProvider, componentName, C41077t.m123597q(C41077t.m123597q(C89027h.m279694a(l14), C78448h.m246334a()), C41076s.m123584f(TuplesKt.m122991a("Cached", String.valueOf(((AbstractC76863d.Success) result).getCached())))));
        }
    }
}
