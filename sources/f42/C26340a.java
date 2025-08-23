package f42;

import as.EGDSLocalizedTextFragment;
import as.FlightsSeatAncillaryLegendDetailsFooterFragment;
import as.FlightsSeatConfirmedDetailsFragment;
import c42.AbstractC7502b;
import c42.AbstractC7505e;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j93.EGDSTeamPillAttributes;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import ke.HttpURI;
import ke.Mark;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import ma.AbstractC46506w0;
import md0.AncillaryJourneySelectionsInput;
import md0.TravellerAncillarySelectionInput;
import md0.ny0;
import mp.FlightsEGDSBasicPill;
import mp.FlightsPillFragment;
import org.jetbrains.annotations.NotNull;
import p582rp.FlightsTravelerTabsFragment;
import w22.SeatConfirmedDetails;
import y22.C84728h;
import y22.SeatLegendBottomSheetModel;
import zc3.AbstractC87105b;

/* compiled from: FlightsSeatMapDataExtension.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a/\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0003*\b\u0012\u0004\u0012\u00020\f0\u0003¢\u0006\u0004\b\u000e\u0010\u000b\u001a'\u0010\u0014\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00032\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0017\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001bH\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001d\u0010!\u001a\u0004\u0018\u00010 *\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u0001H\u0000¢\u0006\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Lrp/j0;", "", "currentSelectedSeat", "", "Lf42/u0;", "seatSelectionDetails", "Lvd3/f;", "d", "(Lrp/j0;Ljava/lang/Integer;Ljava/util/List;)Ljava/util/List;", "Lw22/i1;", "g", "(Ljava/util/List;)Ljava/util/List;", "Lmp/y5;", "Lj93/c;", "e", "", "", "replacer", "Las/f;", "template", "b", "([Ljava/lang/String;Las/f;)Ljava/lang/String;", "Lf42/t0;", "state", "Lmd0/yk;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf42/t0;)Ljava/util/List;", "Lc42/e$b;", "dataModel", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lc42/e$b;)Lf42/t0;", "selectedJourneyIndex", "Ly22/r;", PhoneLaunchActivity.TAG, "(Lc42/e$b;I)Ly22/r;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: f42.a */
/* loaded from: classes19.dex */
public final class C26340a {
    @NotNull
    /* renamed from: a */
    public static final List<AncillaryJourneySelectionsInput> m78272a(@NotNull SeatMapSelectionState state) {
        List listM123527n;
        Intrinsics.checkNotNullParameter(state, "state");
        ArrayList arrayList = new ArrayList();
        List<RouteLevelState> listM78377b = state.m78377b();
        if (listM78377b != null) {
            int i14 = 0;
            for (Object obj : listM78377b) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                RouteLevelState routeLevelState = (RouteLevelState) obj;
                ArrayList arrayList2 = new ArrayList();
                arrayList.add(new AncillaryJourneySelectionsInput(i14, AbstractC46506w0.INSTANCE.m146518b(routeLevelState.getIsCabinSuccess() ? ny0.f196697h : ny0.f196696g), arrayList2));
                for (SeatSelectionDetails seatSelectionDetails : routeLevelState.m78280b()) {
                    String ancillaryToken = seatSelectionDetails.getAncillaryToken();
                    if (ancillaryToken == null || (listM123527n = C41062e.m123518e(ancillaryToken)) == null) {
                        listM123527n = C41063f.m123527n();
                    }
                    arrayList2.add(new TravellerAncillarySelectionInput(listM123527n, seatSelectionDetails.getTravelerIndex()));
                }
                int totalTravelerCount = routeLevelState.getTotalTravelerCount();
                for (int i16 = 0; i16 < totalTravelerCount; i16++) {
                    List<SeatSelectionDetails> listM78280b = routeLevelState.m78280b();
                    if ((listM78280b instanceof Collection) && listM78280b.isEmpty()) {
                        arrayList2.add(new TravellerAncillarySelectionInput(C41063f.m123527n(), i16 + 1));
                    } else {
                        Iterator<T> it = listM78280b.iterator();
                        while (it.hasNext()) {
                            if (((SeatSelectionDetails) it.next()).getTravelerIndex() == i16 + 1) {
                                break;
                            }
                        }
                        arrayList2.add(new TravellerAncillarySelectionInput(C41063f.m123527n(), i16 + 1));
                    }
                }
                i14 = i15;
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: b */
    public static final String m78273b(@NotNull String[] replacer, EGDSLocalizedTextFragment eGDSLocalizedTextFragment) {
        Intrinsics.checkNotNullParameter(replacer, "replacer");
        if (eGDSLocalizedTextFragment != null) {
            String text = eGDSLocalizedTextFragment.getText();
            int i14 = 0;
            String strM130407J = text;
            for (Object obj : eGDSLocalizedTextFragment.m24406c()) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                EGDSLocalizedTextFragment.Model model = (EGDSLocalizedTextFragment.Model) obj;
                String str = (String) ArraysKt___ArraysKt.m123255f0(replacer, i14);
                strM130407J = C41405k.m130407J(strM130407J, model.getSource(), str == null ? "" : str, false, 4, null);
                i14 = i15;
            }
            if (strM130407J != null) {
                return strM130407J;
            }
        }
        return "";
    }

    @NotNull
    /* renamed from: c */
    public static final SeatMapSelectionState m78274c(@NotNull AbstractC7505e.SeatDetailsModel dataModel) {
        List listM123527n;
        List<FlightsTravelerTabsFragment.Tab> listM206639b;
        Intrinsics.checkNotNullParameter(dataModel, "dataModel");
        int size = dataModel.m31431g().size();
        FlightsTravelerTabsFragment travelerTabs = dataModel.getTravelerTabs();
        int size2 = (travelerTabs == null || (listM206639b = travelerTabs.m206639b()) == null) ? 1 : listM206639b.size();
        List<List<FlightsSeatConfirmedDetailsFragment>> listM31433i = dataModel.m31433i();
        ArrayList arrayList = new ArrayList();
        for (int i14 = 0; i14 < size; i14++) {
            List list = (List) CollectionsKt.m123365x0(listM31433i, i14);
            if (list != null) {
                List<FlightsSeatConfirmedDetailsFragment> list2 = list;
                listM123527n = new ArrayList(C41064g.m123540y(list2, 10));
                for (FlightsSeatConfirmedDetailsFragment flightsSeatConfirmedDetailsFragment : list2) {
                    listM123527n.add(new SeatSelectionDetails(flightsSeatConfirmedDetailsFragment.getTravelerIndex(), null, flightsSeatConfirmedDetailsFragment.getName(), null, flightsSeatConfirmedDetailsFragment.getAncillaryToken(), 10, null));
                }
            } else {
                listM123527n = C41063f.m123527n();
            }
            List list3 = listM123527n;
            AbstractC7502b abstractC7502b = (AbstractC7502b) CollectionsKt.m123365x0(dataModel.m31431g(), i14);
            arrayList.add(new RouteLevelState(0, size2, null, list3, abstractC7502b != null ? abstractC7502b instanceof AbstractC7502b.SeatCellData : false));
        }
        return new SeatMapSelectionState(0, arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x010d  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<vd3.EGDSTabsText> m78275d(@org.jetbrains.annotations.NotNull p582rp.FlightsTravelerTabsFragment r18, java.lang.Integer r19, @org.jetbrains.annotations.NotNull java.util.List<f42.SeatSelectionDetails> r20) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f42.C26340a.m78275d(rp.j0, java.lang.Integer, java.util.List):java.util.List");
    }

    @NotNull
    /* renamed from: e */
    public static final List<EGDSTeamPillAttributes> m78276e(@NotNull List<FlightsPillFragment> list) {
        FlightsEGDSBasicPill.Icon icon;
        Mark mark;
        Mark.Url url;
        HttpURI httpURI;
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<FlightsPillFragment> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (FlightsPillFragment flightsPillFragment : list2) {
            FlightsEGDSBasicPill flightsEGDSBasicPill = flightsPillFragment.getPill().getFlightsEGDSBasicPill();
            String accessibility = null;
            String primary = flightsEGDSBasicPill != null ? flightsEGDSBasicPill.getPrimary() : null;
            if (primary == null) {
                primary = "";
            }
            FlightsEGDSBasicPill flightsEGDSBasicPill2 = flightsPillFragment.getPill().getFlightsEGDSBasicPill();
            String value = (flightsEGDSBasicPill2 == null || (icon = flightsEGDSBasicPill2.getIcon()) == null || (mark = icon.getMark()) == null || (url = mark.getUrl()) == null || (httpURI = url.getHttpURI()) == null) ? null : httpURI.getValue();
            String str = value != null ? value : "";
            AbstractC87105b.b bVar = AbstractC87105b.b.f360155b;
            FlightsEGDSBasicPill flightsEGDSBasicPill3 = flightsPillFragment.getPill().getFlightsEGDSBasicPill();
            if (flightsEGDSBasicPill3 != null) {
                accessibility = flightsEGDSBasicPill3.getAccessibility();
            }
            arrayList.add(new EGDSTeamPillAttributes(primary, str, bVar, false, accessibility, null, null, 104, null));
        }
        return arrayList;
    }

    /* renamed from: f */
    public static final SeatLegendBottomSheetModel m78277f(@NotNull AbstractC7505e.SeatDetailsModel seatDetailsModel, int i14) {
        Intrinsics.checkNotNullParameter(seatDetailsModel, "<this>");
        FlightsSeatAncillaryLegendDetailsFooterFragment flightsSeatAncillaryLegendDetailsFooterFragment = (FlightsSeatAncillaryLegendDetailsFooterFragment) CollectionsKt.m123365x0(seatDetailsModel.m31428d(), i14);
        if (flightsSeatAncillaryLegendDetailsFooterFragment == null) {
            return null;
        }
        return new SeatLegendBottomSheetModel(flightsSeatAncillaryLegendDetailsFooterFragment.getTitle(), C84728h.m266729a(flightsSeatAncillaryLegendDetailsFooterFragment), flightsSeatAncillaryLegendDetailsFooterFragment.getClose().getFlightsActionButtonFragment().getClientAction());
    }

    @NotNull
    /* renamed from: g */
    public static final List<SeatConfirmedDetails> m78278g(@NotNull List<SeatSelectionDetails> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<SeatSelectionDetails> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (SeatSelectionDetails seatSelectionDetails : list2) {
            arrayList.add(new SeatConfirmedDetails(seatSelectionDetails.getTravelerIndex(), seatSelectionDetails.getName(), seatSelectionDetails.getAncillaryToken(), seatSelectionDetails.getTravelerIndexString(), seatSelectionDetails.getId()));
        }
        return arrayList;
    }
}
