package m32;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kc3.EGDSDateRangeAttributes;
import kc3.EnumC40110b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.l41;
import org.jetbrains.annotations.NotNull;
import p026ap.FlightsFlexibleDiscoverySearchQuery;
import p159cp.FlightsFlexSearchResultCell;
import p159cp.FlightsNextJourneyCriteria;

/* compiled from: FlightsFlexSearchExtensions.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00000\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\u000b\u001a\u00020\u0002*\u00020\u00012\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u001d\u0010\u000e\u001a\u0004\u0018\u00010\u0002*\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001f\u0010\u0012\u001a\u0004\u0018\u00010\u0011*\u00020\u00102\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0015\u0010\u0014\u001a\u00020\t*\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0013\u0010\u0016\u001a\u00020\t*\u00020\u0010H\u0007¢\u0006\u0004\b\u0016\u0010\u0015\u001a\u0013\u0010\u0017\u001a\u00020\t*\u00020\u0010H\u0007¢\u0006\u0004\b\u0017\u0010\u0015\u001a\u0013\u0010\u0018\u001a\u00020\t*\u00020\u0010H\u0007¢\u0006\u0004\b\u0018\u0010\u0015\u001a\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0019*\u00020\u0010¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"", "Lap/a$f;", "", "cheapestListingPrice", "Lkotlin/Pair;", "", "Lkc3/a;", "i", "(Ljava/util/List;Ljava/lang/String;)Lkotlin/Pair;", "", "selected", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lap/a$f;Z)Ljava/lang/String;", "Lcp/a$a;", "b", "(Lcp/a$a;Z)Ljava/lang/String;", "Lcp/a;", "Lkc3/b;", "g", "(Lcp/a;Z)Lkc3/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcp/a;)Z", "d", "e", PhoneLaunchActivity.TAG, "Lm32/f;", "j", "(Lcp/a;)Lm32/f;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m32.g */
/* loaded from: classes19.dex */
public final class C46141g {

    /* compiled from: FlightsFlexSearchExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m32.g$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f185256a;

        static {
            int[] iArr = new int[l41.values().length];
            try {
                iArr[l41.f194800i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[l41.f194803l.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[l41.f194801j.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[l41.f194804m.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[l41.f194802k.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[l41.f194805n.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f185256a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final String m145519a(@NotNull FlightsFlexibleDiscoverySearchQuery.Result result, boolean z14) {
        FlightsFlexSearchResultCell.Accessibility accessibility;
        Intrinsics.checkNotNullParameter(result, "<this>");
        FlightsFlexSearchResultCell flightsFlexSearchResultCell = result.getFlightsFlexSearchResultCell();
        String strM145520b = (flightsFlexSearchResultCell == null || (accessibility = flightsFlexSearchResultCell.getAccessibility()) == null) ? null : m145520b(accessibility, z14);
        return strM145520b == null ? "" : strM145520b;
    }

    /* renamed from: b */
    public static final String m145520b(@NotNull FlightsFlexSearchResultCell.Accessibility accessibility, boolean z14) {
        Intrinsics.checkNotNullParameter(accessibility, "<this>");
        return z14 ? accessibility.getSelectionDescription() : accessibility.getHighlightDescription();
    }

    /* renamed from: c */
    public static final boolean m145521c(FlightsFlexSearchResultCell flightsFlexSearchResultCell) {
        return flightsFlexSearchResultCell != null && m145522d(flightsFlexSearchResultCell);
    }

    /* renamed from: d */
    public static final boolean m145522d(@NotNull FlightsFlexSearchResultCell flightsFlexSearchResultCell) {
        Intrinsics.checkNotNullParameter(flightsFlexSearchResultCell, "<this>");
        int i14 = a.f185256a[flightsFlexSearchResultCell.getTheme().ordinal()];
        return i14 == 1 || i14 == 2;
    }

    /* renamed from: e */
    public static final boolean m145523e(@NotNull FlightsFlexSearchResultCell flightsFlexSearchResultCell) {
        Intrinsics.checkNotNullParameter(flightsFlexSearchResultCell, "<this>");
        int i14 = a.f185256a[flightsFlexSearchResultCell.getTheme().ordinal()];
        return i14 == 3 || i14 == 4;
    }

    /* renamed from: f */
    public static final boolean m145524f(@NotNull FlightsFlexSearchResultCell flightsFlexSearchResultCell) {
        Intrinsics.checkNotNullParameter(flightsFlexSearchResultCell, "<this>");
        int i14 = a.f185256a[flightsFlexSearchResultCell.getTheme().ordinal()];
        return i14 == 2 || i14 == 4 || i14 == 5 || i14 == 6;
    }

