package l32;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.foundation.lazy.C2079a0;
import androidx.compose.foundation.lazy.InterfaceC2135l;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expedia.flights.results.flexSearch.FlightsFlexSearchV2ConstantsKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import d52.C21272c;
import du3.C23268a;
import i93.C33930d;
import io.ably.lib.transport.Defaults;
import j93.EGDSTeamFlexGridAttributes;
import java.util.List;
import kotlin.C53473n2;
import kotlin.C53493s2;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import l32.C42949l;
import m32.C46136b;
import md0.vr0;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p026ap.FlightsFlexibleDiscoverySearchQuery;
import p159cp.FlightsFlexSearchResultCell;
import p367k1.C38596b;
import p367k1.InterfaceC38595a;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;
import p662v4.C77246a;
import p692w4.AbstractC78835a;
import p723x0.C81225c;
import p727x4.C81550a;
import p727x4.C81552c;
import rz2.C66903q;
import si2.C68779c;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: FlightsFlexSearchV2.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u000f\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001aG\u0010\u000f\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\u001a\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001aK\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a'\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a-\u0010\"\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\t2\u0006\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\t¢\u0006\u0004\b\"\u0010#\"\u0016\u0010&\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%\"\u0016\u0010(\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010%¨\u0006+²\u0006\u000e\u0010\u0012\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\f\u0010*\u001a\u00020)8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u001c\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ltz2/v;", "tracking", "", "x", "(Ltz2/v;Landroidx/compose/runtime/a;I)V", Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/runtime/a;I)V", "Lap/a$e;", "data", "", "titleAccessibility", "cheapestListingPrice", "Lkotlin/Function2;", "Ll32/a;", "flexItemAction", "p", "(Lap/a$e;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "", "Lj93/a;", "Lkotlin/Function1;", "dateItemClicked", "Lm32/b;", "viewModel", "i", "(ILjava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lm32/b;Landroidx/compose/runtime/a;I)V", "currentScrollPosition", "prevScrollPosition", "E", "(IILtz2/v;)V", "eventName", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, ProductTemplateFailureEventKeys.EVENT_TYPE, "D", "(Ltz2/v;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "leftScrollCounter", "b", "rightScrollCounter", "Landroidx/compose/foundation/lazy/LazyListState;", "state", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l32.l */
/* loaded from: classes19.dex */
public final class C42949l {

    /* renamed from: a */
    public static int f171199a;

    /* renamed from: b */
    public static int f171200b;

    /* compiled from: FlightsFlexSearchV2.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flexGrid.FlightsFlexSearchV2Kt$FlexGridList$1$1", m123675f = "FlightsFlexSearchV2.kt", m123676l = {139}, m123677m = "invokeSuspend")
    /* renamed from: l32.l$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f171201d;

        /* renamed from: e */
        public final /* synthetic */ LazyListState f171202e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f171203f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53434f1 f171204g;

        /* compiled from: FlightsFlexSearchV2.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: l32.l$a$a, reason: collision with other inner class name */
        public static final class C89897a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC74590v f171205d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53434f1 f171206e;

            public C89897a(InterfaceC74590v interfaceC74590v, InterfaceC53434f1 interfaceC53434f1) {
                this.f171205d = interfaceC74590v;
                this.f171206e = interfaceC53434f1;
            }

