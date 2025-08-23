package yk2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsPlacard;
import p415lq.FlightsPlacardFields;
import p452nq.FlightsSplitTicketBannerLoadedQuery;

/* compiled from: PackageSplitTicketCardDataExt.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\b\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, m122960d2 = {"Lyk2/b;", "", "<init>", "()V", "Lnq/c$c;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lnq/c$c;)Ljava/lang/String;", "b", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yk2.b */
/* loaded from: classes2.dex */
public final class C85689b {

    /* renamed from: a */
    @NotNull
    public static final C85689b f353482a = new C85689b();

    @NotNull
    /* renamed from: a */
    public final String m269143a(@NotNull FlightsSplitTicketBannerLoadedQuery.FlightsDetail flightsDetail) {
        FlightsPlacard flightsPlacard;
        FlightsPlacardFields flightsPlacardFields;
        Intrinsics.checkNotNullParameter(flightsDetail, "<this>");
        FlightsSplitTicketBannerLoadedQuery.SeparateTicketBanner separateTicketBanner = flightsDetail.getSeparateTicketBanner();
        String heading = (separateTicketBanner == null || (flightsPlacard = separateTicketBanner.getFlightsPlacard()) == null || (flightsPlacardFields = flightsPlacard.getFlightsPlacardFields()) == null) ? null : flightsPlacardFields.getHeading();
        return heading == null ? "" : heading;
    }

    @NotNull
    /* renamed from: b */
    public final String m269144b(@NotNull FlightsSplitTicketBannerLoadedQuery.FlightsDetail flightsDetail) {
        FlightsPlacard flightsPlacard;
        FlightsPlacardFields flightsPlacardFields;
        Intrinsics.checkNotNullParameter(flightsDetail, "<this>");
        FlightsSplitTicketBannerLoadedQuery.SeparateTicketBanner separateTicketBanner = flightsDetail.getSeparateTicketBanner();
        String message = (separateTicketBanner == null || (flightsPlacard = separateTicketBanner.getFlightsPlacard()) == null || (flightsPlacardFields = flightsPlacard.getFlightsPlacardFields()) == null) ? null : flightsPlacardFields.getMessage();
        return message == null ? "" : message;
    }
}
