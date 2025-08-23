package b32;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsCarryOverFiltersCard;

/* compiled from: FlightCarryOverFilterUtils.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lwr/k4;", "Lb32/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwr/k4;)Lb32/a;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b32.i */
/* loaded from: classes19.dex */
public final class C5964i {
    @NotNull
    /* renamed from: a */
    public static final CarryOverFilterData m26711a(@NotNull FlightsCarryOverFiltersCard flightsCarryOverFiltersCard) {
        Intrinsics.checkNotNullParameter(flightsCarryOverFiltersCard, "<this>");
        String message = flightsCarryOverFiltersCard.getMessage();
        FlightsCarryOverFiltersCard.Icon icon = flightsCarryOverFiltersCard.getIcon();
        return new CarryOverFilterData(message, icon != null ? icon.getIcon() : null, flightsCarryOverFiltersCard.getActionElement().getFlightsClientActionElement().getFlightsActionLinkFragment(), flightsCarryOverFiltersCard.m254467b());
    }
}
