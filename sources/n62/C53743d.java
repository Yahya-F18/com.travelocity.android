package n62;

import android.content.res.Resources;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import e52.C24080m0;
import hr.FlightsMerchHubAncillaryAvailabilityQuery;
import java.util.List;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o62.C57030a;
import org.jetbrains.annotations.NotNull;
import p356jr.FlightsMerchHubAncillaryAvailFailure;
import p356jr.MerchHubErrorButton;
import p415lq.FlightsAnalytics;
import p62.MerchHubFooterModel;
import p62.PostAncillaryErrorDialogButtonModel;
import p62.PostAncillaryErrorDialogModel;
import p760y0.SnapshotStateMap;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;

/* compiled from: AvailibilityComponents.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a1\u0010\b\u001a\u00020\u00072\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\b\u0010\t\u001a)\u0010\u000b\u001a\u00020\u00072\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\n2\u0006\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Luz2/d;", "Lhr/a$c;", "availabilityQueryState", "Lp62/a;", "merchHubFooterModel", "Lp62/c;", "postAncillaryErrorDialogButtonModel", "", "d", "(Luz2/d;Lp62/a;Lp62/c;Landroidx/compose/runtime/a;I)V", "Luz2/d$c;", PhoneLaunchActivity.TAG, "(Luz2/d$c;Lp62/c;Landroidx/compose/runtime/a;I)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: n62.d */
/* loaded from: classes19.dex */
public final class C53743d {
    /* renamed from: d */
    public static final void m168453d(final AbstractC76863d<FlightsMerchHubAncillaryAvailabilityQuery.Data> abstractC76863d, @NotNull final MerchHubFooterModel merchHubFooterModel, @NotNull final PostAncillaryErrorDialogButtonModel postAncillaryErrorDialogButtonModel, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(merchHubFooterModel, "merchHubFooterModel");
        Intrinsics.checkNotNullParameter(postAncillaryErrorDialogButtonModel, "postAncillaryErrorDialogButtonModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1146281508);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC76863d) : interfaceC3048aMo12172C.mo12203Q(abstractC76863d) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(merchHubFooterModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(postAncillaryErrorDialogButtonModel) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1146281508, i15, -1, "com.eg.shareduicomponents.flights.postancillary.AvailabilityQueryResult (AvailibilityComponents.kt:23)");
            }
            if (abstractC76863d instanceof AbstractC76863d.Error) {
                interfaceC3048aMo12172C.mo12271u(1428731281);
                C53763l0.m168500l(((AbstractC76863d.Error) abstractC76863d).getThrowable(), merchHubFooterModel.m186538b(), null, merchHubFooterModel.m186542f(), null, interfaceC3048aMo12172C, 0, 20);
                interfaceC3048aMo12172C.mo12262r();
            } else if (abstractC76863d instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(1429058579);
                m168455f(abstractC76863d != null ? (AbstractC76863d.Success) abstractC76863d : null, postAncillaryErrorDialogButtonModel, interfaceC3048aMo12172C, ((i15 >> 3) & 112) | AbstractC76863d.Success.f311906j);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1429300410);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: n62.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53743d.m168454e(abstractC76863d, merchHubFooterModel, postAncillaryErrorDialogButtonModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m168454e(AbstractC76863d abstractC76863d, MerchHubFooterModel merchHubFooterModel, PostAncillaryErrorDialogButtonModel postAncillaryErrorDialogButtonModel, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m168453d(abstractC76863d, merchHubFooterModel, postAncillaryErrorDialogButtonModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final void m168455f(final AbstractC76863d.Success<FlightsMerchHubAncillaryAvailabilityQuery.Data> success, @NotNull final PostAncillaryErrorDialogButtonModel postAncillaryErrorDialogButtonModel, InterfaceC3048a interfaceC3048a, final int i14) {
        MerchHubErrorButton merchHubErrorButton;
        FlightsMerchHubAncillaryAvailabilityQuery.Data dataMo240752a;
        FlightsMerchHubAncillaryAvailabilityQuery.FlightsMerchandising flightsMerchandising;
        FlightsMerchHubAncillaryAvailabilityQuery.CheckAvailability checkAvailability;
        FlightsMerchHubAncillaryAvailFailure flightsMerchHubAncillaryAvailFailure;
        FlightsMerchHubAncillaryAvailFailure.Content content;
        FlightsMerchHubAncillaryAvailFailure.Sheet sheet;
        Intrinsics.checkNotNullParameter(postAncillaryErrorDialogButtonModel, "postAncillaryErrorDialogButtonModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-20504838);
        int i15 = (i14 & 6) == 0 ? ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(success) : interfaceC3048aMo12172C.mo12203Q(success) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(postAncillaryErrorDialogButtonModel) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-20504838, i15, -1, "com.eg.shareduicomponents.flights.postancillary.MerchHubAvailabilityQuerySuccess (AvailibilityComponents.kt:50)");
            }
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            String primary = null;
            FlightsMerchHubAncillaryAvailFailure.Content1 content2 = (success == null || (dataMo240752a = success.mo240752a()) == null || (flightsMerchandising = dataMo240752a.getFlightsMerchandising()) == null || (checkAvailability = flightsMerchandising.getCheckAvailability()) == null || (flightsMerchHubAncillaryAvailFailure = checkAvailability.getFlightsMerchHubAncillaryAvailFailure()) == null || (content = flightsMerchHubAncillaryAvailFailure.getContent()) == null || (sheet = content.getSheet()) == null) ? null : sheet.getContent();
            interfaceC3048aMo12172C.mo12271u(-447568790);
            if (content2 != null) {
                interfaceC3048aMo12172C.mo12271u(-1258287414);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = C24080m0.f85030a.m70969b();
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                SnapshotStateMap<String, Boolean> snapshotStateMap = (SnapshotStateMap) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                FlightsAnalytics flightsAnalytics = new FlightsAnalytics("", "");
                String heading = content2.getHeading();
                String message = content2.getMessage();
                FlightsMerchHubAncillaryAvailFailure.Graphic graphic = content2.getGraphic();
                String primary2 = content2.getPrimaryButton().getMerchHubErrorButton().getPrimary();
                if (primary2 == null) {
                    primary2 = "";
                }
                FlightsMerchHubAncillaryAvailFailure.TertiaryButton tertiaryButton = content2.getTertiaryButton();
                if (tertiaryButton != null && (merchHubErrorButton = tertiaryButton.getMerchHubErrorButton()) != null) {
                    primary = merchHubErrorButton.getPrimary();
                }
                C53766n.m168510c(new PostAncillaryErrorDialogModel(flightsAnalytics, heading, message, graphic, primary2, primary == null ? "" : primary, postAncillaryErrorDialogButtonModel.m186551b(), postAncillaryErrorDialogButtonModel.m186553d(), snapshotStateMap, "FLIGHTS_POST_ANCILLARY_ERROR"), interfaceC3048aMo12172C, 0);
                C24080m0.f85030a.m70970c("FLIGHTS_POST_ANCILLARY_ERROR", snapshotStateMap);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            List<FlightsMerchHubAncillaryAvailFailure.AnalyticsList> listM168478a = C53754h.m168478a(success);
            if (listM168478a != null) {
                for (final FlightsMerchHubAncillaryAvailFailure.AnalyticsList analyticsList : listM168478a) {
                    interfaceC3048aMo12172C.mo12271u(-1258243597);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12268t(analyticsList);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function0() { // from class: n62.a
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C53743d.m168456g(tracking, analyticsList);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C90423g0.m167429i((Function0) objMo12199O2, interfaceC3048aMo12172C, 0);
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: n62.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53743d.m168457h(success, postAncillaryErrorDialogButtonModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m168456g(InterfaceC74590v interfaceC74590v, FlightsMerchHubAncillaryAvailFailure.AnalyticsList analyticsList) {
        C68042r.m213549l(interfaceC74590v, C57030a.m177842b(analyticsList));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m168457h(AbstractC76863d.Success success, PostAncillaryErrorDialogButtonModel postAncillaryErrorDialogButtonModel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m168455f(success, postAncillaryErrorDialogButtonModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