    /* renamed from: g */
    public static final EnumC40110b m145525g(@NotNull FlightsFlexSearchResultCell flightsFlexSearchResultCell, boolean z14) {
        Intrinsics.checkNotNullParameter(flightsFlexSearchResultCell, "<this>");
        if (m145521c(flightsFlexSearchResultCell)) {
            return EnumC40110b.f156052e;
        }
        if (z14 || !m145523e(flightsFlexSearchResultCell)) {
            return null;
        }
        return EnumC40110b.f156051d;
    }

    /* renamed from: h */
    public static /* synthetic */ EnumC40110b m145526h(FlightsFlexSearchResultCell flightsFlexSearchResultCell, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        return m145525g(flightsFlexSearchResultCell, z14);
    }

    @NotNull
    /* renamed from: i */
    public static final Pair<Integer, List<EGDSDateRangeAttributes>> m145527i(@NotNull List<FlightsFlexibleDiscoverySearchQuery.Result> list, String str) {
        EGDSDateRangeAttributes eGDSDateRangeAttributes;
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<FlightsFlexibleDiscoverySearchQuery.Result> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        int i14 = 0;
        int i15 = 0;
        for (Object obj : list2) {
            int i16 = i15 + 1;
            if (i15 < 0) {
                C41063f.m123537x();
            }
            FlightsFlexibleDiscoverySearchQuery.Result result = (FlightsFlexibleDiscoverySearchQuery.Result) obj;
            FlightsFlexSearchResultCell flightsFlexSearchResultCell = result.getFlightsFlexSearchResultCell();
            if (flightsFlexSearchResultCell == null || !m145524f(flightsFlexSearchResultCell)) {
                FlightsFlexSearchResultCell flightsFlexSearchResultCell2 = result.getFlightsFlexSearchResultCell();
                String valueText = flightsFlexSearchResultCell2 != null ? flightsFlexSearchResultCell2.getValueText() : null;
                FlightsFlexSearchResultCell flightsFlexSearchResultCell3 = result.getFlightsFlexSearchResultCell();
                String labelText = flightsFlexSearchResultCell3 != null ? flightsFlexSearchResultCell3.getLabelText() : null;
                String str2 = labelText != null ? labelText : "";
                FlightsFlexSearchResultCell flightsFlexSearchResultCell4 = result.getFlightsFlexSearchResultCell();
                eGDSDateRangeAttributes = new EGDSDateRangeAttributes(flightsFlexSearchResultCell4 != null ? m145526h(flightsFlexSearchResultCell4, false, 1, null) : null, valueText, str2, m145519a(result, false));
            } else {
                String valueText2 = str == null ? result.getFlightsFlexSearchResultCell().getValueText() : str;
                String labelText2 = result.getFlightsFlexSearchResultCell().getLabelText();
                eGDSDateRangeAttributes = new EGDSDateRangeAttributes(m145525g(result.getFlightsFlexSearchResultCell(), true), valueText2, labelText2 != null ? labelText2 : "", m145519a(result, true));
                i14 = i15;
            }
            arrayList.add(eGDSDateRangeAttributes);
            i15 = i16;
        }
        return new Pair<>(Integer.valueOf(i14), arrayList);
    }

    /* renamed from: j */
    public static final FlightsDepartureDate m145528j(@NotNull FlightsFlexSearchResultCell flightsFlexSearchResultCell) {
        FlightsNextJourneyCriteria flightsNextJourneyCriteria;
        List<FlightsNextJourneyCriteria.JourneyCriterium> listM59338a;
        FlightsNextJourneyCriteria.JourneyCriterium journeyCriterium;
        FlightsNextJourneyCriteria.DepartureDate departureDate;
        Intrinsics.checkNotNullParameter(flightsFlexSearchResultCell, "<this>");
        FlightsFlexSearchResultCell.NextSearchCriteria nextSearchCriteria = flightsFlexSearchResultCell.getNextSearchCriteria();
        if (nextSearchCriteria == null || (flightsNextJourneyCriteria = nextSearchCriteria.getFlightsNextJourneyCriteria()) == null || (listM59338a = flightsNextJourneyCriteria.m59338a()) == null || (journeyCriterium = (FlightsNextJourneyCriteria.JourneyCriterium) CollectionsKt.m123365x0(listM59338a, 0)) == null || (departureDate = journeyCriterium.getDepartureDate()) == null) {
            return null;
        }
        return new FlightsDepartureDate(departureDate.getDay(), departureDate.getMonth(), departureDate.getYear());
    }
}
