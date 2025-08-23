package l32;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import j93.EGDSTeamFlexGridAttributes;
import j93.EnumC36307d;
import java.util.ArrayList;
import java.util.List;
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

/* compiled from: FlexGridExtensions.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00000\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u0011\u0010\u000b\u001a\u00020\n*\u00020\t¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\u0010\u001a\u0004\u0018\u00010\u000f*\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0015\u0010\u0012\u001a\u00020\r*\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0014\u001a\u00020\r*\u00020\tH\u0007¢\u0006\u0004\b\u0014\u0010\u0013\u001a\u0011\u0010\u0015\u001a\u00020\r*\u00020\t¢\u0006\u0004\b\u0015\u0010\u0013\u001a\u0013\u0010\u0016\u001a\u00020\r*\u00020\tH\u0007¢\u0006\u0004\b\u0016\u0010\u0013\u001a\u0013\u0010\u0017\u001a\u00020\r*\u00020\tH\u0007¢\u0006\u0004\b\u0017\u0010\u0013\u001a\u001d\u0010\u001a\u001a\u0004\u0018\u00010\u0019*\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"", "Lap/a$f;", "", "cheapestListingPrice", "Lkotlin/Pair;", "", "Lj93/a;", "i", "(Ljava/util/List;Ljava/lang/String;)Lkotlin/Pair;", "Lcp/a;", "Lj93/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcp/a;)Lj93/d;", "", "selected", "Lkc3/b;", "h", "(Lcp/a;Z)Lkc3/b;", "b", "(Lcp/a;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Ll32/a;", "g", "(Lcp/a;I)Ll32/a;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l32.b */
/* loaded from: classes19.dex */
public final class C42939b {

    /* compiled from: FlexGridExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l32.b$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f171169a;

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
                iArr[l41.f194799h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[l41.f194801j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[l41.f194804m.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[l41.f194802k.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[l41.f194805n.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f171169a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final EnumC36307d m135449a(@NotNull FlightsFlexSearchResultCell flightsFlexSearchResultCell) {
        Intrinsics.checkNotNullParameter(flightsFlexSearchResultCell, "<this>");
        return m135450b(flightsFlexSearchResultCell) ? EnumC36307d.f139352h : m135453e(flightsFlexSearchResultCell) ? EnumC36307d.f139350f : m135452d(flightsFlexSearchResultCell) ? EnumC36307d.f139351g : EnumC36307d.f139349e;
    }

    /* renamed from: b */
    public static final boolean m135450b(FlightsFlexSearchResultCell flightsFlexSearchResultCell) {
        return flightsFlexSearchResultCell != null && m135451c(flightsFlexSearchResultCell);
    }

    /* renamed from: c */
    public static final boolean m135451c(@NotNull FlightsFlexSearchResultCell flightsFlexSearchResultCell) {
        Intrinsics.checkNotNullParameter(flightsFlexSearchResultCell, "<this>");
        int i14 = a.f171169a[flightsFlexSearchResultCell.getTheme().ordinal()];
        return i14 == 1 || i14 == 2;
    }

    /* renamed from: d */
    public static final boolean m135452d(@NotNull FlightsFlexSearchResultCell flightsFlexSearchResultCell) {
        Intrinsics.checkNotNullParameter(flightsFlexSearchResultCell, "<this>");
        return a.f171169a[flightsFlexSearchResultCell.getTheme().ordinal()] == 3;
    }

    /* renamed from: e */
    public static final boolean m135453e(@NotNull FlightsFlexSearchResultCell flightsFlexSearchResultCell) {
        Intrinsics.checkNotNullParameter(flightsFlexSearchResultCell, "<this>");
        int i14 = a.f171169a[flightsFlexSearchResultCell.getTheme().ordinal()];
        return i14 == 4 || i14 == 5;
    }

    /* renamed from: f */
    public static final boolean m135454f(@NotNull FlightsFlexSearchResultCell flightsFlexSearchResultCell) {
        Intrinsics.checkNotNullParameter(flightsFlexSearchResultCell, "<this>");
        int i14 = a.f171169a[flightsFlexSearchResultCell.getTheme().ordinal()];
        return i14 == 2 || i14 == 5 || i14 == 6 || i14 == 7;
    }

