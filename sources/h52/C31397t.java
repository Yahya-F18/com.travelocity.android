package h52;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsDetailsAndFaresContent;
import p714wr.FlightsDetailsAndFaresSection;
import p714wr.FlightsFaresInformation;
import p714wr.FlightsFaresScrollAnalytics;

/* compiled from: FlightsDetailsAndFaresScrollAnalytics.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"", "Lwr/z5$d;", "sections", "Lh52/z;", "scrollDirection", "Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Lh52/z;)Lke/l;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h52.t */
/* loaded from: classes19.dex */
public final class C31397t {

    /* compiled from: FlightsDetailsAndFaresScrollAnalytics.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: h52.t$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f117707a;

        static {
            int[] iArr = new int[EnumC31403z.values().length];
            try {
                iArr[EnumC31403z.f117734d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC31403z.f117735e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC31403z.f117736f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC31403z.f117737g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC31403z.f117738h.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f117707a = iArr;
        }
    }

    /* renamed from: a */
    public static final ClientSideAnalytics m93560a(@NotNull List<FlightsDetailsAndFaresContent.Section> sections, @NotNull EnumC31403z scrollDirection) {
        Object next;
        FlightsFaresScrollAnalytics.ScrollUp scrollUp;
        FlightsFaresScrollAnalytics.ScrollDown scrollDown;
        FlightsFaresScrollAnalytics.ScrollLeft scrollLeft;
        FlightsFaresScrollAnalytics.ScrollRight scrollRight;
        List<FlightsFaresScrollAnalytics.ScrollDownButtonClick> listM253975b;
        FlightsFaresScrollAnalytics.ScrollDownButtonClick scrollDownButtonClick;
        FlightsDetailsAndFaresSection flightsDetailsAndFaresSection;
        FlightsFaresInformation flightsFaresInformation;
        FlightsFaresInformation.FaresScrollAnalytics faresScrollAnalytics;
        Intrinsics.checkNotNullParameter(sections, "sections");
        Intrinsics.checkNotNullParameter(scrollDirection, "scrollDirection");
        Iterator<T> it = sections.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((FlightsDetailsAndFaresContent.Section) next).getFlightsDetailsAndFaresSection().getFlightsFaresInformation() != null) {
                break;
            }
        }
        FlightsDetailsAndFaresContent.Section section = (FlightsDetailsAndFaresContent.Section) next;
        FlightsFaresScrollAnalytics flightsFaresScrollAnalytics = (section == null || (flightsDetailsAndFaresSection = section.getFlightsDetailsAndFaresSection()) == null || (flightsFaresInformation = flightsDetailsAndFaresSection.getFlightsFaresInformation()) == null || (faresScrollAnalytics = flightsFaresInformation.getFaresScrollAnalytics()) == null) ? null : faresScrollAnalytics.getFlightsFaresScrollAnalytics();
        int i14 = a.f117707a[scrollDirection.ordinal()];
        if (i14 == 1) {
            if (flightsFaresScrollAnalytics == null || (scrollUp = flightsFaresScrollAnalytics.getScrollUp()) == null) {
                return null;
            }
            return scrollUp.getClientSideAnalytics();
        }
        if (i14 == 2) {
            if (flightsFaresScrollAnalytics == null || (scrollDown = flightsFaresScrollAnalytics.getScrollDown()) == null) {
                return null;
            }
            return scrollDown.getClientSideAnalytics();
        }
        if (i14 == 3) {
            if (flightsFaresScrollAnalytics == null || (scrollLeft = flightsFaresScrollAnalytics.getScrollLeft()) == null) {
                return null;
            }
            return scrollLeft.getClientSideAnalytics();
        }
        if (i14 == 4) {
            if (flightsFaresScrollAnalytics == null || (scrollRight = flightsFaresScrollAnalytics.getScrollRight()) == null) {
                return null;
            }
            return scrollRight.getClientSideAnalytics();
        }
        if (i14 != 5) {
            throw new NoWhenBranchMatchedException();
        }
        if (flightsFaresScrollAnalytics == null || (listM253975b = flightsFaresScrollAnalytics.m253975b()) == null || (scrollDownButtonClick = (FlightsFaresScrollAnalytics.ScrollDownButtonClick) CollectionsKt.firstOrNull(listM253975b)) == null) {
            return null;
        }
        return scrollDownButtonClick.getClientSideAnalytics();
    }
}
