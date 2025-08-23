package n62;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import hr.FlightsMerchHubAncillaryAvailabilityQuery;
import hr.FlightsMerchHubLoadedQuery;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nd3.EGDSToolBarTitleItem;
import o62.C57030a;
import org.jetbrains.annotations.NotNull;
import p356jr.FlightsMerchHubAncillaryAvailFailure;
import p356jr.FlightsMerchHubLoadedFragment;
import p415lq.ErrorMessaging;
import p415lq.FlightsActionableErrorMessaging;
import p62.PostAncillaryLoadedModel;
import p62.PostAncillaryMerchHubModel;
import s72.C68042r;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;

/* compiled from: FlightsMerchHubLoadedMapper.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\n\u001a\u00020\t*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a#\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e*\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\f¢\u0006\u0004\b\u0010\u0010\u0011\u001a!\u0010\u0014\u001a\u0004\u0018\u00010\u0007*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u0016*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Luz2/d;", "Lhr/b$b;", "Lp62/f;", "postAncillaryLoadedModel", "", "tripId", "Lkotlin/Function0;", "", "errorButton", "Lp62/g;", "d", "(Luz2/d;Lp62/f;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Lp62/g;", "Luz2/d$c;", "Lhr/a$c;", "", "Ljr/f$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Luz2/d$c;)Ljava/util/List;", "Ltz2/v;", "tracking", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Luz2/d;Ltz2/v;)Lkotlin/Unit;", "Llq/i2;", "b", "(Luz2/d;)Llq/i2;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: n62.h */
/* loaded from: classes19.dex */
public final class C53754h {
    /* renamed from: a */
    public static final List<FlightsMerchHubAncillaryAvailFailure.AnalyticsList> m168478a(AbstractC76863d.Success<FlightsMerchHubAncillaryAvailabilityQuery.Data> success) {
        FlightsMerchHubAncillaryAvailabilityQuery.Data dataMo240752a;
        FlightsMerchHubAncillaryAvailabilityQuery.FlightsMerchandising flightsMerchandising;
        FlightsMerchHubAncillaryAvailabilityQuery.CheckAvailability checkAvailability;
        FlightsMerchHubAncillaryAvailFailure flightsMerchHubAncillaryAvailFailure;
        FlightsMerchHubAncillaryAvailFailure.Action action;
        FlightsMerchHubAncillaryAvailFailure.OnFlightsTriggerDialogOrSheetAction onFlightsTriggerDialogOrSheetAction;
        if (success == null || (dataMo240752a = success.mo240752a()) == null || (flightsMerchandising = dataMo240752a.getFlightsMerchandising()) == null || (checkAvailability = flightsMerchandising.getCheckAvailability()) == null || (flightsMerchHubAncillaryAvailFailure = checkAvailability.getFlightsMerchHubAncillaryAvailFailure()) == null || (action = flightsMerchHubAncillaryAvailFailure.getAction()) == null || (onFlightsTriggerDialogOrSheetAction = action.getOnFlightsTriggerDialogOrSheetAction()) == null) {
            return null;
        }
        return onFlightsTriggerDialogOrSheetAction.m113313b();
    }

    /* renamed from: b */
    public static final FlightsActionableErrorMessaging m168479b(@NotNull AbstractC76863d<FlightsMerchHubLoadedQuery.Data> abstractC76863d) {
        FlightsMerchHubLoadedQuery.FlightsMerchandising flightsMerchandising;
        FlightsMerchHubLoadedQuery.PagePresentation pagePresentation;
        FlightsMerchHubLoadedFragment flightsMerchHubLoadedFragment;
        FlightsMerchHubLoadedFragment.ServerErrorMessaging serverErrorMessaging;
        ErrorMessaging errorMessaging;
        Intrinsics.checkNotNullParameter(abstractC76863d, "<this>");
        FlightsMerchHubLoadedQuery.Data dataMo240752a = abstractC76863d.mo240752a();
        if (dataMo240752a == null || (flightsMerchandising = dataMo240752a.getFlightsMerchandising()) == null || (pagePresentation = flightsMerchandising.getPagePresentation()) == null || (flightsMerchHubLoadedFragment = pagePresentation.getFlightsMerchHubLoadedFragment()) == null || (serverErrorMessaging = flightsMerchHubLoadedFragment.getServerErrorMessaging()) == null || (errorMessaging = serverErrorMessaging.getErrorMessaging()) == null) {
            return null;
        }
        return errorMessaging.getFlightsActionableErrorMessaging();
    }

