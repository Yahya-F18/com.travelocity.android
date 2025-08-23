package rf2;

import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Map;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s72.C68042r;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import yz2.EnumC86408b;
import yz2.SystemEvent;

/* compiled from: PropertyContentExpandoAnalytics.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001aY\u0010\r\u001a\u00020\f*\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\nH\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lkotlin/Pair;", "Lke/l;", "", "isExpanded", "Ltz2/v;", "trackingProvider", "Ltz2/u;", "telemetryProvider", "", CarsTestingTags.CHECKBOX_COMPONENT, "", "telemetryData", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/Pair;ZLtz2/v;Ltz2/u;Ljava/lang/String;Ljava/util/Map;)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rf2.a0 */
/* loaded from: classes19.dex */
public final class C65352a0 {
    /* renamed from: a */
    public static final void m204465a(@NotNull Pair<ClientSideAnalytics, ClientSideAnalytics> pair, boolean z14, @NotNull InterfaceC74590v trackingProvider, @NotNull InterfaceC74589u telemetryProvider, @NotNull String component, @NotNull Map<String, String> telemetryData) {
        Intrinsics.checkNotNullParameter(pair, "<this>");
        Intrinsics.checkNotNullParameter(trackingProvider, "trackingProvider");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(telemetryData, "telemetryData");
        ClientSideAnalytics clientSideAnalyticsM122971f = z14 ? pair.m122971f() : pair.m122970e();
        if (clientSideAnalyticsM122971f != null) {
            C68042r.m213549l(trackingProvider, clientSideAnalyticsM122971f);
            return;
        }
        telemetryProvider.log(new SystemEvent("PropertyContentExpando Analytics", EnumC86408b.f356600e), telemetryData, component + "  Expando analytics are null", (Throwable) null);
    }
}