    /* renamed from: g */
    public static final Date m135455g(@NotNull FlightsFlexSearchResultCell flightsFlexSearchResultCell, int i14) {
        FlightsNextJourneyCriteria flightsNextJourneyCriteria;
        List<FlightsNextJourneyCriteria.JourneyCriterium> listM59338a;
        FlightsNextJourneyCriteria.JourneyCriterium journeyCriterium;
        FlightsNextJourneyCriteria.DepartureDate departureDate;
        Intrinsics.checkNotNullParameter(flightsFlexSearchResultCell, "<this>");
        FlightsFlexSearchResultCell.NextSearchCriteria nextSearchCriteria = flightsFlexSearchResultCell.getNextSearchCriteria();
        if (nextSearchCriteria == null || (flightsNextJourneyCriteria = nextSearchCriteria.getFlightsNextJourneyCriteria()) == null || (listM59338a = flightsNextJourneyCriteria.m59338a()) == null || (journeyCriterium = (FlightsNextJourneyCriteria.JourneyCriterium) CollectionsKt.m123365x0(listM59338a, i14)) == null || (departureDate = journeyCriterium.getDepartureDate()) == null) {
            return null;
        }
        return new Date(departureDate.getDay(), departureDate.getMonth(), departureDate.getYear());
    }

    /* renamed from: h */
    public static final EnumC40110b m135456h(@NotNull FlightsFlexSearchResultCell flightsFlexSearchResultCell, boolean z14) {
        Intrinsics.checkNotNullParameter(flightsFlexSearchResultCell, "<this>");
        if (m135450b(flightsFlexSearchResultCell)) {
            return EnumC40110b.f156052e;
        }
        if (z14 || !m135453e(flightsFlexSearchResultCell)) {
            return null;
        }
        return EnumC40110b.f156051d;
    }

    @NotNull
    /* renamed from: i */
    public static final Pair<Integer, List<EGDSTeamFlexGridAttributes>> m135457i(@NotNull List<FlightsFlexibleDiscoverySearchQuery.Result> list, String str) {
        EnumC40110b enumC40110bM135456h;
        EnumC36307d enumC36307dM135449a;
        EGDSTeamFlexGridAttributes eGDSTeamFlexGridAttributes;
        FlightsFlexSearchResultCell.Accessibility accessibility;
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
            if (flightsFlexSearchResultCell == null || !m135454f(flightsFlexSearchResultCell)) {
                FlightsFlexSearchResultCell flightsFlexSearchResultCell2 = result.getFlightsFlexSearchResultCell();
                if (flightsFlexSearchResultCell2 == null || (enumC40110bM135456h = m135456h(flightsFlexSearchResultCell2, false)) == null) {
                    enumC40110bM135456h = EnumC40110b.f156051d;
                }
                EnumC40110b enumC40110b = enumC40110bM135456h;
                FlightsFlexSearchResultCell flightsFlexSearchResultCell3 = result.getFlightsFlexSearchResultCell();
                String highlightDescription = null;
                String valueText = flightsFlexSearchResultCell3 != null ? flightsFlexSearchResultCell3.getValueText() : null;
                FlightsFlexSearchResultCell flightsFlexSearchResultCell4 = result.getFlightsFlexSearchResultCell();
                String labelText = flightsFlexSearchResultCell4 != null ? flightsFlexSearchResultCell4.getLabelText() : null;
                String str2 = labelText == null ? "" : labelText;
                FlightsFlexSearchResultCell flightsFlexSearchResultCell5 = result.getFlightsFlexSearchResultCell();
                if (flightsFlexSearchResultCell5 != null && (accessibility = flightsFlexSearchResultCell5.getAccessibility()) != null) {
                    highlightDescription = accessibility.getHighlightDescription();
                }
                String str3 = highlightDescription == null ? "" : highlightDescription;
                FlightsFlexSearchResultCell flightsFlexSearchResultCell6 = result.getFlightsFlexSearchResultCell();
                if (flightsFlexSearchResultCell6 == null || (enumC36307dM135449a = m135449a(flightsFlexSearchResultCell6)) == null) {
                    enumC36307dM135449a = EnumC36307d.f139349e;
                }
                eGDSTeamFlexGridAttributes = new EGDSTeamFlexGridAttributes(enumC40110b, valueText, str2, str3, enumC36307dM135449a);
            } else {
                EnumC40110b enumC40110bM135456h2 = m135456h(result.getFlightsFlexSearchResultCell(), true);
                if (enumC40110bM135456h2 == null) {
                    enumC40110bM135456h2 = EnumC40110b.f156051d;
                }
                EnumC40110b enumC40110b2 = enumC40110bM135456h2;
                String valueText2 = str == null ? result.getFlightsFlexSearchResultCell().getValueText() : str;
                String labelText2 = result.getFlightsFlexSearchResultCell().getLabelText();
                String str4 = labelText2 == null ? "" : labelText2;
                String highlightDescription2 = result.getFlightsFlexSearchResultCell().getAccessibility().getHighlightDescription();
                eGDSTeamFlexGridAttributes = new EGDSTeamFlexGridAttributes(enumC40110b2, valueText2, str4, highlightDescription2 == null ? "" : highlightDescription2, EnumC36307d.f139348d);
                i14 = i15;
            }
            arrayList.add(eGDSTeamFlexGridAttributes);
            i15 = i16;
        }
        return new Pair<>(Integer.valueOf(i14), arrayList);
    }
}