    /* renamed from: c */
    public static final Unit m168480c(@NotNull AbstractC76863d<FlightsMerchHubLoadedQuery.Data> abstractC76863d, @NotNull InterfaceC74590v tracking) {
        FlightsMerchHubLoadedQuery.FlightsMerchandising flightsMerchandising;
        FlightsMerchHubLoadedQuery.PagePresentation pagePresentation;
        FlightsMerchHubLoadedFragment flightsMerchHubLoadedFragment;
        FlightsMerchHubLoadedFragment.FlightsMetadata flightsMetadata;
        List<FlightsMerchHubLoadedFragment.DisplayAnalytic> listM113416a;
        Intrinsics.checkNotNullParameter(abstractC76863d, "<this>");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        FlightsMerchHubLoadedQuery.Data dataMo240752a = abstractC76863d.mo240752a();
        if (dataMo240752a == null || (flightsMerchandising = dataMo240752a.getFlightsMerchandising()) == null || (pagePresentation = flightsMerchandising.getPagePresentation()) == null || (flightsMerchHubLoadedFragment = pagePresentation.getFlightsMerchHubLoadedFragment()) == null || (flightsMetadata = flightsMerchHubLoadedFragment.getFlightsMetadata()) == null || (listM113416a = flightsMetadata.m113416a()) == null) {
            return null;
        }
        Iterator<T> it = listM113416a.iterator();
        while (it.hasNext()) {
            C68042r.m213549l(tracking, C57030a.m177847g(((FlightsMerchHubLoadedFragment.DisplayAnalytic) it.next()).getClientSideAnalyticsFragment(), null, 1, null));
        }
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: d */
    public static final PostAncillaryMerchHubModel m168481d(@NotNull AbstractC76863d<FlightsMerchHubLoadedQuery.Data> abstractC76863d, @NotNull PostAncillaryLoadedModel postAncillaryLoadedModel, @NotNull String tripId, @NotNull Function0<Unit> errorButton) {
        FlightsMerchHubLoadedQuery.FlightsMerchandising flightsMerchandising;
        FlightsMerchHubLoadedQuery.FlightsMerchandising flightsMerchandising2;
        FlightsMerchHubLoadedQuery.Title title;
        FlightsMerchHubLoadedQuery.FlightsMerchandising flightsMerchandising3;
        FlightsMerchHubLoadedQuery.Title title2;
        FlightsMerchHubLoadedQuery.FlightsMerchandising flightsMerchandising4;
        FlightsMerchHubLoadedQuery.PagePresentation pagePresentation;
        FlightsMerchHubLoadedFragment flightsMerchHubLoadedFragment;
        FlightsMerchHubLoadedFragment.Header header;
        FlightsMerchHubLoadedQuery.FlightsMerchandising flightsMerchandising5;
        FlightsMerchHubLoadedQuery.PagePresentation pagePresentation2;
        FlightsMerchHubLoadedFragment flightsMerchHubLoadedFragment2;
        FlightsMerchHubLoadedFragment.Header header2;
        Intrinsics.checkNotNullParameter(abstractC76863d, "<this>");
        Intrinsics.checkNotNullParameter(postAncillaryLoadedModel, "postAncillaryLoadedModel");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(errorButton, "errorButton");
        FlightsMerchHubLoadedQuery.Data dataMo240752a = abstractC76863d.mo240752a();
        List<FlightsMerchHubLoadedQuery.MessagingCard> listM97185a = null;
        String primary = (dataMo240752a == null || (flightsMerchandising5 = dataMo240752a.getFlightsMerchandising()) == null || (pagePresentation2 = flightsMerchandising5.getPagePresentation()) == null || (flightsMerchHubLoadedFragment2 = pagePresentation2.getFlightsMerchHubLoadedFragment()) == null || (header2 = flightsMerchHubLoadedFragment2.getHeader()) == null) ? null : header2.getPrimary();
        String str = primary == null ? "" : primary;
        FlightsMerchHubLoadedQuery.Data dataMo240752a2 = abstractC76863d.mo240752a();
        EGDSToolBarTitleItem eGDSToolBarTitleItem = new EGDSToolBarTitleItem(str, (dataMo240752a2 == null || (flightsMerchandising4 = dataMo240752a2.getFlightsMerchandising()) == null || (pagePresentation = flightsMerchandising4.getPagePresentation()) == null || (flightsMerchHubLoadedFragment = pagePresentation.getFlightsMerchHubLoadedFragment()) == null || (header = flightsMerchHubLoadedFragment.getHeader()) == null) ? null : header.getSecondary(), null, 4, null);
        FlightsMerchHubLoadedQuery.Data dataMo240752a3 = abstractC76863d.mo240752a();
        String primary2 = (dataMo240752a3 == null || (flightsMerchandising3 = dataMo240752a3.getFlightsMerchandising()) == null || (title2 = flightsMerchandising3.getTitle()) == null) ? null : title2.getPrimary();
        AbstractC76863d.Success success = new AbstractC76863d.Success(primary2 == null ? "" : primary2, false, null, null, 14, null);
        FlightsMerchHubLoadedQuery.Data dataMo240752a4 = abstractC76863d.mo240752a();
        AbstractC76863d.Success success2 = new AbstractC76863d.Success((dataMo240752a4 == null || (flightsMerchandising2 = dataMo240752a4.getFlightsMerchandising()) == null || (title = flightsMerchandising2.getTitle()) == null) ? null : title.getSecondary(), false, null, null, 14, null);
        FlightsMerchHubLoadedQuery.Data dataMo240752a5 = abstractC76863d.mo240752a();
        if (dataMo240752a5 != null && (flightsMerchandising = dataMo240752a5.getFlightsMerchandising()) != null) {
            listM97185a = flightsMerchandising.m97185a();
        }
        return new PostAncillaryMerchHubModel(tripId, eGDSToolBarTitleItem, postAncillaryLoadedModel, success, success2, listM97185a, null, errorButton);
    }
}