            /* renamed from: a */
            public final Object m135491a(int i14, Continuation<? super Unit> continuation) {
                C42949l.m135462E(i14, C42949l.m135473k(this.f171206e), this.f171205d);
                C42949l.m135474l(this.f171206e, i14);
                return Unit.f159932a;
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return m135491a(((Number) obj).intValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(LazyListState lazyListState, InterfaceC74590v interfaceC74590v, InterfaceC53434f1 interfaceC53434f1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f171202e = lazyListState;
            this.f171203f = interfaceC74590v;
            this.f171204g = interfaceC53434f1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: n */
        public static final int m135490n(LazyListState lazyListState) {
            return lazyListState.m7713o();
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f171202e, this.f171203f, this.f171204g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f171201d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                final LazyListState lazyListState = this.f171202e;
                InterfaceC5604i interfaceC5604iM167632s = C53493s2.m167632s(new Function0() { // from class: l32.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(C42949l.a.m135490n(lazyListState));
                    }
                });
                C89897a c89897a = new C89897a(this.f171203f, this.f171204g);
                this.f171201d = 1;
                if (interfaceC5604iM167632s.collect(c89897a, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsFlexSearchV2.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flexGrid.FlightsFlexSearchV2Kt$FlexGridList$2$1$1$1", m123675f = "FlightsFlexSearchV2.kt", m123676l = {160}, m123677m = "invokeSuspend")
    /* renamed from: l32.l$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f171207d;

        /* renamed from: e */
        public final /* synthetic */ C46136b f171208e;

        /* renamed from: f */
        public final /* synthetic */ int f171209f;

        /* renamed from: g */
        public final /* synthetic */ int f171210g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53426d3<LazyListState> f171211h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C46136b c46136b, int i14, int i15, InterfaceC53426d3<LazyListState> interfaceC53426d3, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f171208e = c46136b;
            this.f171209f = i14;
            this.f171210g = i15;
            this.f171211h = interfaceC53426d3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f171208e, this.f171209f, this.f171210g, this.f171211h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f171207d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f171208e.m145507q3();
                LazyListState lazyListStateM135472j = C42949l.m135472j(this.f171211h);
                int i15 = this.f171209f;
                int i16 = -this.f171210g;
                this.f171207d = 1;
                if (lazyListStateM135472j.m7701G(i15, i16, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsFlexSearchV2.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flexGrid.FlightsFlexSearchV2Kt$FlexGridList$2$1$2", m123675f = "FlightsFlexSearchV2.kt", m123676l = {162}, m123677m = "invokeSuspend")
    /* renamed from: l32.l$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f171212d;

        /* renamed from: e */
        public final /* synthetic */ int f171213e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<LazyListState> f171214f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i14, InterfaceC53426d3<LazyListState> interfaceC53426d3, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f171213e = i14;
            this.f171214f = interfaceC53426d3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f171213e, this.f171214f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f171212d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                LazyListState lazyListStateM135472j = C42949l.m135472j(this.f171214f);
                int i15 = this.f171213e;
                this.f171212d = 1;
                if (LazyListState.m7687H(lazyListStateM135472j, i15, 0, this, 2, null) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsFlexSearchV2.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flexGrid.FlightsFlexSearchV2Kt$FlightsFlexSearchV2$1$1", m123675f = "FlightsFlexSearchV2.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: l32.l$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f171215d;

        /* renamed from: e */
        public final /* synthetic */ C46136b f171216e;

        /* renamed from: f */
        public final /* synthetic */ FlightsFlexibleDiscoverySearchQuery.FlexibleSearch f171217f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f171218g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C46136b c46136b, FlightsFlexibleDiscoverySearchQuery.FlexibleSearch flexibleSearch, InterfaceC74590v interfaceC74590v, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f171216e = c46136b;
            this.f171217f = flexibleSearch;
            this.f171218g = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f171216e, this.f171217f, this.f171218g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f171215d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f171216e.m145509s3(this.f171217f, this.f171218g);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsFlexSearchV2.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flexGrid.FlightsFlexSearchV2Kt$TrackNetworkError$1$1", m123675f = "FlightsFlexSearchV2.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: l32.l$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f171219d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f171220e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC74590v interfaceC74590v, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f171220e = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f171220e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f171219d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC74590v.a.m234672f(this.f171220e, "FLT.SR.FlexibleSearch.Error.Network", FlightsFlexSearchV2ConstantsKt.BACKEND_ERROR_LINK_NAME, vr0.f205001h.getRawValue(), null, 8, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: D */
    public static final void m135461D(@NotNull InterfaceC74590v tracking, @NotNull String eventName, @NotNull String linkName, @NotNull String eventType) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(linkName, "linkName");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        InterfaceC74590v.a.m234672f(tracking, eventName, linkName, eventType, null, 8, null);
    }

    /* renamed from: E */
    public static final void m135462E(int i14, int i15, InterfaceC74590v interfaceC74590v) {
        if (i14 > i15 && f171200b == 0) {
            m135461D(interfaceC74590v, "FLT.FSR.FlexGrid.ScrollRight", "Right scroll on flex grid", vr0.f205001h.getRawValue());
            f171200b++;
            f171199a = 0;
        } else {
            if (i14 >= i15 || f171199a != 0) {
                return;
            }
            m135461D(interfaceC74590v, "FLT.FSR.FlexGrid.ScrollLeft", "Left scroll on flex grid", vr0.f205001h.getRawValue());
            f171199a++;
            f171200b = 0;
        }
    }

    @SuppressLint({"UnrememberedMutableState"})
    /* renamed from: i */
    public static final void m135471i(final int i14, @NotNull final List<EGDSTeamFlexGridAttributes> data, final String str, @NotNull final Function1<? super Integer, Unit> dateItemClicked, @NotNull final C46136b viewModel, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        String str2;
        InterfaceC3048a interfaceC3048a2;
        boolean z14;
        LazyListState lazyListState;
        int i17;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dateItemClicked, "dateItemClicked");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-966453233);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            str2 = str;
            i16 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        } else {
            str2 = str;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(dateItemClicked) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i18 = i16;
        if ((i18 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-966453233, i18, -1, "com.eg.shareduicomponents.flights.flexGrid.FlexGridList (FlightsFlexSearchV2.kt:121)");
            }
            final InterfaceC53426d3 interfaceC53426d3M242494b = C77246a.m242494b(viewModel.m145505o3(), new LazyListState(i14, 0), null, null, null, interfaceC3048aMo12172C, 0, 14);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            Object objMo12199O = interfaceC3048a2.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a2));
                interfaceC3048a2.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            final int iMo6765w1 = (int) ((InterfaceC42755d) interfaceC3048a2.mo12231e(C3448c1.m14926g())).mo6765w1(C42759h.m134762p(((Configuration) interfaceC3048a2.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenWidthDp));
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a2.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048a2.mo12271u(-26919070);
            Object objMo12199O2 = interfaceC3048a2.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53473n2.m167575a(0);
                interfaceC3048a2.mo12187I(objMo12199O2);
            }
            InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O2;
            interfaceC3048a2.mo12262r();
            LazyListState lazyListStateM7737c = C2079a0.m7737c(0, 0, interfaceC3048a2, 0, 3);
            interfaceC3048a2.mo12271u(-26915162);
            boolean zMo12268t = interfaceC3048a2.mo12268t(lazyListStateM7737c) | interfaceC3048a2.mo12203Q(tracking);
            Object objMo12199O3 = interfaceC3048a2.mo12199O();
            if (zMo12268t || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new a(lazyListStateM7737c, tracking, interfaceC53434f1, null);
                interfaceC3048a2.mo12187I(objMo12199O3);
            }
            interfaceC3048a2.mo12262r();
            C90423g0.m167427g(lazyListStateM7737c, (Function2) objMo12199O3, interfaceC3048a2, 0);
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "FlexSearchV2Loaded");
            interfaceC3048a2.mo12271u(-26898671);
            boolean zMo12203Q = ((i18 & 14) == 4) | interfaceC3048a2.mo12203Q(viewModel) | interfaceC3048a2.mo12268t(interfaceC53426d3M242494b) | interfaceC3048a2.mo12283y(iMo6765w1) | interfaceC3048a2.mo12203Q(coroutineScope);
            Object objMo12199O4 = interfaceC3048a2.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                z14 = false;
                lazyListState = lazyListStateM7737c;
                i17 = 2048;
                Function1 function1 = new Function1() { // from class: l32.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C42949l.m135475m(viewModel, coroutineScope, interfaceC53426d3M242494b, iMo6765w1, i14, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048a2.mo12187I(function1);
                objMo12199O4 = function1;
            } else {
                lazyListState = lazyListStateM7737c;
                i17 = 2048;
                z14 = false;
            }
            interfaceC3048a2.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(modifierM15206a, (Function1) objMo12199O4);
            interfaceC3048a2.mo12271u(-26877128);
            boolean z15 = (i18 & 7168) == i17 ? true : z14;
            Object objMo12199O5 = interfaceC3048a2.mo12199O();
            if (z15 || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function1() { // from class: l32.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C42949l.m135476n(dateItemClicked, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O5);
            }
            interfaceC3048a2.mo12262r();
            C33930d.m100899b(data, modifierM14150a, str2, i14, lazyListState, (Function1) objMo12199O5, interfaceC3048a2, ((i18 >> 3) & 14) | (i18 & 896) | ((i18 << 9) & 7168), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: l32.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C42949l.m135477o(i14, data, str, dateItemClicked, viewModel, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final LazyListState m135472j(InterfaceC53426d3<LazyListState> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: k */
    public static final int m135473k(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: l */
    public static final void m135474l(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: m */
    public static final Unit m135475m(C46136b c46136b, InterfaceC84103o0 interfaceC84103o0, InterfaceC53426d3 interfaceC53426d3, int i14, int i15, InterfaceC3348w interfaceC3348w) {
        InterfaceC84103o0 interfaceC84103o02;
        InterfaceC53426d3 interfaceC53426d32;
        int i16;
        Intrinsics.checkNotNullParameter(interfaceC3348w, "<unused var>");
        if (c46136b.getIsFirstLaunch()) {
            InterfaceC2135l interfaceC2135l = (InterfaceC2135l) CollectionsKt.m123365x0(m135472j(interfaceC53426d3).m7718t().mo7673h(), 0);
            if (interfaceC2135l != null) {
                interfaceC53426d32 = interfaceC53426d3;
                i16 = i15;
                b bVar = new b(c46136b, i16, (i14 - interfaceC2135l.getSize()) / 2, interfaceC53426d32, null);
                interfaceC84103o02 = interfaceC84103o0;
                if (C84086k.m264625d(interfaceC84103o02, null, null, bVar, 3, null) == null) {
                }
            } else {
                interfaceC84103o02 = interfaceC84103o0;
                interfaceC53426d32 = interfaceC53426d3;
                i16 = i15;
            }
            C84086k.m264625d(interfaceC84103o02, null, null, new c(i16, interfaceC53426d32, null), 3, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m135476n(Function1 function1, int i14) {
        function1.invoke(Integer.valueOf(i14));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m135477o(int i14, List list, String str, Function1 function1, C46136b c46136b, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m135471i(i14, list, str, function1, c46136b, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m135478p(@NotNull final FlightsFlexibleDiscoverySearchQuery.FlexibleSearch data, final String str, final String str2, @NotNull final Function2<? super Date, ? super Date, Unit> flexItemAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Object obj;
        int i16;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(flexItemAction, "flexItemAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-604995939);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(flexItemAction) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-604995939, i15, -1, "com.eg.shareduicomponents.flights.flexGrid.FlightsFlexSearchV2 (FlightsFlexSearchV2.kt:73)");
            }
            interfaceC3048aMo12172C.mo12197N(1729797275);
            InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, 6);
            if (interfaceC4101i1M258235a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C46136b.class), interfaceC4101i1M258235a, null, null, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048aMo12172C, 0, 0);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12221Z();
            C46136b c46136b = (C46136b) abstractC4086d1M258242e;
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            m135486x(tracking, interfaceC3048aMo12172C, 0);
            Boolean bool = Boolean.TRUE;
            interfaceC3048aMo12172C.mo12271u(393186675);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c46136b) | interfaceC3048aMo12172C.mo12203Q(data) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new d(c46136b, data, tracking, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(bool, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            final List list = (List) CollectionsKt.firstOrNull(data.getResultsGrid().m23777a());
            if (list != null) {
                interfaceC3048aMo12172C.mo12271u(844619495);
                boolean z14 = (i15 & 896) == 256;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = C42939b.m135457i(list, str2);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                Pair pair = (Pair) objMo12199O2;
                interfaceC3048aMo12172C.mo12262r();
                final int iIntValue = ((Number) pair.m122967a()).intValue();
                List list2 = (List) pair.m122968b();
                final InterfaceC38595a interfaceC38595a = (InterfaceC38595a) interfaceC3048aMo12172C.mo12231e(C3448c1.m14930k());
                Object[] objArr = new Object[0];
                interfaceC3048aMo12172C.mo12271u(844626203);
                boolean zMo12283y = interfaceC3048aMo12172C.mo12283y(iIntValue);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12283y || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: l32.d
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C42949l.m135480r(iIntValue);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                final InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O3, interfaceC3048aMo12172C, 0, 6);
                int iM135481s = m135481s(interfaceC53434f1);
                interfaceC3048aMo12172C.mo12271u(844633523);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC53434f1) | interfaceC3048aMo12172C.mo12203Q(list) | interfaceC3048aMo12172C.mo12203Q(tracking) | ((i15 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(interfaceC38595a);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    i16 = i15;
                    final int i17 = 0;
                    final int i18 = 1;
                    obj = new Function1() { // from class: l32.e
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return C42949l.m135479q(list, interfaceC38595a, interfaceC53434f1, tracking, i17, flexItemAction, i18, ((Integer) obj2).intValue());
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(obj);
                } else {
                    i16 = i15;
                    obj = objMo12199O4;
                }
                interfaceC3048aMo12172C.mo12262r();
                m135471i(iM135481s, list2, str, (Function1) obj, c46136b, interfaceC3048aMo12172C, (i16 << 3) & 896);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: l32.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C42949l.m135483u(data, str, str2, flexItemAction, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m135479q(List list, InterfaceC38595a interfaceC38595a, InterfaceC53434f1 interfaceC53434f1, InterfaceC74590v interfaceC74590v, int i14, Function2 function2, int i15, int i16) {
        FlightsFlexSearchResultCell flightsFlexSearchResultCell;
        m135482t(interfaceC53434f1, i16);
        FlightsFlexibleDiscoverySearchQuery.Result result = (FlightsFlexibleDiscoverySearchQuery.Result) CollectionsKt.m123365x0(list, i16);
        if (result != null && (flightsFlexSearchResultCell = result.getFlightsFlexSearchResultCell()) != null) {
            C21272c.m62467f(interfaceC74590v, flightsFlexSearchResultCell.getSelectAnalytics().getFlightsAnalytics(), vr0.f205000g);
            Date dateM135455g = C42939b.m135455g(flightsFlexSearchResultCell, i14);
            if (dateM135455g != null) {
                function2.invoke(dateM135455g, C42939b.m135455g(flightsFlexSearchResultCell, i15));
            }
        }
        interfaceC38595a.mo115458a(C38596b.INSTANCE.m115461a());
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final InterfaceC53434f1 m135480r(int i14) {
        return C53473n2.m167575a(i14);
    }

    /* renamed from: s */
    public static final int m135481s(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: t */
    public static final void m135482t(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: u */
    public static final Unit m135483u(FlightsFlexibleDiscoverySearchQuery.FlexibleSearch flexibleSearch, String str, String str2, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m135478p(flexibleSearch, str, str2, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m135484v(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1872896189);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1872896189, i14, -1, "com.eg.shareduicomponents.flights.flexGrid.HandleLoadingState (FlightsFlexSearchV2.kt:63)");
            }
            C33930d.m100898a(null, null, interfaceC3048aMo12172C, 0, 3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: l32.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C42949l.m135485w(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m135485w(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m135484v(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m135486x(@NotNull final InterfaceC74590v tracking, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1328825934);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tracking) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1328825934, i15, -1, "com.eg.shareduicomponents.flights.flexGrid.TrackNetworkError (FlightsFlexSearchV2.kt:42)");
            }
            if (!new C68779c((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).m214976e()) {
                Boolean bool = Boolean.TRUE;
                interfaceC3048aMo12172C.mo12271u(-365282071);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new e(tracking, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(bool, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: l32.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C42949l.m135487y(tracking, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m135487y(InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m135486x(interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
