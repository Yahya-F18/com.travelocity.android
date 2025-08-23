package c42;

import as.EGDSPriceInfoSummaryFragment;
import as.FlightsExperienceActionButtonFragment;
import as.FlightsSeatCellFragment;
import as.FlightsSeatInfoFragment;
import as.FlightsSeatMapGridDetailsFragment;
import as.FlightsSeatMapRowFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import f42.C26340a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p582rp.FlightsSeatSelectionFooterFragment;
import p714wr.EGDSSpannableTextFragment;
import z22.C86674o0;
import z22.SeatMapResult;
import z22.SeatMapRow;

/* compiled from: SeatDetailsModel.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\n\u001a\u00020\t*\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Las/b5;", "", "legIdentifierKey", "Lz22/t0;", "b", "(Las/b5;I)Lz22/t0;", "Lrp/c0;", "Las/g3;", "flightsSeatMapCell", "Lc42/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lrp/c0;Las/g3;)Lc42/h;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c42.c */
/* loaded from: classes19.dex */
public final class C7503c {
    @NotNull
    /* renamed from: a */
    public static final SeatSelectionFooter m31411a(@NotNull FlightsSeatSelectionFooterFragment flightsSeatSelectionFooterFragment, FlightsSeatCellFragment flightsSeatCellFragment) {
        FlightsSeatCellFragment.Info info;
        FlightsSeatInfoFragment flightsSeatInfoFragment;
        FlightsSeatInfoFragment.PriceInfoSummary priceInfoSummary;
        EGDSPriceInfoSummaryFragment eGDSPriceInfoSummaryFragment;
        EGDSPriceInfoSummaryFragment.PrimaryText primaryText;
        EGDSSpannableTextFragment eGDSSpannableTextFragment;
        FlightsSeatCellFragment.Info info2;
        FlightsSeatInfoFragment flightsSeatInfoFragment2;
        FlightsSeatInfoFragment.PriceInfoSummary priceInfoSummary2;
        EGDSPriceInfoSummaryFragment eGDSPriceInfoSummaryFragment2;
        EGDSPriceInfoSummaryFragment.PrimaryText primaryText2;
        EGDSSpannableTextFragment eGDSSpannableTextFragment2;
        FlightsSeatCellFragment.Info info3;
        FlightsSeatInfoFragment flightsSeatInfoFragment3;
        FlightsSeatInfoFragment.PriceInfoSummary priceInfoSummary3;
        EGDSPriceInfoSummaryFragment eGDSPriceInfoSummaryFragment3;
        List<EGDSPriceInfoSummaryFragment.SecondaryText> listM24506c;
        EGDSPriceInfoSummaryFragment.SecondaryText secondaryText;
        EGDSSpannableTextFragment eGDSSpannableTextFragment3;
        Intrinsics.checkNotNullParameter(flightsSeatSelectionFooterFragment, "<this>");
        String name = flightsSeatCellFragment != null ? flightsSeatCellFragment.getName() : null;
        if (name == null) {
            name = "";
        }
        String strM78273b = C26340a.m78273b(new String[]{name}, flightsSeatSelectionFooterFragment.getSeatInfo().getSeatInfoFragment().getSeatNameLocalized().getEGDSLocalizedTextFragment());
        String text = (flightsSeatCellFragment == null || (info3 = flightsSeatCellFragment.getInfo()) == null || (flightsSeatInfoFragment3 = info3.getFlightsSeatInfoFragment()) == null || (priceInfoSummary3 = flightsSeatInfoFragment3.getPriceInfoSummary()) == null || (eGDSPriceInfoSummaryFragment3 = priceInfoSummary3.getEGDSPriceInfoSummaryFragment()) == null || (listM24506c = eGDSPriceInfoSummaryFragment3.m24506c()) == null || (secondaryText = (EGDSPriceInfoSummaryFragment.SecondaryText) CollectionsKt.firstOrNull(listM24506c)) == null || (eGDSSpannableTextFragment3 = secondaryText.getEGDSSpannableTextFragment()) == null) ? null : eGDSSpannableTextFragment3.getText();
        if (text == null) {
            text = "";
        }
        String strM78273b2 = C26340a.m78273b(new String[]{text}, flightsSeatSelectionFooterFragment.getSeatInfo().getSeatInfoFragment().getSeatTypeLocalized().getEGDSLocalizedTextFragment());
        String text2 = (flightsSeatCellFragment == null || (info2 = flightsSeatCellFragment.getInfo()) == null || (flightsSeatInfoFragment2 = info2.getFlightsSeatInfoFragment()) == null || (priceInfoSummary2 = flightsSeatInfoFragment2.getPriceInfoSummary()) == null || (eGDSPriceInfoSummaryFragment2 = priceInfoSummary2.getEGDSPriceInfoSummaryFragment()) == null || (primaryText2 = eGDSPriceInfoSummaryFragment2.getPrimaryText()) == null || (eGDSSpannableTextFragment2 = primaryText2.getEGDSSpannableTextFragment()) == null) ? null : eGDSSpannableTextFragment2.getText();
        if (text2 == null) {
            text2 = "";
        }
        String strM78273b3 = C26340a.m78273b(new String[]{text2}, flightsSeatSelectionFooterFragment.getSelectSeatPrice().getEGDSLocalizedTextFragment());
        String text3 = (flightsSeatCellFragment == null || (info = flightsSeatCellFragment.getInfo()) == null || (flightsSeatInfoFragment = info.getFlightsSeatInfoFragment()) == null || (priceInfoSummary = flightsSeatInfoFragment.getPriceInfoSummary()) == null || (eGDSPriceInfoSummaryFragment = priceInfoSummary.getEGDSPriceInfoSummaryFragment()) == null || (primaryText = eGDSPriceInfoSummaryFragment.getPrimaryText()) == null || (eGDSSpannableTextFragment = primaryText.getEGDSSpannableTextFragment()) == null) ? null : eGDSSpannableTextFragment.getText();
        String strM78273b4 = C26340a.m78273b(new String[]{text3 != null ? text3 : ""}, flightsSeatSelectionFooterFragment.getUnselectSeatPrice().getEGDSLocalizedTextFragment());
        FlightsExperienceActionButtonFragment flightsExperienceActionButtonFragment = flightsSeatSelectionFooterFragment.getSeatInfo().getSeatInfoFragment().getSeatDetailsTrigger().getFlightsExperienceActionButtonFragment();
        FlightsSeatSelectionFooterFragment.SelectButton selectButton = flightsSeatSelectionFooterFragment.getSelectButton();
        FlightsExperienceActionButtonFragment flightsExperienceActionButtonFragment2 = selectButton != null ? selectButton.getFlightsExperienceActionButtonFragment() : null;
        FlightsSeatSelectionFooterFragment.UnselectButton unselectButton = flightsSeatSelectionFooterFragment.getUnselectButton();
        return new SeatSelectionFooter(strM78273b, strM78273b2, flightsExperienceActionButtonFragment, strM78273b3, strM78273b4, flightsExperienceActionButtonFragment2, unselectButton != null ? unselectButton.getFlightsExperienceActionButtonFragment() : null);
    }

