package n62;

import android.content.res.Resources;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import du3.C23268a;
import hr.FlightsMerchHubAncillaryAvailabilityQuery;
import hr.FlightsMerchHubPriceSummaryQuery;
import hr.FlightsMerchandisingBookMutation;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.EnumC51946zk;
import md0.FlightsAncillaryCriteriaInput;
import md0.p01;
import o62.C57030a;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p356jr.FlightsPostPriceSummary;
import p62.MerchHubFooterModel;
import p62.PostAncillaryErrorDialogButtonModel;
import p62.PostAncillaryFooterModel;
import p662v4.C77246a;
import p760y0.SnapshotStateMap;
import rz2.C66892f0;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;

/* compiled from: PostAncillaryMerchHubFooter.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a_\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001aW\u0010\u0014\u001a\u00020\u00112\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a/\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a'\u0010!\u001a\u00020\u00112\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"¨\u0006'²\u0006\u0016\u0010$\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010#\u0018\u00010\u00018\nX\u008a\u0084\u0002²\u0006\u0016\u0010&\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010%\u0018\u00010\u00018\nX\u008a\u0084\u0002"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lhr/d$b;", "state", "Lmd0/u40;", "context", "Ly0/x;", "", "", "dialogState", "tripId", "Ln62/w0;", "postAncillaryViewModel", "Lp62/a;", "merchHubFooterModel", "Lp62/c;", "postAncillaryErrorDialogButtonModel", "", PhoneLaunchActivity.TAG, "(Ln0/d3;Lmd0/u40;Ly0/x;Ljava/lang/String;Ln62/w0;Lp62/a;Lp62/c;Landroidx/compose/runtime/a;I)V", "j", "(Ln0/d3;Ly0/x;Lmd0/u40;Ljava/lang/String;Ln62/w0;Lp62/a;Landroidx/compose/runtime/a;I)V", "Ljr/h1;", "postPriceSummary", "Lhr/a;", "query", "m", "(Lp62/a;Ln62/w0;Ljr/h1;Lhr/a;Landroidx/compose/runtime/a;I)V", "", "Ljr/h1$k;", "analyticsList", "Ltz2/v;", "tracking", "q", "(Ljava/util/List;Ltz2/v;)V", "Lhr/a$c;", "availabilityQueryState", "Lhr/e$b;", "mutationState", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: n62.b0 */
/* loaded from: classes19.dex */
public final class C53738b0 {

