package n62;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import d52.C21270a;
import hr.FlightsMerchHubLoadedQuery;
import hr.FlightsMerchHubPriceSummaryQuery;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAction;
import p415lq.FlightsActionableErrorMessaging;
import p415lq.FlightsAnalytics;
import p62.PostAncillaryErrorDialogButtonModel;
import p62.PostAncillaryLoadedModel;
import p760y0.SnapshotStateMap;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;

/* compiled from: PostAncillaryMerchHubPageLoaded.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0099\u0001\u0010\u0015\u001a\u00020\f2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f\u0018\u00010\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0016\u0010\u0012\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\f\u0018\u00010\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lhr/b$b;", "state", "Lp62/f;", "postAncillaryLoadedModel", "", "tripId", "Ly0/x;", "", "dialogState", "Lkotlin/Function0;", "", "footerSecondaryButtonClick", "Lkotlin/Function1;", "webLink", "errorButton", "Lhr/d$d;", "priceSummaryData", "Lp62/c;", "postAncillaryErrorDialogButtonModel", "b", "(Ln0/d3;Lp62/f;Ljava/lang/String;Ly0/x;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lp62/c;Landroidx/compose/runtime/a;I)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: n62.d0 */
/* loaded from: classes19.dex */
public final class C53744d0 {
    /* renamed from: b */
    public static final void m168459b(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<FlightsMerchHubLoadedQuery.Data>> state, @NotNull final PostAncillaryLoadedModel postAncillaryLoadedModel, @NotNull final String tripId, @NotNull final SnapshotStateMap<String, Boolean> dialogState, @NotNull final Function0<Unit> footerSecondaryButtonClick, final Function1<? super String, Unit> function1, @NotNull final Function0<Unit> errorButton, final Function1<? super FlightsMerchHubPriceSummaryQuery.PriceSummary, Unit> function12, @NotNull final PostAncillaryErrorDialogButtonModel postAncillaryErrorDialogButtonModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Function1<? super String, Unit> function13;
        Function1<? super FlightsMerchHubPriceSummaryQuery.PriceSummary, Unit> function14;
        FlightsAnalytics flightsAnalytics;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(postAncillaryLoadedModel, "postAncillaryLoadedModel");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(dialogState, "dialogState");
        Intrinsics.checkNotNullParameter(footerSecondaryButtonClick, "footerSecondaryButtonClick");
        Intrinsics.checkNotNullParameter(errorButton, "errorButton");
        Intrinsics.checkNotNullParameter(postAncillaryErrorDialogButtonModel, "postAncillaryErrorDialogButtonModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1287091918);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(postAncillaryLoadedModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(tripId) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(dialogState) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(footerSecondaryButtonClick) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            function13 = function1;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function13) ? 131072 : 65536;
        } else {
            function13 = function1;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(errorButton) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            function14 = function12;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function14) ? 8388608 : 4194304;
        } else {
            function14 = function12;
        }
        if ((100663296 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(postAncillaryErrorDialogButtonModel) ? 67108864 : 33554432;
        }
        int i16 = i15;
        if ((38347923 & i16) == 38347922 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1287091918, i16, -1, "com.eg.shareduicomponents.flights.postancillary.FlightsPostAncillaryLoadedCall (PostAncillaryMerchHubPageLoaded.kt:28)");
            }
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            AbstractC76863d<FlightsMerchHubLoadedQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(798558245);
                int i17 = i16 >> 6;
                int i18 = i16 >> 3;
                C53763l0.m168496h(tripId, new PostAncillaryLoadedModel(postAncillaryLoadedModel.m186575f(), postAncillaryLoadedModel.m186574e(), postAncillaryLoadedModel.m186576g(), postAncillaryLoadedModel.getAncillaryCardSeatActions(), postAncillaryLoadedModel.getAncillaryCardBagActions(), null, null), dialogState, footerSecondaryButtonClick, errorButton, interfaceC3048aMo12172C, (i17 & 14) | (i18 & 896) | (i18 & 7168) | (i17 & 57344));
                interfaceC3048aMo12172C.mo12262r();
            } else if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(799524546);
                int i19 = i16 >> 3;
                int i24 = i16 >> 6;
                C53783v0.m168550p(Modifier.INSTANCE, C53754h.m168481d(state.getValue(), postAncillaryLoadedModel, tripId, errorButton), dialogState, footerSecondaryButtonClick, function13, function14, postAncillaryErrorDialogButtonModel, interfaceC3048aMo12172C, (i19 & 57344) | (i19 & 896) | 6 | (i19 & 7168) | (458752 & i24) | (i24 & 3670016), 0);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                C53754h.m168480c(state.getValue(), tracking);
                FlightsActionableErrorMessaging flightsActionableErrorMessagingM168479b = C53754h.m168479b(state.getValue());
                if (flightsActionableErrorMessagingM168479b != null) {
                    C53763l0.m168500l(new Throwable(), errorButton, postAncillaryLoadedModel.m186576g(), postAncillaryLoadedModel.m186575f(), flightsActionableErrorMessagingM168479b, interfaceC3048aMo12172C, (i16 >> 15) & 112, 0);
                    FlightsAction.DisplayAnalytics displayAnalytics = flightsActionableErrorMessagingM168479b.getAction().getFlightsAction().getDisplayAnalytics();
                    C68042r.m213549l(tracking, (displayAnalytics == null || (flightsAnalytics = displayAnalytics.getFlightsAnalytics()) == null) ? null : C21270a.m62458a(flightsAnalytics));
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Error)) {
                    interfaceC3048aMo12172C.mo12271u(1826874776);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(800737948);
                C53763l0.m168500l(((AbstractC76863d.Error) value).getThrowable(), errorButton, null, postAncillaryLoadedModel.m186575f(), null, interfaceC3048aMo12172C, (i16 >> 15) & 112, 20);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: n62.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53744d0.m168460c(state, postAncillaryLoadedModel, tripId, dialogState, footerSecondaryButtonClick, function1, errorButton, function12, postAncillaryErrorDialogButtonModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m168460c(InterfaceC53426d3 interfaceC53426d3, PostAncillaryLoadedModel postAncillaryLoadedModel, String str, SnapshotStateMap snapshotStateMap, Function0 function0, Function1 function1, Function0 function02, Function1 function12, PostAncillaryErrorDialogButtonModel postAncillaryErrorDialogButtonModel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m168459b(interfaceC53426d3, postAncillaryLoadedModel, str, snapshotStateMap, function0, function1, function02, function12, postAncillaryErrorDialogButtonModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
