package qt2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import k50.TripsUIEGClickstreamEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xn0.ErrorMessagePresented;
import xn0.Event;

/* compiled from: ErrorMessagePresentedAnalyticsUtil.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lk50/g;", "Lxn0/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lk50/g;)Lxn0/a;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qt2.a */
/* loaded from: classes2.dex */
public final class C63076a {
    @NotNull
    /* renamed from: a */
    public static final ErrorMessagePresented m196319a(@NotNull TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent) {
        Intrinsics.checkNotNullParameter(tripsUIEGClickstreamEvent, "<this>");
        return new ErrorMessagePresented(new Event(tripsUIEGClickstreamEvent.getEventType(), tripsUIEGClickstreamEvent.getEventCategory(), tripsUIEGClickstreamEvent.getEventName(), tripsUIEGClickstreamEvent.getEventVersion(), tripsUIEGClickstreamEvent.getActionLocation(), tripsUIEGClickstreamEvent.getActionReason(), null, null, 192, null));
    }
}