    /* compiled from: PostAncillaryMerchHubFooter.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.postancillary.PostAncillaryMerchHubFooterKt$PostAncillaryMerchHubFooter$2$1", m123675f = "PostAncillaryMerchHubFooter.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: n62.b0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f215297d;

        /* renamed from: e */
        public final /* synthetic */ FlightsPostPriceSummary f215298e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f215299f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(FlightsPostPriceSummary flightsPostPriceSummary, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f215298e = flightsPostPriceSummary;
            this.f215299f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f215298e, this.f215299f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f215297d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C53738b0.m168445q(this.f215298e.m113345e(), this.f215299f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: f */
    public static final void m168434f(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<FlightsMerchHubPriceSummaryQuery.Data>> state, @NotNull final ContextInput context, @NotNull final SnapshotStateMap<String, Boolean> dialogState, @NotNull final String tripId, @NotNull final C53785w0 postAncillaryViewModel, @NotNull final MerchHubFooterModel merchHubFooterModel, @NotNull final PostAncillaryErrorDialogButtonModel postAncillaryErrorDialogButtonModel, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dialogState, "dialogState");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(postAncillaryViewModel, "postAncillaryViewModel");
        Intrinsics.checkNotNullParameter(merchHubFooterModel, "merchHubFooterModel");
        Intrinsics.checkNotNullParameter(postAncillaryErrorDialogButtonModel, "postAncillaryErrorDialogButtonModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1959451332);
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
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(postAncillaryErrorDialogButtonModel) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i15) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1959451332, i15, -1, "com.eg.shareduicomponents.flights.postancillary.MerchHubFooter (PostAncillaryMerchHubFooter.kt:40)");
            }
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(postAncillaryViewModel.m168575v3(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            InterfaceC53426d3 interfaceC53426d3M242495c2 = C77246a.m242495c(postAncillaryViewModel.m168577x3(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            int i16 = i15;
            C53791z0.m168586e(state, context, dialogState, tripId, postAncillaryViewModel, merchHubFooterModel, interfaceC3048aMo12172C, 524286 & i15);
            AbstractC76863d<FlightsMerchandisingBookMutation.Data> abstractC76863dM168436h = m168436h(interfaceC53426d3M242495c2);
            int i17 = AbstractC76863d.f311893d;
            int i18 = i16 >> 12;
            int i19 = i18 & 112;
            C53760k.m168484c(abstractC76863dM168436h, merchHubFooterModel, postAncillaryViewModel, interfaceC3048aMo12172C, i17 | i19 | ((i16 >> 6) & 896));
            C53743d.m168453d(m168435g(interfaceC53426d3M242495c), merchHubFooterModel, postAncillaryErrorDialogButtonModel, interfaceC3048aMo12172C, i17 | i19 | (i18 & 896));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: n62.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53738b0.m168437i(state, context, dialogState, tripId, postAncillaryViewModel, merchHubFooterModel, postAncillaryErrorDialogButtonModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final AbstractC76863d<FlightsMerchHubAncillaryAvailabilityQuery.Data> m168435g(InterfaceC53426d3<? extends AbstractC76863d<FlightsMerchHubAncillaryAvailabilityQuery.Data>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: h */
    public static final AbstractC76863d<FlightsMerchandisingBookMutation.Data> m168436h(InterfaceC53426d3<? extends AbstractC76863d<FlightsMerchandisingBookMutation.Data>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: i */
    public static final Unit m168437i(InterfaceC53426d3 interfaceC53426d3, ContextInput contextInput, SnapshotStateMap snapshotStateMap, String str, C53785w0 c53785w0, MerchHubFooterModel merchHubFooterModel, PostAncillaryErrorDialogButtonModel postAncillaryErrorDialogButtonModel, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m168434f(interfaceC53426d3, contextInput, snapshotStateMap, str, c53785w0, merchHubFooterModel, postAncillaryErrorDialogButtonModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m168438j(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<FlightsMerchHubPriceSummaryQuery.Data>> state, @NotNull SnapshotStateMap<String, Boolean> snapshotStateMap, @NotNull final ContextInput context, @NotNull final String tripId, @NotNull final C53785w0 postAncillaryViewModel, @NotNull final MerchHubFooterModel merchHubFooterModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        FlightsMerchHubPriceSummaryQuery.FlightsMerchandising flightsMerchandising;
        FlightsMerchHubPriceSummaryQuery.PriceSummary priceSummary;
        final SnapshotStateMap<String, Boolean> dialogState = snapshotStateMap;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(dialogState, "dialogState");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(postAncillaryViewModel, "postAncillaryViewModel");
        Intrinsics.checkNotNullParameter(merchHubFooterModel, "merchHubFooterModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-235944995);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(dialogState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(context) ? 256 : 128;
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
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-235944995, i15, -1, "com.eg.shareduicomponents.flights.postancillary.MerchHubFooterComponent (PostAncillaryMerchHubFooter.kt:56)");
            }
            interfaceC3048aMo12172C.mo12271u(1849766264);
            boolean z14 = ((458752 & i15) == 131072) | ((i15 & 14) == 4);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: n62.w
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C53738b0.m168439k(merchHubFooterModel, state);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167429i((Function0) objMo12199O, interfaceC3048aMo12172C, 0);
            FlightsMerchHubPriceSummaryQuery.Data dataMo240752a = state.getValue().mo240752a();
            FlightsPostPriceSummary flightsPostPriceSummary = (dataMo240752a == null || (flightsMerchandising = dataMo240752a.getFlightsMerchandising()) == null || (priceSummary = flightsMerchandising.getPriceSummary()) == null) ? null : priceSummary.getFlightsPostPriceSummary();
            if (flightsPostPriceSummary != null) {
                p01 p01Var = p01.f197417j;
                AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                int i16 = i15;
                FlightsMerchHubAncillaryAvailabilityQuery flightsMerchHubAncillaryAvailabilityQuery = new FlightsMerchHubAncillaryAvailabilityQuery(new FlightsAncillaryCriteriaInput(null, null, null, companion.m146518b(EnumC51946zk.f207681j), p01Var, null, null, tripId, null, 359, null), context, companion.m146518b(flightsPostPriceSummary.m113348h()), null, 8, null);
                postAncillaryViewModel.m168570B3(new FlightsMerchandisingBookMutation(context, null, tripId, 2, null));
                interfaceC3048a2 = interfaceC3048aMo12172C;
                postAncillaryViewModel.m168578y3(C66892f0.m209699x(flightsMerchHubAncillaryAvailabilityQuery, null, false, false, interfaceC3048a2, 0, 14), C66892f0.m209693r(interfaceC3048a2, 0));
                m168441m(merchHubFooterModel, postAncillaryViewModel, flightsPostPriceSummary, flightsMerchHubAncillaryAvailabilityQuery, interfaceC3048a2, ((i16 >> 15) & 14) | ((i16 >> 9) & 112));
                dialogState = snapshotStateMap;
                C53791z0.m168584c(dialogState, flightsPostPriceSummary, interfaceC3048a2, (i16 >> 3) & 14);
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: n62.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53738b0.m168440l(state, dialogState, context, tripId, postAncillaryViewModel, merchHubFooterModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m168439k(MerchHubFooterModel merchHubFooterModel, InterfaceC53426d3 interfaceC53426d3) {
        FlightsMerchHubPriceSummaryQuery.FlightsMerchandising flightsMerchandising;
        Function1<FlightsMerchHubPriceSummaryQuery.PriceSummary, Unit> function1M186539c = merchHubFooterModel.m186539c();
        if (function1M186539c != null) {
            FlightsMerchHubPriceSummaryQuery.Data data = (FlightsMerchHubPriceSummaryQuery.Data) ((AbstractC76863d) interfaceC53426d3.getValue()).mo240752a();
            function1M186539c.invoke((data == null || (flightsMerchandising = data.getFlightsMerchandising()) == null) ? null : flightsMerchandising.getPriceSummary());
        }
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m168440l(InterfaceC53426d3 interfaceC53426d3, SnapshotStateMap snapshotStateMap, ContextInput contextInput, String str, C53785w0 c53785w0, MerchHubFooterModel merchHubFooterModel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m168438j(interfaceC53426d3, snapshotStateMap, contextInput, str, c53785w0, merchHubFooterModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m168441m(final MerchHubFooterModel merchHubFooterModel, final C53785w0 c53785w0, FlightsPostPriceSummary flightsPostPriceSummary, final FlightsMerchHubAncillaryAvailabilityQuery flightsMerchHubAncillaryAvailabilityQuery, InterfaceC3048a interfaceC3048a, final int i14) {
        MerchHubFooterModel merchHubFooterModel2;
        int i15;
        final InterfaceC74590v interfaceC74590v;
        final FlightsPostPriceSummary flightsPostPriceSummary2 = flightsPostPriceSummary;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1403340878);
        if ((i14 & 6) == 0) {
            merchHubFooterModel2 = merchHubFooterModel;
            i15 = (interfaceC3048aMo12172C.mo12268t(merchHubFooterModel2) ? 4 : 2) | i14;
        } else {
            merchHubFooterModel2 = merchHubFooterModel;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c53785w0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(flightsPostPriceSummary2) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(flightsMerchHubAncillaryAvailabilityQuery) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1403340878, i15, -1, "com.eg.shareduicomponents.flights.postancillary.PostAncillaryMerchHubFooter (PostAncillaryMerchHubFooter.kt:103)");
            }
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            String price = flightsPostPriceSummary2.getTripTotalDetails().getTripTotal().getPrice();
            String label = flightsPostPriceSummary2.getTripTotalDetails().getTripTotal().getLabel();
            Function0<Unit> function0M186541e = merchHubFooterModel2.m186541e();
            String displayAction = flightsPostPriceSummary2.getViewPriceSummary().getFlightsAction().getDisplayAction();
            String displayAction2 = flightsPostPriceSummary2.getButtonAction().getDisplayAction();
            interfaceC3048aMo12172C.mo12271u(696261310);
            boolean zMo12203Q = ((i15 & 14) == 4) | interfaceC3048aMo12172C.mo12203Q(c53785w0) | interfaceC3048aMo12172C.mo12203Q(flightsMerchHubAncillaryAvailabilityQuery) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(flightsPostPriceSummary2);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                interfaceC74590v = tracking;
                Function0 function0 = new Function0() { // from class: n62.y
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C53738b0.m168443o(c53785w0, flightsMerchHubAncillaryAvailabilityQuery, merchHubFooterModel, interfaceC74590v, flightsPostPriceSummary2);
                    }
                };
                flightsPostPriceSummary2 = flightsPostPriceSummary2;
                interfaceC3048aMo12172C.mo12187I(function0);
                objMo12199O = function0;
            } else {
                interfaceC74590v = tracking;
            }
            interfaceC3048aMo12172C.mo12262r();
            C53772q.m168517c(null, new PostAncillaryFooterModel(price, label, displayAction2, (Function0) objMo12199O, displayAction, function0M186541e), interfaceC3048aMo12172C, 0, 1);
            Boolean bool = Boolean.TRUE;
            interfaceC3048aMo12172C.mo12271u(696281455);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(flightsPostPriceSummary2) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new a(flightsPostPriceSummary2, interfaceC74590v, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(bool, (Function2) objMo12199O2, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: n62.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53738b0.m168442n(merchHubFooterModel, c53785w0, flightsPostPriceSummary2, flightsMerchHubAncillaryAvailabilityQuery, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m168442n(MerchHubFooterModel merchHubFooterModel, C53785w0 c53785w0, FlightsPostPriceSummary flightsPostPriceSummary, FlightsMerchHubAncillaryAvailabilityQuery flightsMerchHubAncillaryAvailabilityQuery, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m168441m(merchHubFooterModel, c53785w0, flightsPostPriceSummary, flightsMerchHubAncillaryAvailabilityQuery, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m168443o(C53785w0 c53785w0, FlightsMerchHubAncillaryAvailabilityQuery flightsMerchHubAncillaryAvailabilityQuery, MerchHubFooterModel merchHubFooterModel, InterfaceC74590v interfaceC74590v, FlightsPostPriceSummary flightsPostPriceSummary) {
        c53785w0.m168579z3(flightsMerchHubAncillaryAvailabilityQuery, merchHubFooterModel.m186537a(), interfaceC74590v);
        List<FlightsPostPriceSummary.ClientSideAnalyticsList> listM113367a = flightsPostPriceSummary.getButtonAction().m113367a();
        if (listM113367a != null) {
            Iterator<T> it = listM113367a.iterator();
            while (it.hasNext()) {
                C68042r.m213549l(interfaceC74590v, C57030a.m177846f(((FlightsPostPriceSummary.ClientSideAnalyticsList) it.next()).getClientSideMerchAnalyticsList(), null, 1, null));
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m168445q(List<FlightsPostPriceSummary.DisplayAnalytic> list, InterfaceC74590v interfaceC74590v) {
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                C68042r.m213549l(interfaceC74590v, ((FlightsPostPriceSummary.DisplayAnalytic) it.next()).getClientSideAnalytics());
            }
        }
    }
}
