package d42;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p516pp.FlightsSeatCellDetailsLoadingQuery;
import ro.AndroidFlightsAncillarySummaryLoadingQuery;

/* compiled from: SeatCellDetailsLoadingMapper.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003¨\u0006\u0005"}, m122960d2 = {"Lpp/b$b;", "Lro/b$e;", "b", "(Lpp/b$b;)Lro/b$e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: d42.b */
/* loaded from: classes19.dex */
public final class C21254b {
    @NotNull
    /* renamed from: a */
    public static final AndroidFlightsAncillarySummaryLoadingQuery.Data m62404a(@NotNull FlightsSeatCellDetailsLoadingQuery.Data data) {
        AndroidFlightsAncillarySummaryLoadingQuery.SeatCellDetails seatCellDetails;
        AndroidFlightsAncillarySummaryLoadingQuery.OnFlightsSeatCellDetailsLoading onFlightsSeatCellDetailsLoading;
        AndroidFlightsAncillarySummaryLoadingQuery.Error error;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(data, "<this>");
        FlightsSeatCellDetailsLoadingQuery.SeatCellDetails seatCellDetails2 = data.getFlightsAncillary().getSeatCellDetails();
        if (seatCellDetails2 != null) {
            String str = seatCellDetails2.get__typename();
            FlightsSeatCellDetailsLoadingQuery.OnFlightsSeatCellDetailsLoading onFlightsSeatCellDetailsLoading2 = seatCellDetails2.getOnFlightsSeatCellDetailsLoading();
            if (onFlightsSeatCellDetailsLoading2 != null) {
                FlightsSeatCellDetailsLoadingQuery.SeatDetailsWrapper seatDetailsWrapper = onFlightsSeatCellDetailsLoading2.getSeatDetailsWrapper();
                AndroidFlightsAncillarySummaryLoadingQuery.SeatDetailsWrapper1 seatDetailsWrapper1 = new AndroidFlightsAncillarySummaryLoadingQuery.SeatDetailsWrapper1(seatDetailsWrapper.get__typename(), seatDetailsWrapper.getFlightsSeatDetailsDialogSheetFragment());
                FlightsSeatCellDetailsLoadingQuery.Error error2 = onFlightsSeatCellDetailsLoading2.getError();
                if (error2 != null) {
                    String str2 = error2.get__typename();
                    FlightsSeatCellDetailsLoadingQuery.OnFlightsSeatAncillaryMediaContentError onFlightsSeatAncillaryMediaContentError = error2.getOnFlightsSeatAncillaryMediaContentError();
                    FlightsSeatCellDetailsLoadingQuery.Icon icon = onFlightsSeatAncillaryMediaContentError.getIcon();
                    AndroidFlightsAncillarySummaryLoadingQuery.Icon icon2 = new AndroidFlightsAncillarySummaryLoadingQuery.Icon(icon.get__typename(), icon.getFlightsIconFragment());
                    FlightsSeatCellDetailsLoadingQuery.ReloadButton reloadButton = onFlightsSeatAncillaryMediaContentError.getReloadButton();
                    AndroidFlightsAncillarySummaryLoadingQuery.ReloadButton reloadButton2 = new AndroidFlightsAncillarySummaryLoadingQuery.ReloadButton(reloadButton.get__typename(), reloadButton.getFlightsExperienceActionButtonFragment());
                    String subText = onFlightsSeatAncillaryMediaContentError.getSubText();
                    String text = onFlightsSeatAncillaryMediaContentError.getText();
                    List<FlightsSeatCellDetailsLoadingQuery.DisplayAnalytic> listM189781a = onFlightsSeatAncillaryMediaContentError.m189781a();
                    if (listM189781a != null) {
                        List<FlightsSeatCellDetailsLoadingQuery.DisplayAnalytic> list = listM189781a;
                        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
                        for (FlightsSeatCellDetailsLoadingQuery.DisplayAnalytic displayAnalytic : list) {
                            arrayList2.add(new AndroidFlightsAncillarySummaryLoadingQuery.DisplayAnalytic(displayAnalytic.get__typename(), displayAnalytic.getClientSideAnalyticsFragment()));
                        }
                        arrayList = arrayList2;
                    } else {
                        arrayList = null;
                    }
                    error = new AndroidFlightsAncillarySummaryLoadingQuery.Error(str2, new AndroidFlightsAncillarySummaryLoadingQuery.OnFlightsSeatAncillaryMediaContentError(arrayList, icon2, reloadButton2, subText, text));
                } else {
                    error = null;
                }
                onFlightsSeatCellDetailsLoading = new AndroidFlightsAncillarySummaryLoadingQuery.OnFlightsSeatCellDetailsLoading(seatDetailsWrapper1, error);
            } else {
                onFlightsSeatCellDetailsLoading = null;
            }
            seatCellDetails = new AndroidFlightsAncillarySummaryLoadingQuery.SeatCellDetails(str, onFlightsSeatCellDetailsLoading);
        } else {
            seatCellDetails = null;
        }
        return new AndroidFlightsAncillarySummaryLoadingQuery.Data(new AndroidFlightsAncillarySummaryLoadingQuery.FlightsAncillary(null, null, null, seatCellDetails));
    }

    @NotNull
    /* renamed from: b */
    public static final AndroidFlightsAncillarySummaryLoadingQuery.Data m62405b(@NotNull FlightsSeatCellDetailsLoadingQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "<this>");
        return m62404a(data);
    }
}
