package m02;

import android.content.Context;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import c02.AbstractC7318s;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.expediagroup.egds.components.core.composables.C18439k0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import fo.PersonalizedModuleListQuery;
import ge.EgdsBasicTab;
import ge.EgdsFilterPill;
import ge.EgdsPlainText;
import iz2.InterfaceC35841c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jo.DiscoveryCard;
import jo.DiscoveryItemsGroup;
import jo.DiscoveryMultiModule;
import jo.DiscoveryPersonalizedModuleList;
import jo.DiscoverySecondaryHeading;
import kd3.EGDSTab;
import ke.ClientSideAnalytics;
import kotlin.C53493s2;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.DiscoveryPersonalizedModuleListContextInput;
import md0.nh0;
import md3.AbstractC52073a;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p02.DiscoveryModuleProperties;
import p396l2.C42759h;
import p658v0.C76975c;
import p760y0.SnapshotStateMap;
import qr1.C62963h;
import re.IconFragment;
import rz2.C66892f0;
import rz2.C66903q;
import s02.C67006a;
import s30.TripsSaveItem;
import s72.C68042r;
import tv2.AbstractC74249l0;
import tv2.C74245j0;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import v02.C76988e;
import vj0.InterfaceC77835d;
import vq1.ScreenBorderRatio;
import vz2.AbstractC78634e;
import wt2.C80866a;
import wz2.EnumC81214a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zz1.DiscoveryCardsProperties;