    @NotNull
    /* renamed from: b */
    public static final SeatMapResult m31412b(@NotNull FlightsSeatMapGridDetailsFragment flightsSeatMapGridDetailsFragment, int i14) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(flightsSeatMapGridDetailsFragment, "<this>");
        Integer numValueOf = Integer.valueOf(i14);
        List<FlightsSeatMapGridDetailsFragment.SeatMapRow> listM24327b = flightsSeatMapGridDetailsFragment.m24327b();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM24327b, 10));
        Iterator<T> it = listM24327b.iterator();
        while (it.hasNext()) {
            List<FlightsSeatMapRowFragment.SeatMapRowSeat> listM24427a = ((FlightsSeatMapGridDetailsFragment.SeatMapRow) it.next()).getFlightsSeatMapRowFragment().m24427a();
            if (listM24427a != null) {
                List<FlightsSeatMapRowFragment.SeatMapRowSeat> list = listM24427a;
                arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it4 = list.iterator();
                while (it4.hasNext()) {
                    arrayList.add(C86674o0.m272093q(((FlightsSeatMapRowFragment.SeatMapRowSeat) it4.next()).getFlightsSeatCellFragment()));
                }
            } else {
                arrayList = null;
            }
            arrayList2.add(new SeatMapRow(arrayList));
        }
        return new SeatMapResult(numValueOf, arrayList2, C86674o0.m272092p(flightsSeatMapGridDetailsFragment.getCabinDimensionDetails()), C41063f.m123527n(), C41063f.m123527n());
    }
}
