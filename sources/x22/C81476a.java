package x22;

import as.EGDSTextListFragment;
import as.EGDSTextStandardListItemFragment;
import as.EGDSUnorderedListFragment;
import as.FlightsSeatAncillaryFooterFragment;
import as.FlightsSeatAncillaryJourneyFooterFragment;
import as.FlightsSeatInfoFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsBulletedList;
import ge.EgdsTextStandardListItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o22.AbstractC56850a;
import o22.C56851b;
import org.jetbrains.annotations.NotNull;
import p786yr.AndroidSeatMapDetailsLoadedQuery;
import p786yr.SeatFooterOnSelectionQuery;

/* compiled from: JourneySeatFooterDataHelper.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001d\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001d\u0010\u000b\u001a\u0004\u0018\u00010\u0007*\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Las/k4$a;", "Lge/j1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Las/k4$a;)Lge/j1;", "Lyr/b$g;", "", "legIndex", "Lo22/a$b;", "b", "(Lyr/b$g;I)Lo22/a$b;", "Lyr/d$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lyr/d$c;I)Lo22/a$b;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: x22.a */
/* loaded from: classes19.dex */
public final class C81476a {
    @NotNull
    /* renamed from: a */
    public static final EgdsBulletedList m258013a(@NotNull FlightsSeatInfoFragment.Amenities amenities) {
        EGDSUnorderedListFragment eGDSUnorderedListFragment;
        Intrinsics.checkNotNullParameter(amenities, "<this>");
        EGDSTextListFragment eGDSTextListFragment = amenities.getEGDSTextListFragment();
        List<EGDSUnorderedListFragment.ListItem> listM24289a = (eGDSTextListFragment == null || (eGDSUnorderedListFragment = eGDSTextListFragment.getEGDSUnorderedListFragment()) == null) ? null : eGDSUnorderedListFragment.m24289a();
        if (listM24289a == null) {
            listM24289a = C41063f.m123527n();
        }
        List<EGDSUnorderedListFragment.ListItem> list = listM24289a;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            EGDSTextStandardListItemFragment eGDSTextStandardListItemFragment = ((EGDSUnorderedListFragment.ListItem) it.next()).getEGDSTextListItemFragment().getEGDSTextStandardListItemFragment();
            String text = eGDSTextStandardListItemFragment != null ? eGDSTextStandardListItemFragment.getText() : null;
            if (text == null) {
                text = "";
            }
            arrayList.add(new EgdsBulletedList.ListItem("", new EgdsTextStandardListItem(text, "", null, null)));
        }
        return new EgdsBulletedList(null, null, arrayList, "");
    }

    /* renamed from: b */
    public static final AbstractC56850a.SeatAncillaryDetailsFooterData m258014b(@NotNull AndroidSeatMapDetailsLoadedQuery.Footer footer, int i14) {
        FlightsSeatAncillaryJourneyFooterFragment flightsSeatAncillaryJourneyFooterFragment;
        Intrinsics.checkNotNullParameter(footer, "<this>");
        FlightsSeatAncillaryFooterFragment.JourneyFooter journeyFooter = (FlightsSeatAncillaryFooterFragment.JourneyFooter) CollectionsKt.m123365x0(footer.getFlightsSeatAncillaryFooterFragment().m24925a(), i14);
        if (journeyFooter == null || (flightsSeatAncillaryJourneyFooterFragment = journeyFooter.getFlightsSeatAncillaryJourneyFooterFragment()) == null) {
            return null;
        }
        return C56851b.m177286c(flightsSeatAncillaryJourneyFooterFragment);
    }

    /* renamed from: c */
    public static final AbstractC56850a.SeatAncillaryDetailsFooterData m258015c(@NotNull SeatFooterOnSelectionQuery.FlightsAncillary flightsAncillary, int i14) {
        SeatFooterOnSelectionQuery.OnFlightsSeatAncillaryDetailsOnSelection onFlightsSeatAncillaryDetailsOnSelection;
        SeatFooterOnSelectionQuery.Footer footer;
        List<SeatFooterOnSelectionQuery.JourneyFooter> listM270056a;
        SeatFooterOnSelectionQuery.JourneyFooter journeyFooter;
        FlightsSeatAncillaryJourneyFooterFragment flightsSeatAncillaryJourneyFooterFragment;
        Intrinsics.checkNotNullParameter(flightsAncillary, "<this>");
        SeatFooterOnSelectionQuery.SeatAncillaryDetails seatAncillaryDetails = flightsAncillary.getSeatAncillaryDetails();
        if (seatAncillaryDetails == null || (onFlightsSeatAncillaryDetailsOnSelection = seatAncillaryDetails.getOnFlightsSeatAncillaryDetailsOnSelection()) == null || (footer = onFlightsSeatAncillaryDetailsOnSelection.getFooter()) == null || (listM270056a = footer.m270056a()) == null || (journeyFooter = (SeatFooterOnSelectionQuery.JourneyFooter) CollectionsKt.m123365x0(listM270056a, i14)) == null || (flightsSeatAncillaryJourneyFooterFragment = journeyFooter.getFlightsSeatAncillaryJourneyFooterFragment()) == null) {
            return null;
        }
        return C56851b.m177286c(flightsSeatAncillaryJourneyFooterFragment);
    }
}