/* compiled from: DiscoveryPersonalizedModuleList.kt */
@Metadata(m122959d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001ac\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001aY\u0010\u0017\u001a\u00020\u00112\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0016\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001aY\u0010\u001f\u001a\u00020\u00112\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u00072\b\b\u0002\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 \u001a[\u0010+\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u001b2\u001e\u0010&\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0#0\"2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020'2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00110)H\u0007¢\u0006\u0004\b+\u0010,\u001aI\u00101\u001a\u00020\u00112\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010-\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010.\u001a\u00020\u001b2\u0018\u00100\u001a\u0014\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00110/H\u0007¢\u0006\u0004\b1\u00102\u001a!\u00105\u001a\u00020\u00112\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u00104\u001a\u000203H\u0003¢\u0006\u0004\b5\u00106\u001aO\u0010@\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u00108\u001a\u0002072\b\u00109\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010;\u001a\u00020:2\b\b\u0002\u0010=\u001a\u00020<2\b\b\u0002\u0010?\u001a\u00020>¢\u0006\u0004\b@\u0010A¨\u0006C²\u0006\f\u0010B\u001a\u00020\t8\nX\u008a\u0084\u0002²\u0006&\u0010&\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0#0\"8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010!\u001a\u00020\u001b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Luz2/d;", "Lfo/e$b;", "state", "Lma/w0;", "", "tripId", "Liz2/c;", "forceRefresh", "Lwt2/a;", "intentLauncher", "Lzz1/w;", "cardsProperties", "Lp02/c;", "moduleProperties", "", "J", "(Landroidx/compose/ui/Modifier;Ln0/d3;Lma/w0;Liz2/c;Lwt2/a;Lzz1/w;Lp02/c;Landroidx/compose/runtime/a;II)V", "Ljo/e7;", "data", "componentName", "I", "(Landroidx/compose/ui/Modifier;Ljo/e7;Ljava/lang/String;Liz2/c;Lp02/c;Lzz1/w;Lwt2/a;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Ljo/w6;", "discoveryMultiModule", "", "singleItemsGroupIdentifier", "Ls02/a;", "viewModel", "q", "(Landroidx/compose/ui/Modifier;Ljo/w6;ILzz1/w;Lp02/c;Ljava/lang/String;Ljava/lang/String;Ls02/a;Landroidx/compose/runtime/a;II)V", "selectedId", "Lkotlin/Pair;", "", "Ljo/w6$a;", "Ljo/y5;", "pillsAndModules", "Landroidx/compose/foundation/ScrollState;", "scrollState", "Lkotlin/Function1;", "onSelectedIdChange", "B", "(ILkotlin/Pair;Lp02/c;Landroidx/compose/foundation/ScrollState;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "filters", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "Lkotlin/Function2;", "onClick", "F", "(Landroidx/compose/ui/Modifier;Ljava/util/List;ILkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Ljo/a8;", "secondaryHeading", "z", "(Landroidx/compose/ui/Modifier;Ljo/a8;Landroidx/compose/runtime/a;II)V", "Lmd0/mi0;", "personalizedContext", "orderId", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "R", "(Lzz1/w;Lmd0/mi0;Ljava/lang/String;Ljava/lang/String;Lwz2/a;Luz2/f;Lvz2/e;)V", "currentOnRefresh", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m02.u1 */
/* loaded from: classes19.dex */
public final class C45814u1 {

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: m02.u1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f184043d;

        /* renamed from: e */
        public /* synthetic */ Object f184044e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f184045f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f184046g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f184047h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f184048i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f184045f = interfaceC77835d;
            this.f184046g = coroutineContext;
            this.f184047h = function1;
            this.f184048i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f184045f, this.f184046g, this.f184047h, this.f184048i, continuation);
            aVar.f184044e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f184043d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f184044e;
            this.f184045f.subscribe(Reflection.m123839c(C74245j0.class), interfaceC84103o0, this.f184046g, this.f184047h, this.f184048i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DiscoveryPersonalizedModuleList.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.discovery.modules.DiscoveryPersonalizedModuleListKt$DisplayMode$2$1$1", m123675f = "DiscoveryPersonalizedModuleList.kt", m123676l = {321}, m123677m = "invokeSuspend")
    /* renamed from: m02.u1$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f184049d;

        /* renamed from: e */
        public final /* synthetic */ SnapshotStateMap<Integer, Integer> f184050e;

        /* renamed from: f */
        public final /* synthetic */ int f184051f;

        /* renamed from: g */
        public final /* synthetic */ ScrollState f184052g;

        /* renamed from: h */
        public final /* synthetic */ Function1<Integer, Unit> f184053h;

        /* renamed from: i */
        public final /* synthetic */ int f184054i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(SnapshotStateMap<Integer, Integer> snapshotStateMap, int i14, ScrollState scrollState, Function1<? super Integer, Unit> function1, int i15, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f184050e = snapshotStateMap;
            this.f184051f = i14;
            this.f184052g = scrollState;
            this.f184053h = function1;
            this.f184054i = i15;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f184050e, this.f184051f, this.f184052g, this.f184053h, this.f184054i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f184049d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f184050e.put(Boxing.m123672d(this.f184051f), Boxing.m123672d(this.f184052g.m6678j()));
                this.f184053h.invoke(Boxing.m123672d(this.f184054i));
                Integer num = this.f184050e.get(Boxing.m123672d(this.f184054i));
                ScrollState scrollState = this.f184052g;
                int iIntValue = num != null ? num.intValue() : 0;
                this.f184049d = 1;
                if (scrollState.m6679k(iIntValue, this) == objM68194g) {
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

    /* compiled from: DiscoveryPersonalizedModuleList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m02.u1$c */
    public static final class c implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<Integer, DiscoveryMultiModule.Filter, Unit> f184055d;

        /* renamed from: e */
        public final /* synthetic */ int f184056e;

        /* renamed from: f */
        public final /* synthetic */ DiscoveryMultiModule.Filter f184057f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC84103o0 f184058g;

        /* renamed from: h */
        public final /* synthetic */ LazyListState f184059h;

        /* compiled from: DiscoveryPersonalizedModuleList.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.discovery.modules.DiscoveryPersonalizedModuleListKt$MultiModuleFilterPills$1$1$1$1$1$1$1", m123675f = "DiscoveryPersonalizedModuleList.kt", m123676l = {377}, m123677m = "invokeSuspend")
        /* renamed from: m02.u1$c$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f184060d;

            /* renamed from: e */
            public final /* synthetic */ LazyListState f184061e;

            /* renamed from: f */
            public final /* synthetic */ int f184062f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(LazyListState lazyListState, int i14, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f184061e = lazyListState;
                this.f184062f = i14;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f184061e, this.f184062f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f184060d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    LazyListState lazyListState = this.f184061e;
                    int i15 = this.f184062f;
                    this.f184060d = 1;
                    if (LazyListState.m7693h(lazyListState, i15, 0, this, 2, null) == objM68194g) {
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

        /* JADX WARN: Multi-variable type inference failed */
        public c(Function2<? super Integer, ? super DiscoveryMultiModule.Filter, Unit> function2, int i14, DiscoveryMultiModule.Filter filter, InterfaceC84103o0 interfaceC84103o0, LazyListState lazyListState) {
            this.f184055d = function2;
            this.f184056e = i14;
            this.f184057f = filter;
            this.f184058g = interfaceC84103o0;
            this.f184059h = lazyListState;
        }

        /* renamed from: a */
        public final void m144337a() {
            this.f184055d.invoke(Integer.valueOf(this.f184056e), this.f184057f);
            C84086k.m264625d(this.f184058g, null, null, new a(this.f184059h, this.f184056e, null), 3, null);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m144337a();
            return Unit.f159932a;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: m02.u1$d */
    public static final class d extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ List f184063d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(List list) {
            super(1);
            this.f184063d = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Object invoke(int i14) {
            this.f184063d.get(i14);
            return null;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: m02.u1$e */
    public static final class e extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List f184064d;

        /* renamed from: e */
        public final /* synthetic */ int f184065e;

        /* renamed from: f */
        public final /* synthetic */ Function2 f184066f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC84103o0 f184067g;

        /* renamed from: h */
        public final /* synthetic */ LazyListState f184068h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(List list, int i14, Function2 function2, InterfaceC84103o0 interfaceC84103o0, LazyListState lazyListState) {
            super(4);
            this.f184064d = list;
            this.f184065e = i14;
            this.f184066f = function2;
            this.f184067g = interfaceC84103o0;
            this.f184068h = lazyListState;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            IconFragment iconFragment;
            if ((i15 & 6) == 0) {
                i16 = i15 | (interfaceC3048a.mo12268t(interfaceC2082c) ? 4 : 2);
            } else {
                i16 = i15;
            }
            if ((i15 & 48) == 0) {
                i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i16 & 147) == 146 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1091073711, i16, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
            }
            DiscoveryMultiModule.Filter filter = (DiscoveryMultiModule.Filter) this.f184064d.get(i14);
            interfaceC3048a.mo12271u(510596305);
            DiscoveryMultiModule.OnEGDSBasicPill onEGDSBasicPill = filter.getOnEGDSBasicPill();
            EgdsFilterPill egdsFilterPill = onEGDSBasicPill != null ? onEGDSBasicPill.getEgdsFilterPill() : null;
            interfaceC3048a.mo12271u(1679040012);
            if (egdsFilterPill != null) {
                String primary = egdsFilterPill.getPrimary();
                if (primary == null) {
                    primary = "";
                }
                String str = primary;
                boolean z14 = this.f184065e == i14;
                EgdsFilterPill.Icon icon = egdsFilterPill.getIcon();
                String token = (icon == null || (iconFragment = icon.getIconFragment()) == null) ? null : iconFragment.getToken();
                interfaceC3048a.mo12271u(1679053837);
                Integer numM195972m = token != null ? C62963h.m195972m(token, null, interfaceC3048a, 0, 1) : null;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-911426223);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.f184066f) | ((((i16 & 112) ^ 48) > 32 && interfaceC3048a.mo12283y(i14)) || (i16 & 48) == 32) | interfaceC3048a.mo12203Q(filter) | interfaceC3048a.mo12203Q(this.f184067g) | interfaceC3048a.mo12268t(this.f184068h);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new c(this.f184066f, i14, filter, this.f184067g, this.f184068h);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C18439k0.m46044c(str, z14, null, numM195972m, null, false, null, false, null, (Function0) objMo12199O, interfaceC3048a, 0, TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: DiscoveryPersonalizedModuleList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m02.u1$f */
    public static final class f implements Function3<PersonalizedModuleListQuery.PersonalizedModuleList, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC46506w0<String> f184069d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f184070e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC35841c f184071f;

        /* renamed from: g */
        public final /* synthetic */ DiscoveryModuleProperties f184072g;

        /* renamed from: h */
        public final /* synthetic */ DiscoveryCardsProperties f184073h;

        /* renamed from: i */
        public final /* synthetic */ C80866a f184074i;

        public f(AbstractC46506w0<String> abstractC46506w0, Modifier modifier, InterfaceC35841c interfaceC35841c, DiscoveryModuleProperties discoveryModuleProperties, DiscoveryCardsProperties discoveryCardsProperties, C80866a c80866a) {
            this.f184069d = abstractC46506w0;
            this.f184070e = modifier;
            this.f184071f = interfaceC35841c;
            this.f184072g = discoveryModuleProperties;
            this.f184073h = discoveryCardsProperties;
            this.f184074i = c80866a;
        }

        /* renamed from: a */
        public final void m144338a(PersonalizedModuleListQuery.PersonalizedModuleList data, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(data, "data");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1250289026, i14, -1, "com.eg.shareduicomponents.discovery.modules.PersonalizedModuleList.<anonymous> (DiscoveryPersonalizedModuleList.kt:107)");
            }
            C45814u1.m144300I(this.f184070e, data.getDiscoveryPersonalizedModuleList(), String.valueOf(this.f184069d.m146515a()), this.f184071f, this.f184072g, this.f184073h, this.f184074i, null, interfaceC3048a, ((ScreenBorderRatio.f320522e | AbstractC52073a.f208120e) << 15) | (C80866a.f334068b << 18), 128);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(PersonalizedModuleListQuery.PersonalizedModuleList personalizedModuleList, InterfaceC3048a interfaceC3048a, Integer num) {
            m144338a(personalizedModuleList, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DiscoveryPersonalizedModuleList.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.discovery.modules.DiscoveryPersonalizedModuleListKt$PersonalizedModuleList$6$1", m123675f = "DiscoveryPersonalizedModuleList.kt", m123676l = {153}, m123677m = "invokeSuspend")
    /* renamed from: m02.u1$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f184075d;

        /* renamed from: e */
        public final /* synthetic */ C67006a f184076e;

        /* renamed from: f */
        public final /* synthetic */ C80866a f184077f;

        /* renamed from: g */
        public final /* synthetic */ Context f184078g;

        /* compiled from: DiscoveryPersonalizedModuleList.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: m02.u1$g$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C80866a f184079d;

            /* renamed from: e */
            public final /* synthetic */ Context f184080e;

            public a(C80866a c80866a, Context context) {
                this.f184079d = c80866a;
                this.f184080e = context;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Pair<String, Boolean> pair, Continuation<? super Unit> continuation) {
                C80866a.m255859d(this.f184079d, this.f184080e, pair.m122970e(), pair.m122971f().booleanValue(), false, false, false, 32, null);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C67006a c67006a, C80866a c80866a, Context context, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f184076e = c67006a;
            this.f184077f = c80866a;
            this.f184078g = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f184076e, this.f184077f, this.f184078g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f184075d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<Pair<String, Boolean>> interfaceC5605i0M210063r3 = this.f184076e.m210063r3();
                a aVar = new a(this.f184077f, this.f184078g);
                this.f184075d = 1;
                if (interfaceC5605i0M210063r3.collect(aVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final Unit m144292A(Modifier modifier, DiscoverySecondaryHeading discoverySecondaryHeading, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m144336z(modifier, discoverySecondaryHeading, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m144293B(final int i14, @NotNull final Pair<? extends List<DiscoveryMultiModule.Filter>, ? extends List<DiscoveryItemsGroup>> pillsAndModules, @NotNull final DiscoveryModuleProperties moduleProperties, @NotNull final ScrollState scrollState, @NotNull final Function1<? super Integer, Unit> onSelectedIdChange, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        final Function1<? super Integer, Unit> function1;
        InterfaceC3048a interfaceC3048a2;
        ArrayList arrayList;
        EgdsBasicTab egdsBasicTab;
        Intrinsics.checkNotNullParameter(pillsAndModules, "pillsAndModules");
        Intrinsics.checkNotNullParameter(moduleProperties, "moduleProperties");
        Intrinsics.checkNotNullParameter(scrollState, "scrollState");
        Intrinsics.checkNotNullParameter(onSelectedIdChange, "onSelectedIdChange");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(447825157);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(pillsAndModules) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= (i15 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(moduleProperties) : interfaceC3048aMo12172C.mo12203Q(moduleProperties) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(scrollState) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onSelectedIdChange) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i17 = i16;
        if ((i17 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function1 = onSelectedIdChange;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(447825157, i17, -1, "com.eg.shareduicomponents.discovery.modules.DisplayMode (DiscoveryPersonalizedModuleList.kt:305)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            interfaceC3048aMo12172C.mo12271u(1329850186);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53493s2.m167621h();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final SnapshotStateMap snapshotStateMap = (SnapshotStateMap) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            DiscoveryMultiModule.Filter filter = (DiscoveryMultiModule.Filter) CollectionsKt.firstOrNull(pillsAndModules.m122970e());
            if ((filter != null ? filter.getOnEGDSBasicTab() : null) != null) {
                interfaceC3048aMo12172C.mo12271u(-1724173414);
                Modifier modifierM7352o = C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "PersonalizedModuleListWithTabs"), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null);
                List<DiscoveryMultiModule.Filter> listM122970e = pillsAndModules.m122970e();
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM122970e, 10));
                Iterator<T> it = listM122970e.iterator();
                while (it.hasNext()) {
                    DiscoveryMultiModule.OnEGDSBasicTab onEGDSBasicTab = ((DiscoveryMultiModule.Filter) it.next()).getOnEGDSBasicTab();
                    String label = (onEGDSBasicTab == null || (egdsBasicTab = onEGDSBasicTab.getEgdsBasicTab()) == null) ? null : egdsBasicTab.getLabel();
                    if (label == null) {
                        label = "";
                    }
                    arrayList2.add(new EGDSTab(label, false, 2, null));
                }
                C42759h horizontalPadding = moduleProperties.getHorizontalPadding();
                interfaceC3048aMo12172C.mo12271u(1329886490);
                float fM48461s5 = horizontalPadding == null ? C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b) : horizontalPadding.m134769v();
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(1329862291);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(coroutineScope) | ((i17 & 14) == 4) | ((i17 & 7168) == 2048) | ((i17 & 57344) == 16384) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(pillsAndModules);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    arrayList = arrayList2;
                    Function1 function12 = new Function1() { // from class: m02.f1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C45814u1.m144294C(coroutineScope, tracking, pillsAndModules, snapshotStateMap, i14, scrollState, onSelectedIdChange, ((Integer) obj).intValue());
                        }
                    };
                    function1 = onSelectedIdChange;
                    interfaceC3048aMo12172C.mo12187I(function12);
                    objMo12199O3 = function12;
                } else {
                    function1 = onSelectedIdChange;
                    arrayList = arrayList2;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C76988e.m241345e(modifierM7352o, arrayList, i14, fM48461s5, (Function1) objMo12199O3, interfaceC3048a2, (i17 << 6) & 896);
                interfaceC3048a2.mo12262r();
            } else {
                function1 = onSelectedIdChange;
                interfaceC3048aMo12172C.mo12271u(-1723096660);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                C42759h horizontalPadding2 = moduleProperties.getHorizontalPadding();
                interfaceC3048aMo12172C.mo12271u(1329893050);
                float fM48461s52 = horizontalPadding2 == null ? C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b) : horizontalPadding2.m134769v();
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7350m(companion2, fM48461s52, 0.0f, 2, null), "PersonalizedModuleListWithPills");
                List<DiscoveryMultiModule.Filter> listM122970e2 = pillsAndModules.m122970e();
                interfaceC3048aMo12172C.mo12271u(1329900681);
                boolean zMo12203Q2 = ((i17 & 57344) == 16384) | interfaceC3048aMo12172C.mo12203Q(tracking);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new Function2() { // from class: m02.g1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C45814u1.m144295D(function1, tracking, ((Integer) obj).intValue(), (DiscoveryMultiModule.Filter) obj2);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                m144297F(modifierM15206a, listM122970e2, i14, (Function2) objMo12199O4, interfaceC3048aMo12172C, (i17 << 6) & 896, 0);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC3048a2.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final Function1<? super Integer, Unit> function13 = function1;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: m02.h1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45814u1.m144296E(i14, pillsAndModules, moduleProperties, scrollState, function13, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m144294C(InterfaceC84103o0 interfaceC84103o0, InterfaceC74590v interfaceC74590v, Pair pair, SnapshotStateMap snapshotStateMap, int i14, ScrollState scrollState, Function1 function1, int i15) {
        DiscoveryMultiModule.OnEGDSBasicTab onEGDSBasicTab;
        EgdsBasicTab egdsBasicTab;
        EgdsBasicTab.ClickAnalytics clickAnalytics;
        C84086k.m264625d(interfaceC84103o0, null, null, new b(snapshotStateMap, i14, scrollState, function1, i15, null), 3, null);
        DiscoveryMultiModule.Filter filter = (DiscoveryMultiModule.Filter) CollectionsKt.m123365x0((List) pair.m122970e(), i15);
        ClientSideAnalytics clientSideAnalytics = null;
        if (filter != null && (onEGDSBasicTab = filter.getOnEGDSBasicTab()) != null && (egdsBasicTab = onEGDSBasicTab.getEgdsBasicTab()) != null && (clickAnalytics = egdsBasicTab.getClickAnalytics()) != null) {
            clientSideAnalytics = clickAnalytics.getClientSideAnalytics();
        }
        C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m144295D(Function1 function1, InterfaceC74590v interfaceC74590v, int i14, DiscoveryMultiModule.Filter filter) {
        EgdsFilterPill egdsFilterPill;
        EgdsFilterPill.SelectAnalytics selectAnalytics;
        Intrinsics.checkNotNullParameter(filter, "filter");
        function1.invoke(Integer.valueOf(i14));
        DiscoveryMultiModule.OnEGDSBasicPill onEGDSBasicPill = filter.getOnEGDSBasicPill();
        C68042r.m213549l(interfaceC74590v, (onEGDSBasicPill == null || (egdsFilterPill = onEGDSBasicPill.getEgdsFilterPill()) == null || (selectAnalytics = egdsFilterPill.getSelectAnalytics()) == null) ? null : selectAnalytics.getClientSideAnalytics());
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m144296E(int i14, Pair pair, DiscoveryModuleProperties discoveryModuleProperties, ScrollState scrollState, Function1 function1, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m144293B(i14, pair, discoveryModuleProperties, scrollState, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m144297F(androidx.compose.p019ui.Modifier r22, @org.jetbrains.annotations.NotNull final java.util.List<jo.DiscoveryMultiModule.Filter> r23, final int r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super jo.DiscoveryMultiModule.Filter, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m02.C45814u1.m144297F(androidx.compose.ui.Modifier, java.util.List, int, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: G */
    public static final Unit m144298G(List list, int i14, Function2 function2, InterfaceC84103o0 interfaceC84103o0, LazyListState lazyListState, InterfaceC2252x LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        LazyRow.mo7967j(list.size(), null, new d(list), C76975c.m241306c(-1091073711, true, new e(list, i14, function2, interfaceC84103o0, lazyListState)));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m144299H(Modifier modifier, List list, int i14, Function2 function2, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m144297F(modifier, list, i14, function2, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:208:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0107  */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m144300I(androidx.compose.p019ui.Modifier r25, @org.jetbrains.annotations.NotNull final jo.DiscoveryPersonalizedModuleList r26, java.lang.String r27, iz2.InterfaceC35841c r28, @org.jetbrains.annotations.NotNull final p02.DiscoveryModuleProperties r29, @org.jetbrains.annotations.NotNull final zz1.DiscoveryCardsProperties r30, @org.jetbrains.annotations.NotNull final wt2.C80866a r31, java.lang.String r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 1148
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m02.C45814u1.m144300I(androidx.compose.ui.Modifier, jo.e7, java.lang.String, iz2.c, p02.c, zz1.w, wt2.a, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00a9  */
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m144301J(androidx.compose.p019ui.Modifier r18, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<fo.PersonalizedModuleListQuery.Data>> r19, ma.AbstractC46506w0<java.lang.String> r20, iz2.InterfaceC35841c r21, wt2.C80866a r22, @org.jetbrains.annotations.NotNull final zz1.DiscoveryCardsProperties r23, @org.jetbrains.annotations.NotNull final p02.DiscoveryModuleProperties r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 517
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m02.C45814u1.m144301J(androidx.compose.ui.Modifier, n0.d3, ma.w0, iz2.c, wt2.a, zz1.w, p02.c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: K */
    public static final PersonalizedModuleListQuery.PersonalizedModuleList m144302K(AbstractC76863d.Success DiscoveryEGResultHandler) {
        Intrinsics.checkNotNullParameter(DiscoveryEGResultHandler, "$this$DiscoveryEGResultHandler");
        return ((PersonalizedModuleListQuery.Data) DiscoveryEGResultHandler.mo240752a()).getPersonalizedModuleList();
    }

    /* renamed from: L */
    public static final Unit m144303L(C67006a c67006a, AbstractC7318s action) {
        Intrinsics.checkNotNullParameter(action, "action");
        c67006a.m210064s3(action);
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m144304M(Modifier modifier, DiscoveryPersonalizedModuleList discoveryPersonalizedModuleList, String str, InterfaceC35841c interfaceC35841c, DiscoveryModuleProperties discoveryModuleProperties, DiscoveryCardsProperties discoveryCardsProperties, C80866a c80866a, String str2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m144300I(modifier, discoveryPersonalizedModuleList, str, interfaceC35841c, discoveryModuleProperties, discoveryCardsProperties, c80866a, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final List m144305N(PersonalizedModuleListQuery.PersonalizedModuleList DiscoveryEGResultHandler) {
        Intrinsics.checkNotNullParameter(DiscoveryEGResultHandler, "$this$DiscoveryEGResultHandler");
        return DiscoveryEGResultHandler.getDiscoveryPersonalizedModuleList().m111824c();
    }

    /* renamed from: O */
    public static final Unit m144306O(Modifier modifier, InterfaceC53426d3 interfaceC53426d3, AbstractC46506w0 abstractC46506w0, InterfaceC35841c interfaceC35841c, C80866a c80866a, DiscoveryCardsProperties discoveryCardsProperties, DiscoveryModuleProperties discoveryModuleProperties, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m144301J(modifier, interfaceC53426d3, abstractC46506w0, interfaceC35841c, c80866a, discoveryCardsProperties, discoveryModuleProperties, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final InterfaceC35841c m144307P(InterfaceC53426d3<? extends InterfaceC35841c> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: Q */
    public static final Unit m144308Q(InterfaceC53426d3 interfaceC53426d3, AbstractC74249l0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m144307P(interfaceC53426d3).invoke(EnumC76865f.f311913e);
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final void m144309R(@NotNull DiscoveryCardsProperties cardsProperties, @NotNull DiscoveryPersonalizedModuleListContextInput personalizedContext, String str, String str2, @NotNull EnumC81214a cacheStrategy, @NotNull EnumC76865f fetchStrategy, @NotNull AbstractC78634e batching) {
        Intrinsics.checkNotNullParameter(cardsProperties, "cardsProperties");
        Intrinsics.checkNotNullParameter(personalizedContext, "personalizedContext");
        Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
        Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
        Intrinsics.checkNotNullParameter(batching, "batching");
        nh0 contentSize = cardsProperties.getContentSize();
        ContextInput contextInput = C66892f0.m209689n().contextInput();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        C66892f0.m209688m(batching, false, false, 6, null).mo241L2(new PersonalizedModuleListQuery(contentSize, contextInput, personalizedContext, companion.m146519c(str), companion.m146519c(str2)), cacheStrategy, fetchStrategy, true);
    }

    /* renamed from: S */
    public static /* synthetic */ void m144310S(DiscoveryCardsProperties discoveryCardsProperties, DiscoveryPersonalizedModuleListContextInput discoveryPersonalizedModuleListContextInput, String str, String str2, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, int i14, Object obj) {
        if ((i14 & 16) != 0) {
            enumC81214a = EnumC81214a.f335356f;
        }
        EnumC81214a enumC81214a2 = enumC81214a;
        if ((i14 & 32) != 0) {
            enumC76865f = EnumC76865f.f311913e;
        }
        EnumC76865f enumC76865f2 = enumC76865f;
        if ((i14 & 64) != 0) {
            abstractC78634e = AbstractC78634e.b.f322201b;
        }
        m144309R(discoveryCardsProperties, discoveryPersonalizedModuleListContextInput, str, str2, enumC81214a2, enumC76865f2, abstractC78634e);
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x05c1  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x05ce  */
    /* JADX WARN: Removed duplicated region for block: B:245:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0124  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m144327q(androidx.compose.p019ui.Modifier r28, @org.jetbrains.annotations.NotNull final jo.DiscoveryMultiModule r29, final int r30, @org.jetbrains.annotations.NotNull final zz1.DiscoveryCardsProperties r31, @org.jetbrains.annotations.NotNull final p02.DiscoveryModuleProperties r32, java.lang.String r33, java.lang.String r34, s02.C67006a r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38) {
        /*
            Method dump skipped, instructions count: 1507
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m02.C45814u1.m144327q(androidx.compose.ui.Modifier, jo.w6, int, zz1.w, p02.c, java.lang.String, java.lang.String, s02.a, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: r */
    public static final Pair<List<DiscoveryMultiModule.Filter>, List<DiscoveryItemsGroup>> m144328r(InterfaceC53449i1<Pair<List<DiscoveryMultiModule.Filter>, List<DiscoveryItemsGroup>>> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: s */
    public static final void m144329s(InterfaceC53449i1<Pair<List<DiscoveryMultiModule.Filter>, List<DiscoveryItemsGroup>>> interfaceC53449i1, Pair<? extends List<DiscoveryMultiModule.Filter>, ? extends List<DiscoveryItemsGroup>> pair) {
        interfaceC53449i1.setValue(pair);
    }

    /* renamed from: t */
    public static final int m144330t(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: u */
    public static final void m144331u(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: v */
    public static final Unit m144332v(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, C67006a c67006a, C74245j0 signal) {
        DiscoveryCard.OnGenericDiscoveryCard onGenericDiscoveryCard;
        DiscoveryCard.TripSaveItem tripSaveItem;
        TripsSaveItem tripsSaveItem;
        Intrinsics.checkNotNullParameter(signal, "signal");
        List<DiscoveryItemsGroup.Card> listM112619c = m144328r(interfaceC53449i1).m122971f().get(m144330t(interfaceC53449i12)).m112619c();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM112619c.iterator();
        while (true) {
            String itemId = null;
            if (!it.hasNext()) {
                break;
            }
            DiscoveryCard discoveryCard = ((DiscoveryItemsGroup.Card) it.next()).getDiscoveryCard();
            if (discoveryCard != null && (onGenericDiscoveryCard = discoveryCard.getOnGenericDiscoveryCard()) != null && (tripSaveItem = onGenericDiscoveryCard.getTripSaveItem()) != null && (tripsSaveItem = tripSaveItem.getTripsSaveItem()) != null) {
                itemId = tripsSaveItem.getItemId();
            }
            if (itemId != null) {
                arrayList.add(itemId);
            }
        }
        if (arrayList.contains(signal.getPayload().getItemId())) {
            Pair<List<DiscoveryMultiModule.Filter>, List<DiscoveryItemsGroup>> pairM144328r = m144328r(interfaceC53449i1);
            List<DiscoveryItemsGroup> listM122971f = m144328r(interfaceC53449i1).m122971f();
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM122971f, 10));
            int i14 = 0;
            for (Object obj : listM122971f) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                arrayList2.add(c67006a.m210065t3(i14, m144330t(interfaceC53449i12), signal, (DiscoveryItemsGroup) obj));
                i14 = i15;
            }
            m144329s(interfaceC53449i1, Pair.m122966d(pairM144328r, null, arrayList2, 1, null));
        }
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m144333w(InterfaceC53449i1 interfaceC53449i1, int i14) {
        m144331u(interfaceC53449i1, i14);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m144334x(C67006a c67006a, AbstractC7318s action) {
        Intrinsics.checkNotNullParameter(action, "action");
        c67006a.m210064s3(action);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m144335y(Modifier modifier, DiscoveryMultiModule discoveryMultiModule, int i14, DiscoveryCardsProperties discoveryCardsProperties, DiscoveryModuleProperties discoveryModuleProperties, String str, String str2, C67006a c67006a, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m144327q(modifier, discoveryMultiModule, i14, discoveryCardsProperties, discoveryModuleProperties, str, str2, c67006a, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m144336z(Modifier modifier, final DiscoverySecondaryHeading discoverySecondaryHeading, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        final Modifier modifier2;
        int i16;
        Modifier modifier3;
        EgdsPlainText egdsPlainText;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1316359980);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(discoverySecondaryHeading) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1316359980, i16, -1, "com.eg.shareduicomponents.discovery.modules.DiscoverySecondaryHeading (DiscoveryPersonalizedModuleList.kt:390)");
            }
            DiscoverySecondaryHeading.OnEGDSPlainText onEGDSPlainText = discoverySecondaryHeading.getOnEGDSPlainText();
            String text = (onEGDSPlainText == null || (egdsPlainText = onEGDSPlainText.getEgdsPlainText()) == null) ? null : egdsPlainText.getText();
            if (text == null) {
                modifier3 = modifier4;
            } else {
                AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, 0, null, 15, null);
                int i18 = (AbstractC52073a.c.f208127f << 3) | ((i16 << 6) & 896);
                modifier3 = modifier4;
                C18465v0.m46468a(text, cVar, modifier3, 0, 0, null, interfaceC3048aMo12172C, i18, 56);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: m02.i1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45814u1.m144292A(modifier2, discoverySecondaryHeading, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
