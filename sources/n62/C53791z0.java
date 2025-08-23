package n62;

import android.content.res.Resources;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import b52.C6041o;
import c32.EnumC7466a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import hr.FlightsMerchHubPriceSummaryQuery;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.ContextInput;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p356jr.FlightsPostPriceSummary;
import p587rx.PricePresentation;
import p62.MerchHubFooterModel;
import p760y0.SnapshotStateMap;
import uz2.AbstractC76863d;

/* compiled from: PriceSummaryComponents.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aW\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a+\u0010\u0014\u001a\u00020\u000f2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lhr/d$b;", "state", "Lmd0/u40;", "context", "Ly0/x;", "", "", "dialogState", "tripId", "Ln62/w0;", "postAncillaryViewModel", "Lp62/a;", "merchHubFooterModel", "", "e", "(Ln0/d3;Lmd0/u40;Ly0/x;Ljava/lang/String;Ln62/w0;Lp62/a;Landroidx/compose/runtime/a;I)V", "Ljr/h1;", "postPriceSummary", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ly0/x;Ljr/h1;Landroidx/compose/runtime/a;I)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: n62.z0 */
/* loaded from: classes19.dex */
public final class C53791z0 {
    /* renamed from: c */
    public static final void m168584c(@NotNull final SnapshotStateMap<String, Boolean> dialogState, @NotNull final FlightsPostPriceSummary postPriceSummary, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(dialogState, "dialogState");
        Intrinsics.checkNotNullParameter(postPriceSummary, "postPriceSummary");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1406202019);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(dialogState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(postPriceSummary) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1406202019, i15, -1, "com.eg.shareduicomponents.flights.postancillary.PostMerchHubPriceSummaryDialog (PriceSummaryComponents.kt:53)");
            }
            String rawValue = EnumC7466a.f38584e.getRawValue();
            int i16 = i15;
            String title = postPriceSummary.getTitle();
            FlightsPostPriceSummary.PricePresentation pricePresentation = postPriceSummary.getPricePresentation();
            if (pricePresentation == null) {
                pricePresentation = new FlightsPostPriceSummary.PricePresentation("", new PricePresentation(new PricePresentation.Header(""), C41063f.m123527n(), null, null));
            }
            C6041o.m26842p(postPriceSummary.getDismiss().getAnalytics().getFlightsAnalytics(), title, dialogState, rawValue, pricePresentation, null, null, null, null, interfaceC3048aMo12172C, ((i16 << 6) & 896) | 14158848, 288);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: n62.x0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53791z0.m168585d(dialogState, postPriceSummary, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m168585d(SnapshotStateMap snapshotStateMap, FlightsPostPriceSummary flightsPostPriceSummary, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m168584c(snapshotStateMap, flightsPostPriceSummary, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final void m168586e(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<FlightsMerchHubPriceSummaryQuery.Data>> state, @NotNull final ContextInput context, @NotNull final SnapshotStateMap<String, Boolean> dialogState, @NotNull final String tripId, @NotNull final C53785w0 postAncillaryViewModel, @NotNull final MerchHubFooterModel merchHubFooterModel, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dialogState, "dialogState");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(postAncillaryViewModel, "postAncillaryViewModel");
        Intrinsics.checkNotNullParameter(merchHubFooterModel, "merchHubFooterModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-315608356);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(context) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(dialogState) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(tripId) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(postAncillaryViewModel) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(merchHubFooterModel) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-315608356, i15, -1, "com.eg.shareduicomponents.flights.postancillary.PriceSummaryQueryResult (PriceSummaryComponents.kt:22)");
            }
            AbstractC76863d<FlightsMerchHubPriceSummaryQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(147394657);
                C53772q.m168519e(null, interfaceC3048aMo12172C, 0, 1);
                interfaceC3048aMo12172C.mo12262r();
            } else if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(147496151);
                C53738b0.m168438j(state, dialogState, context, tripId, postAncillaryViewModel, merchHubFooterModel, interfaceC3048aMo12172C, (i15 & 458752) | (i15 & 14) | ((i15 >> 3) & 112) | ((i15 << 3) & 896) | (i15 & 7168) | (57344 & i15));
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Error)) {
                    interfaceC3048aMo12172C.mo12271u(-1380720006);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(147849427);
                C53763l0.m168500l(((AbstractC76863d.Error) value).getThrowable(), merchHubFooterModel.m186538b(), null, merchHubFooterModel.m186542f(), null, interfaceC3048aMo12172C, 0, 20);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: n62.y0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53791z0.m168587f(state, context, dialogState, tripId, postAncillaryViewModel, merchHubFooterModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m168587f(InterfaceC53426d3 interfaceC53426d3, ContextInput contextInput, SnapshotStateMap snapshotStateMap, String str, C53785w0 c53785w0, MerchHubFooterModel merchHubFooterModel, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m168586e(interfaceC53426d3, contextInput, snapshotStateMap, str, c53785w0, merchHubFooterModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
