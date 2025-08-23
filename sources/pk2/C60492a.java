package pk2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsGraphicText;
import ke.HttpURI;
import ke.Mark;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsJourneyTimeAndStops;
import p415lq.UIGraphicFragment;
import re.FlightsJourneyHeadersFragment;

/* compiled from: FlightsHeaderInfoUtil.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lre/bw$d;", "Lge/c4$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lre/bw$d;)Lge/c4$a;", "Lre/bw$f;", "Llq/ya;", "b", "(Lre/bw$f;)Llq/ya;", "packages_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pk2.a */
/* loaded from: classes2.dex */
public final class C60492a {
    @NotNull
    /* renamed from: a */
    public static final EgdsGraphicText.Graphic m188970a(FlightsJourneyHeadersFragment.FlightsJourneySubheadingMark flightsJourneySubheadingMark) {
        FlightsJourneyHeadersFragment.Url url;
        return new EgdsGraphicText.Graphic("", new UIGraphicFragment("", null, null, new UIGraphicFragment.OnMark("", new Mark("", String.valueOf(flightsJourneySubheadingMark != null ? flightsJourneySubheadingMark.getDescription() : null), "", new Mark.Url("", new HttpURI(String.valueOf((flightsJourneySubheadingMark == null || (url = flightsJourneySubheadingMark.getUrl()) == null) ? null : url.getValue()), "")), flightsJourneySubheadingMark != null ? flightsJourneySubheadingMark.getSize() : null))));
    }

    @NotNull
    /* renamed from: b */
    public static final FlightsJourneyTimeAndStops m188971b(@NotNull FlightsJourneyHeadersFragment.JourneyTimeAndStopsSubheading journeyTimeAndStopsSubheading) {
        Intrinsics.checkNotNullParameter(journeyTimeAndStopsSubheading, "<this>");
        FlightsJourneyHeadersFragment.DifferentDayArrival differentDayArrival = journeyTimeAndStopsSubheading.getDifferentDayArrival();
        return new FlightsJourneyTimeAndStops(differentDayArrival != null ? new FlightsJourneyTimeAndStops.DifferentDayArrival("", differentDayArrival.getFlightsMessageAndAccessibility()) : null, new FlightsJourneyTimeAndStops.DurationAndStops("", journeyTimeAndStopsSubheading.getDurationAndStops().getFlightsMessageAndAccessibility()), new FlightsJourneyTimeAndStops.FlightTimes("", journeyTimeAndStopsSubheading.getFlightTimes().getFlightsMessageAndAccessibility()));
    }
}
