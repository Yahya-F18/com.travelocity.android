package z42;

import al0.AccessibilityInformationSelected;
import al0.EnumC1286d;
import al0.Event;
import al0.Experience;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightExperienceActionLinkFragment;
import p714wr.FlightResourceLinkActionFragment;
import tz2.InterfaceC74591w;
import zk0.AccessibilityInformationPresented;
import zk0.EnumC87946d;

/* compiled from: FlightsTravelerAssistanceTrackingHelper.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a+\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a+\u0010\n\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\t0\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\n\u0010\b¨\u0006\u000b"}, m122960d2 = {"", "Lwr/f3$a;", "Ltz2/w;", "trackingProvider", "", "tripType", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Ltz2/w;Ljava/lang/String;)V", "Lwr/r2$b;", "b", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: z42.t0 */
/* loaded from: classes19.dex */
public final class C86830t0 {
    /* renamed from: a */
    public static final void m272563a(@NotNull List<FlightResourceLinkActionFragment.EgcsAnalytic> list, @NotNull InterfaceC74591w trackingProvider, String str) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(trackingProvider, "trackingProvider");
        for (FlightResourceLinkActionFragment.EgcsAnalytic egcsAnalytic : list) {
            trackingProvider.getTracking().track(new AccessibilityInformationSelected(new Event(egcsAnalytic.getFlightsClickStreamAnalytics().getEvent().getEGClickstreamEvent().getEventType(), egcsAnalytic.getFlightsClickStreamAnalytics().getEvent().getEGClickstreamEvent().getEventCategory(), egcsAnalytic.getFlightsClickStreamAnalytics().getEvent().getEGClickstreamEvent().getEventName(), egcsAnalytic.getFlightsClickStreamAnalytics().getEvent().getEGClickstreamEvent().getEventVersion(), null, 16, null), new Experience("Product Details Flight " + str, "Product Details", EnumC1286d.f6546e)), egcsAnalytic.getFlightsClickStreamAnalytics().getPayload());
        }
    }

    /* renamed from: b */
    public static final void m272564b(@NotNull List<FlightExperienceActionLinkFragment.EgcsOnClickAnalytic> list, @NotNull InterfaceC74591w trackingProvider, String str) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(trackingProvider, "trackingProvider");
        for (FlightExperienceActionLinkFragment.EgcsOnClickAnalytic egcsOnClickAnalytic : list) {
            trackingProvider.getTracking().track(new AccessibilityInformationPresented(new zk0.Event(egcsOnClickAnalytic.getFlightsClickStreamAnalytics().getEvent().getEGClickstreamEvent().getEventType(), egcsOnClickAnalytic.getFlightsClickStreamAnalytics().getEvent().getEGClickstreamEvent().getEventCategory(), egcsOnClickAnalytic.getFlightsClickStreamAnalytics().getEvent().getEGClickstreamEvent().getEventName(), egcsOnClickAnalytic.getFlightsClickStreamAnalytics().getEvent().getEGClickstreamEvent().getEventVersion(), null, 16, null), new zk0.Experience("Product Details Flight " + str, "Product Details", EnumC87946d.f363998e)), egcsOnClickAnalytic.getFlightsClickStreamAnalytics().getPayload());
        }
    }
}
