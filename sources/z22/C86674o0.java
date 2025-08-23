package z22;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import as.FlightsAnalyticsFragment;
import as.FlightsJourneySeatContentFragment;
import as.FlightsSeatCellFragment;
import as.FlightsSeatInfoFragment;
import as.FlightsSeatMapCabinDimensionDetails;
import as.FlightsSeatMapGridDetailsFragment;
import as.FlightsSeatMapRowFragment;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import km0.Event;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import n22.MessagingCardUiModel;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsDialogFragment;
import p415lq.UIGraphicFragment;
import p415lq.UIMessagingCardFragment;
import p786yr.AndroidSeatMapDetailsLoadedQuery;
import qr1.C62963h;
import ro.AndroidFlightsAncillarySummaryLoadingQuery;
import rr1.IllustrationVO;
import w22.SeatConfirmedDetails;

/* compiled from: SeatMapData.kt */
@Metadata(m122959d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0001¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\u000b\u001a\u00020\u0007*\u00020\nH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\rH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u0011H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0017\u001a\u0004\u0018\u00010\u0011*\u0004\u0018\u00010\u00002\u0006\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u001a\u001a\u0004\u0018\u00010\u0019*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0017\u0010\u001d\u001a\u0004\u0018\u00010\u001c*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001f\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0 0 *\u00020\u001fH\u0000¢\u0006\u0004\b\"\u0010#\u001a\u001f\u0010&\u001a\b\u0012\u0004\u0012\u00020!0 2\b\u0010%\u001a\u0004\u0018\u00010$H\u0000¢\u0006\u0004\b&\u0010'\u001a\u0011\u0010*\u001a\u00020)*\u00020(¢\u0006\u0004\b*\u0010+\u001a\u0013\u0010.\u001a\u00020-*\u00020,H\u0000¢\u0006\u0004\b.\u0010/\u001a\u0013\u00102\u001a\u000201*\u000200H\u0000¢\u0006\u0004\b2\u00103\u001a\u0013\u00104\u001a\u000201*\u000200H\u0000¢\u0006\u0004\b4\u00103¨\u00065"}, m122960d2 = {"Lyr/b$m;", "", "legIdentifierKey", "Lz22/t0;", "r", "(Lyr/b$m;I)Lz22/t0;", "Lyr/b$d;", "Ln22/e;", "m", "(Lyr/b$d;Landroidx/compose/runtime/a;I)Ln22/e;", "Lro/b$h;", "l", "(Lro/b$h;Landroidx/compose/runtime/a;I)Ln22/e;", "Las/b5$a;", "Lz22/j0;", "p", "(Las/b5$a;)Lz22/j0;", "Las/g3;", "Lz22/l0;", "q", "(Las/g3;)Lz22/l0;", "", "seatKey", "e", "(Lyr/b$m;Ljava/lang/String;)Las/g3;", "Las/j1$g;", "d", "(Lyr/b$m;)Las/j1$g;", "Las/j1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lyr/b$m;)Las/j1$a;", "Lyr/b$b;", "", "Lw22/i1;", PhoneLaunchActivity.TAG, "(Lyr/b$b;)Ljava/util/List;", "Lyr/b$i;", "journeyData", "g", "(Lyr/b$i;)Ljava/util/List;", "Las/j1$d;", "Lkm0/a;", "k", "(Las/j1$d;)Lkm0/a;", "Las/o0;", "Lke/l;", "h", "(Las/o0;)Lke/l;", "Lyr/b$f;", "Llq/a5;", "i", "(Lyr/b$f;)Llq/a5;", "j", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: z22.o0 */
/* loaded from: classes19.dex */
public final class C86674o0 {
    /* renamed from: c */
    public static final FlightsJourneySeatContentFragment.CabinToastMessages m272079c(AndroidSeatMapDetailsLoadedQuery.OnFlightsJourneySeatAncillaryCabinSuccess onFlightsJourneySeatAncillaryCabinSuccess) {
        AndroidSeatMapDetailsLoadedQuery.JourneySeatContent journeySeatContent;
        if (onFlightsJourneySeatAncillaryCabinSuccess == null || (journeySeatContent = onFlightsJourneySeatAncillaryCabinSuccess.getJourneySeatContent()) == null) {
            return null;
        }
        return journeySeatContent.getFlightsJourneySeatContentFragment().getCabinToastMessages();
    }

    /* renamed from: d */
    public static final FlightsJourneySeatContentFragment.SeatSelectionMessages m272080d(AndroidSeatMapDetailsLoadedQuery.OnFlightsJourneySeatAncillaryCabinSuccess onFlightsJourneySeatAncillaryCabinSuccess) {
        AndroidSeatMapDetailsLoadedQuery.JourneySeatContent journeySeatContent;
        if (onFlightsJourneySeatAncillaryCabinSuccess == null || (journeySeatContent = onFlightsJourneySeatAncillaryCabinSuccess.getJourneySeatContent()) == null) {
            return null;
        }
        return journeySeatContent.getFlightsJourneySeatContentFragment().getSeatSelectionMessages();
    }

    /* renamed from: e */
    public static final FlightsSeatCellFragment m272081e(AndroidSeatMapDetailsLoadedQuery.OnFlightsJourneySeatAncillaryCabinSuccess onFlightsJourneySeatAncillaryCabinSuccess, @NotNull String seatKey) {
        AndroidSeatMapDetailsLoadedQuery.JourneySeatContent journeySeatContent;
        List<FlightsSeatMapRowFragment.SeatMapRowSeat> listM24427a;
        FlightsSeatMapRowFragment.SeatMapRowSeat seatMapRowSeat;
        Intrinsics.checkNotNullParameter(seatKey, "seatKey");
        List listSplit$default = StringsKt.split$default(seatKey, new String[]{TypeaheadConstants.DOT_VALUE}, false, 0, 6, null);
        String str = (String) CollectionsKt.m123365x0(listSplit$default, 0);
        int i14 = str != null ? Integer.parseInt(str) : 0;
        String str2 = (String) CollectionsKt.m123365x0(listSplit$default, 1);
        int i15 = str2 != null ? Integer.parseInt(str2) : 0;
        if (onFlightsJourneySeatAncillaryCabinSuccess == null || (journeySeatContent = onFlightsJourneySeatAncillaryCabinSuccess.getJourneySeatContent()) == null || (listM24427a = journeySeatContent.getFlightsJourneySeatContentFragment().getSeatMapGridDetails().getFlightsSeatMapGridDetailsFragment().m24327b().get(i14).getFlightsSeatMapRowFragment().m24427a()) == null || (seatMapRowSeat = (FlightsSeatMapRowFragment.SeatMapRowSeat) CollectionsKt.m123365x0(listM24427a, i15)) == null) {
            return null;
        }
        return seatMapRowSeat.getFlightsSeatCellFragment();
    }

    @NotNull
    /* renamed from: f */
    public static final List<List<SeatConfirmedDetails>> m272082f(@NotNull AndroidSeatMapDetailsLoadedQuery.Content content) {
        Intrinsics.checkNotNullParameter(content, "<this>");
        ArrayList arrayList = new ArrayList();
        List<AndroidSeatMapDetailsLoadedQuery.JourneySeatMapCabinSection> listM269983a = content.m269983a();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM269983a, 10));
        Iterator<T> it = listM269983a.iterator();
        while (it.hasNext()) {
            arrayList2.add(Boolean.valueOf(arrayList.add(m272083g((AndroidSeatMapDetailsLoadedQuery.JourneySeatMapCabinSection) it.next()))));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: g */
    public static final List<SeatConfirmedDetails> m272083g(AndroidSeatMapDetailsLoadedQuery.JourneySeatMapCabinSection journeySeatMapCabinSection) {
        AndroidSeatMapDetailsLoadedQuery.OnFlightsJourneySeatAncillaryCabinSuccess onFlightsJourneySeatAncillaryCabinSuccess;
        AndroidSeatMapDetailsLoadedQuery.JourneySeatContent journeySeatContent;
        FlightsJourneySeatContentFragment flightsJourneySeatContentFragment;
        List<FlightsJourneySeatContentFragment.SeatsConfirmedDetail> listM24543f;
        ArrayList arrayList = new ArrayList();
        if (journeySeatMapCabinSection != null && (onFlightsJourneySeatAncillaryCabinSuccess = journeySeatMapCabinSection.getOnFlightsJourneySeatAncillaryCabinSuccess()) != null && (journeySeatContent = onFlightsJourneySeatAncillaryCabinSuccess.getJourneySeatContent()) != null && (flightsJourneySeatContentFragment = journeySeatContent.getFlightsJourneySeatContentFragment()) != null && (listM24543f = flightsJourneySeatContentFragment.m24543f()) != null) {
            List<FlightsJourneySeatContentFragment.SeatsConfirmedDetail> list = listM24543f;
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
            for (FlightsJourneySeatContentFragment.SeatsConfirmedDetail seatsConfirmedDetail : list) {
                arrayList2.add(Boolean.valueOf(arrayList.add(new SeatConfirmedDetails(seatsConfirmedDetail.getFlightsSeatConfirmedDetailsFragment().getTravelerIndex(), seatsConfirmedDetail.getFlightsSeatConfirmedDetailsFragment().getName(), seatsConfirmedDetail.getFlightsSeatConfirmedDetailsFragment().getAncillaryToken(), null, null, 24, null))));
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: h */
    public static final ClientSideAnalytics m272084h(@NotNull FlightsAnalyticsFragment flightsAnalyticsFragment) {
        Intrinsics.checkNotNullParameter(flightsAnalyticsFragment, "<this>");
        return new ClientSideAnalytics(flightsAnalyticsFragment.getLinkName(), flightsAnalyticsFragment.getReferrerId(), null);
    }

    @NotNull
    /* renamed from: i */
    public static final FlightsDialogFragment m272085i(@NotNull AndroidSeatMapDetailsLoadedQuery.FlightsAncillaryDialog flightsAncillaryDialog) {
        Intrinsics.checkNotNullParameter(flightsAncillaryDialog, "<this>");
        return flightsAncillaryDialog.getSeatDetailsDialogFragment().getFlightsDialogCompleteSelectionClose().getFlightsDialogFragment();
    }

    @NotNull
    /* renamed from: j */
    public static final FlightsDialogFragment m272086j(@NotNull AndroidSeatMapDetailsLoadedQuery.FlightsAncillaryDialog flightsAncillaryDialog) {
        Intrinsics.checkNotNullParameter(flightsAncillaryDialog, "<this>");
        return flightsAncillaryDialog.getSeatDetailsDialogFragment().getFlightsContinueBookingDialog().getFlightsDialogFragment();
    }

    @NotNull
    /* renamed from: k */
    public static final Event m272087k(@NotNull FlightsJourneySeatContentFragment.EgcsDisplayAnalytic egcsDisplayAnalytic) {
        Intrinsics.checkNotNullParameter(egcsDisplayAnalytic, "<this>");
        return new Event(egcsDisplayAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165598i(), egcsDisplayAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165597h(), egcsDisplayAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165599j(), null, 8, null);
    }

    @NotNull
    /* renamed from: l */
    public static final MessagingCardUiModel m272088l(@NotNull AndroidFlightsAncillarySummaryLoadingQuery.ErrorMessage1 errorMessage1, InterfaceC3048a interfaceC3048a, int i14) {
        String strE0;
        Integer numM195972m;
        UIGraphicFragment uIGraphicFragment;
        Intrinsics.checkNotNullParameter(errorMessage1, "<this>");
        interfaceC3048a.mo12271u(1875197836);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1875197836, i14, -1, "com.eg.shareduicomponents.flights.ancillary.seats.seatmap.toMessagingCard (SeatMapData.kt:62)");
        }
        UIMessagingCardFragment uIMessagingCardFragment = errorMessage1.getSeatDetailsErrorFragment().getMessagingCard().getUIMessagingCardFragment();
        String primary = uIMessagingCardFragment.getPrimary();
        List<String> listM141081c = uIMessagingCardFragment.m141081c();
        IllustrationVO illustrationVO = null;
        if (listM141081c == null) {
            strE0 = null;
        } else {
            List<String> list = listM141081c;
            interfaceC3048a.mo12271u(1128351875);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: z22.m0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C86674o0.m272090n((String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            strE0 = CollectionsKt.m123302E0(list, null, null, null, 0, null, (Function1) objMo12199O, 31, null);
        }
        if (strE0 == null) {
            strE0 = "";
        }
        UIMessagingCardFragment.Graphic graphic = uIMessagingCardFragment.getGraphic();
        UIGraphicFragment.OnIllustration onIllustration = (graphic == null || (uIGraphicFragment = graphic.getUIGraphicFragment()) == null) ? null : uIGraphicFragment.getOnIllustration();
        interfaceC3048a.mo12271u(253222819);
        if (onIllustration != null && (numM195972m = C62963h.m195972m(onIllustration.getId(), null, interfaceC3048a, 0, 1)) != null) {
            illustrationVO = new IllustrationVO(numM195972m.intValue(), onIllustration.getDescription(), null, 4, null);
        }
        interfaceC3048a.mo12262r();
        MessagingCardUiModel messagingCardUiModel = new MessagingCardUiModel(primary, strE0, illustrationVO);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return messagingCardUiModel;
    }

    @NotNull
    /* renamed from: m */
    public static final MessagingCardUiModel m272089m(@NotNull AndroidSeatMapDetailsLoadedQuery.ErrorMessage errorMessage, InterfaceC3048a interfaceC3048a, int i14) {
        String strE0;
        Integer numM195972m;
        UIGraphicFragment uIGraphicFragment;
        Intrinsics.checkNotNullParameter(errorMessage, "<this>");
        interfaceC3048a.mo12271u(317993941);
        if (C3049b.m12463J()) {
            C3049b.m12472S(317993941, i14, -1, "com.eg.shareduicomponents.flights.ancillary.seats.seatmap.toMessagingCard (SeatMapData.kt:45)");
        }
        UIMessagingCardFragment uIMessagingCardFragment = errorMessage.getSeatDetailsErrorFragment().getMessagingCard().getUIMessagingCardFragment();
        String primary = uIMessagingCardFragment.getPrimary();
        List<String> listM141081c = uIMessagingCardFragment.m141081c();
        IllustrationVO illustrationVO = null;
        if (listM141081c == null) {
            strE0 = null;
        } else {
            List<String> list = listM141081c;
            interfaceC3048a.mo12271u(1128330723);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: z22.n0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C86674o0.m272091o((String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            strE0 = CollectionsKt.m123302E0(list, null, null, null, 0, null, (Function1) objMo12199O, 31, null);
        }
        if (strE0 == null) {
            strE0 = "";
        }
        UIMessagingCardFragment.Graphic graphic = uIMessagingCardFragment.getGraphic();
        UIGraphicFragment.OnIllustration onIllustration = (graphic == null || (uIGraphicFragment = graphic.getUIGraphicFragment()) == null) ? null : uIGraphicFragment.getOnIllustration();
        interfaceC3048a.mo12271u(253201667);
        if (onIllustration != null && (numM195972m = C62963h.m195972m(onIllustration.getId(), null, interfaceC3048a, 0, 1)) != null) {
            illustrationVO = new IllustrationVO(numM195972m.intValue(), onIllustration.getDescription(), null, 4, null);
        }
        interfaceC3048a.mo12262r();
        MessagingCardUiModel messagingCardUiModel = new MessagingCardUiModel(primary, strE0, illustrationVO);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return messagingCardUiModel;
    }

    /* renamed from: n */
    public static final CharSequence m272090n(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    /* renamed from: o */
    public static final CharSequence m272091o(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    @NotNull
    /* renamed from: p */
    public static final SeatMapCabinDetails m272092p(@NotNull FlightsSeatMapGridDetailsFragment.CabinDimensionDetails cabinDimensionDetails) {
        Intrinsics.checkNotNullParameter(cabinDimensionDetails, "<this>");
        FlightsSeatMapCabinDimensionDetails flightsSeatMapCabinDimensionDetails = cabinDimensionDetails.getFlightsSeatMapCabinDimensionDetails();
        FlightsSeatMapCabinDimensionDetails.WingDetails wingDetails = flightsSeatMapCabinDimensionDetails.getWingDetails();
        SeatMapCabinWingDetails seatMapCabinWingDetails = wingDetails != null ? new SeatMapCabinWingDetails(wingDetails.getFlightsSeatMapCabinWingDetails().getStartRow(), wingDetails.getFlightsSeatMapCabinWingDetails().getEndRow()) : null;
        int aislesCount = flightsSeatMapCabinDimensionDetails.getAislesCount();
        return new SeatMapCabinDetails(seatMapCabinWingDetails, flightsSeatMapCabinDimensionDetails.getRowsCount(), flightsSeatMapCabinDimensionDetails.getColumnsCount(), flightsSeatMapCabinDimensionDetails.getExitsCount(), aislesCount);
    }

    @NotNull
    /* renamed from: q */
    public static final SeatMapCell m272093q(@NotNull FlightsSeatCellFragment flightsSeatCellFragment) {
        FlightsSeatInfoFragment flightsSeatInfoFragment;
        FlightsSeatInfoFragment flightsSeatInfoFragment2;
        FlightsSeatInfoFragment flightsSeatInfoFragment3;
        FlightsSeatInfoFragment flightsSeatInfoFragment4;
        FlightsSeatInfoFragment flightsSeatInfoFragment5;
        FlightsSeatInfoFragment flightsSeatInfoFragment6;
        Boolean enable;
        FlightsSeatCellFragment.Icon icon;
        Intrinsics.checkNotNullParameter(flightsSeatCellFragment, "<this>");
        String accessibilityMessage = flightsSeatCellFragment.getAccessibilityMessage();
        if (accessibilityMessage == null) {
            accessibilityMessage = "";
        }
        String str = accessibilityMessage;
        FlightsSeatCellFragment.Action action = flightsSeatCellFragment.getAction();
        String displayAction = action != null ? action.getDisplayAction() : null;
        FlightsSeatCellFragment.Action action2 = flightsSeatCellFragment.getAction();
        Icon icon2 = (action2 == null || (icon = action2.getIcon()) == null) ? null : icon.getIcon();
        FlightsSeatCellFragment.Action action3 = flightsSeatCellFragment.getAction();
        SeatAction seatAction = new SeatAction(displayAction, icon2, (action3 == null || (enable = action3.getEnable()) == null) ? true : enable.booleanValue());
        FlightsSeatCellFragment.Info info = flightsSeatCellFragment.getInfo();
        FlightsSeatInfoFragment.PriceInfoSummary priceInfoSummary = (info == null || (flightsSeatInfoFragment6 = info.getFlightsSeatInfoFragment()) == null) ? null : flightsSeatInfoFragment6.getPriceInfoSummary();
        FlightsSeatCellFragment.Info info2 = flightsSeatCellFragment.getInfo();
        FlightsSeatInfoFragment.SelectSeat selectSeat = (info2 == null || (flightsSeatInfoFragment5 = info2.getFlightsSeatInfoFragment()) == null) ? null : flightsSeatInfoFragment5.getSelectSeat();
        FlightsSeatCellFragment.Info info3 = flightsSeatCellFragment.getInfo();
        FlightsSeatInfoFragment.CloseSeat closeSeat = (info3 == null || (flightsSeatInfoFragment4 = info3.getFlightsSeatInfoFragment()) == null) ? null : flightsSeatInfoFragment4.getCloseSeat();
        FlightsSeatCellFragment.Info info4 = flightsSeatCellFragment.getInfo();
        FlightsSeatInfoFragment.UnselectSeat unselectSeat = (info4 == null || (flightsSeatInfoFragment3 = info4.getFlightsSeatInfoFragment()) == null) ? null : flightsSeatInfoFragment3.getUnselectSeat();
        FlightsSeatCellFragment.Info info5 = flightsSeatCellFragment.getInfo();
        FlightsSeatInfoFragment.Amenities amenities = (info5 == null || (flightsSeatInfoFragment2 = info5.getFlightsSeatInfoFragment()) == null) ? null : flightsSeatInfoFragment2.getAmenities();
        FlightsSeatCellFragment.Info info6 = flightsSeatCellFragment.getInfo();
        SeatInfo seatInfo = new SeatInfo(priceInfoSummary, closeSeat, selectSeat, unselectSeat, amenities, (info6 == null || (flightsSeatInfoFragment = info6.getFlightsSeatInfoFragment()) == null) ? null : flightsSeatInfoFragment.getAncillaryToken());
        FlightsSeatCellFragment.Icon1 icon3 = flightsSeatCellFragment.getIcon();
        return new SeatMapCell(str, seatAction, seatInfo, icon3 != null ? icon3.getIcon() : null, false, flightsSeatCellFragment.getName(), flightsSeatCellFragment.getVariant(), flightsSeatCellFragment.getSpan(), flightsSeatCellFragment.getId(), flightsSeatCellFragment.getTheme());
    }

    /* renamed from: r */
    public static final SeatMapResult m272094r(AndroidSeatMapDetailsLoadedQuery.OnFlightsJourneySeatAncillaryCabinSuccess onFlightsJourneySeatAncillaryCabinSuccess, int i14) {
        AndroidSeatMapDetailsLoadedQuery.JourneySeatContent journeySeatContent;
        ArrayList arrayList;
        if (onFlightsJourneySeatAncillaryCabinSuccess == null || (journeySeatContent = onFlightsJourneySeatAncillaryCabinSuccess.getJourneySeatContent()) == null) {
            return null;
        }
        Integer numValueOf = Integer.valueOf(i14);
        List<FlightsSeatMapGridDetailsFragment.SeatMapRow> listM24327b = journeySeatContent.getFlightsJourneySeatContentFragment().getSeatMapGridDetails().getFlightsSeatMapGridDetailsFragment().m24327b();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM24327b, 10));
        Iterator<T> it = listM24327b.iterator();
        while (it.hasNext()) {
            List<FlightsSeatMapRowFragment.SeatMapRowSeat> listM24427a = ((FlightsSeatMapGridDetailsFragment.SeatMapRow) it.next()).getFlightsSeatMapRowFragment().m24427a();
            if (listM24427a != null) {
                List<FlightsSeatMapRowFragment.SeatMapRowSeat> list = listM24427a;
                arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it4 = list.iterator();
                while (it4.hasNext()) {
                    arrayList.add(m272093q(((FlightsSeatMapRowFragment.SeatMapRowSeat) it4.next()).getFlightsSeatCellFragment()));
                }
            } else {
                arrayList = null;
            }
            arrayList2.add(new SeatMapRow(arrayList));
        }
        return new SeatMapResult(numValueOf, arrayList2, m272092p(journeySeatContent.getFlightsJourneySeatContentFragment().getSeatMapGridDetails().getFlightsSeatMapGridDetailsFragment().getCabinDimensionDetails()), journeySeatContent.getFlightsJourneySeatContentFragment().m24539b(), journeySeatContent.getFlightsJourneySeatContentFragment().m24540c());
    }
}
