package lv2;

import a03.InterfaceC0087n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.destination.besttimetogo.C9189m1;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import du3.C23268a;
import hc0.SharedUIAndroid_DestinationGuideQuery;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jc0.TripsUIDestinationGuidePrimer;
import jc0.TripsUIDestinationGuidePrimerBestTimeToGoComponent;
import jc0.TripsUIDestinationGuidePrimerComponent;
import jc0.TripsUIDestinationGuidePrimerHeadingComponent;
import jc0.TripsUIDestinationGuidePrimerNeighborhoodComponent;
import jc0.TripsUIDestinationGuidePrimerRecommendationsComponent;
import jc0.TripsUIDestinationGuidePrimerThingsToDoComponent;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C63429l0;
import kotlin.DestinationShareData;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ly1.EnumC45615c;
import ly1.InterfaceC45644m0;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.TravelGuidePageContextInput;
import md0.bm2;
import md0.uf0;
import md0.z04;
import org.jetbrains.annotations.NotNull;
import rz2.C66892f0;
import tv2.AbstractC74249l0;
import tv2.C74231c0;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vv2.C78447g;
import vy1.C78589s0;
import vz2.AbstractC78634e;
import wt2.InterfaceC80867b;
import wt2.InterfaceC80868c;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;
import xy1.C84369h1;
import yy1.C86360c0;

/* compiled from: TripsPrimerDestinationGuide.kt */
@Metadata(m122959d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a¡\u0001\u0010\u0016\u001a\u00020\u00122\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a+\u0010\u001a\u001a\u00020\u00122\b\b\u0002\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a%\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001aC\u0010!\u001a\u00020 2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007H\u0003¢\u0006\u0004\b!\u0010\"\u001aA\u0010)\u001a\u00020\u00122\b\b\u0002\u0010\u0019\u001a\u00020\u00182\u0012\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0$0#2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u00120&H\u0001¢\u0006\u0004\b)\u0010*\u001a)\u0010.\u001a\u00020\u00122\b\b\u0002\u0010\u0019\u001a\u00020\u00182\u0006\u0010,\u001a\u00020+2\u0006\u0010(\u001a\u00020-H\u0003¢\u0006\u0004\b.\u0010/\u001a)\u00102\u001a\u00020\u00122\b\b\u0002\u0010\u0019\u001a\u00020\u00182\u0006\u00101\u001a\u0002002\u0006\u0010(\u001a\u00020-H\u0007¢\u0006\u0004\b2\u00103\u001a\u0017\u00105\u001a\u00020\u00122\u0006\u00101\u001a\u000204H\u0007¢\u0006\u0004\b5\u00106\u001a\u001f\u00108\u001a\u00020\u00122\u0006\u00101\u001a\u0002072\u0006\u0010(\u001a\u00020-H\u0007¢\u0006\u0004\b8\u00109\u001a\u001f\u0010;\u001a\u00020\u00122\u0006\u00101\u001a\u00020:2\u0006\u0010(\u001a\u00020-H\u0003¢\u0006\u0004\b;\u0010<\u001a\u001f\u0010>\u001a\u00020\u00122\u0006\u00101\u001a\u00020=2\u0006\u0010(\u001a\u00020-H\u0003¢\u0006\u0004\b>\u0010?\u001a\u0013\u0010A\u001a\u00020@*\u00020\u0002H\u0002¢\u0006\u0004\bA\u0010B\u001a\u0013\u0010D\u001a\u00020C*\u00020\u0002H\u0002¢\u0006\u0004\bD\u0010E\u001aC\u0010F\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\bF\u0010G¨\u0006I²\u0006\u0016\u0010H\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00078\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lmd0/u40;", "context", "", "tripId", "destinationContext", "Lmd0/z04;", "tripsScreen", "", C20314k.a.f69535g, "launchedEffectKey", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "viewModelKey", "Lvz2/e;", "batching", "Lkotlin/Function0;", "", "onStart", "onComplete", "onError", "D", "(Lmd0/u40;Ljava/lang/String;Ljava/lang/String;Lmd0/z04;Ljava/util/List;Ljava/lang/String;Lwz2/a;Luz2/f;Ljava/lang/String;Lvz2/e;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)V", "Landroidx/compose/ui/Modifier;", "modifier", "L", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lvz2/e;Landroidx/compose/runtime/a;II)V", "La03/n;", "Lhc0/a$b;", "Q", "(Lvz2/e;Ljava/lang/String;Landroidx/compose/runtime/a;I)La03/n;", "Lhc0/a;", "P", "(Lmd0/u40;Lmd0/z04;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Landroidx/compose/runtime/a;II)Lhc0/a;", "Ln0/d3;", "Luz2/d;", "state", "Lkotlin/Function1;", "Lwt2/c;", "navigationAction", "B", "(Landroidx/compose/ui/Modifier;Ln0/d3;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ljc0/t;", "fragments", "Lly1/m0;", "q", "(Landroidx/compose/ui/Modifier;Ljc0/t;Lly1/m0;Landroidx/compose/runtime/a;II)V", "Ljc0/b0;", "primer", Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/ui/Modifier;Ljc0/b0;Lly1/m0;Landroidx/compose/runtime/a;II)V", "Ljc0/v;", "s", "(Ljc0/v;Landroidx/compose/runtime/a;I)V", "Ljc0/d0;", "z", "(Ljc0/d0;Lly1/m0;Landroidx/compose/runtime/a;I)V", "Ljc0/r;", "o", "(Ljc0/r;Lly1/m0;Landroidx/compose/runtime/a;I)V", "Ljc0/z;", "x", "(Ljc0/z;Lly1/m0;Landroidx/compose/runtime/a;I)V", "Lmd0/uf0;", "S", "(Ljava/lang/String;)Lmd0/uf0;", "Lmd0/bm2;", "R", "(Ljava/lang/String;)Lmd0/bm2;", "N", "(Lmd0/z04;Ljava/lang/String;Ljava/lang/String;Lwz2/a;Luz2/f;Lvz2/e;)V", "currentTags", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lv2.p */
/* loaded from: classes2.dex */
public final class C45448p {

    /* compiled from: TripsPrimerDestinationGuide.kt */
    @Metadata(m122959d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"lv2/p$a", "Lly1/m0;", "Lly1/c;", "target", "", "uri", "", "onLinkClicked", "(Lly1/c;Ljava/lang/String;)V", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lv2.p$a */
    public static final class a implements InterfaceC45644m0 {

        /* renamed from: a */
        public final /* synthetic */ Function1<InterfaceC80868c, Unit> f182592a;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super InterfaceC80868c, Unit> function1) {
            this.f182592a = function1;
        }

        @Override // ly1.InterfaceC45644m0
        public void onLinkClicked(EnumC45615c target, String uri) {
            Intrinsics.checkNotNullParameter(target, "target");
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.f182592a.invoke(new InterfaceC80868c.e(uri, target == EnumC45615c.f183200e, false, false, false, 28, null));
        }
    }

    /* compiled from: TripsPrimerDestinationGuide.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.primers.destinationGuide.TripsPrimerDestinationGuideKt$TripsPrimerDestinationGuideData$5$1", m123675f = "TripsPrimerDestinationGuide.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: lv2.p$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f182593d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<SharedUIAndroid_DestinationGuideQuery.Data> f182594e;

        /* renamed from: f */
        public final /* synthetic */ SharedUIAndroid_DestinationGuideQuery f182595f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f182596g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f182597h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC0087n<SharedUIAndroid_DestinationGuideQuery.Data> interfaceC0087n, SharedUIAndroid_DestinationGuideQuery sharedUIAndroid_DestinationGuideQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f182594e = interfaceC0087n;
            this.f182595f = sharedUIAndroid_DestinationGuideQuery;
            this.f182596g = enumC81214a;
            this.f182597h = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f182594e, this.f182595f, this.f182596g, this.f182597h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f182593d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f182594e.mo241L2(this.f182595f, this.f182596g, this.f182597h, true);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsPrimerDestinationGuide.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lv2.p$c */
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<InterfaceC80868c, Unit> {
        public c(Object obj) {
            super(1, obj, InterfaceC80867b.class, "navigate", "navigate(Lcom/eg/shareduicomponents/trips/common/navigation/TripsNavigationAction;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC80868c interfaceC80868c) {
            invoke2(interfaceC80868c);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(InterfaceC80868c p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            ((InterfaceC80867b) this.receiver).navigate(p04);
        }
    }

    /* renamed from: A */
    public static final Unit m143248A(TripsUIDestinationGuidePrimerThingsToDoComponent tripsUIDestinationGuidePrimerThingsToDoComponent, InterfaceC45644m0 interfaceC45644m0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m143292z(tripsUIDestinationGuidePrimerThingsToDoComponent, interfaceC45644m0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m143249B(Modifier modifier, @NotNull final InterfaceC53426d3<? extends AbstractC76863d<SharedUIAndroid_DestinationGuideQuery.Data>> state, @NotNull final Function1<? super InterfaceC80868c, Unit> navigationAction, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        SharedUIAndroid_DestinationGuideQuery.TripsPrimer tripsPrimer;
        SharedUIAndroid_DestinationGuideQuery.DestinationGuide destinationGuide;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(navigationAction, "navigationAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2038096953);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(state) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(navigationAction) ? 256 : 128;
        }
        int i18 = i16;
        if ((i18 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(2038096953, i18, -1, "com.eg.shareduicomponents.trips.primers.destinationGuide.TripsPrimerDestinationGuide (TripsPrimerDestinationGuide.kt:151)");
            }
            C78447g.m246320g(state, "SharedUIAndroid_DestinationGuideQuery", null, interfaceC3048aMo12172C, ((i18 >> 3) & 14) | 48, 4);
            AbstractC76863d<SharedUIAndroid_DestinationGuideQuery.Data> value = state.getValue();
            SharedUIAndroid_DestinationGuideQuery.Data dataMo240752a = value.mo240752a();
            TripsUIDestinationGuidePrimer tripsUIDestinationGuidePrimer = (dataMo240752a == null || (tripsPrimer = dataMo240752a.getTripsPrimer()) == null || (destinationGuide = tripsPrimer.getDestinationGuide()) == null) ? null : destinationGuide.getTripsUIDestinationGuidePrimer();
            interfaceC3048aMo12172C.mo12271u(1116556572);
            if ((value instanceof AbstractC76863d.Success) && tripsUIDestinationGuidePrimer != null) {
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "TripsPrimerDestinationGuide_DestinationGuide");
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2044s c2044s = C2044s.f10280a;
                interfaceC3048aMo12172C.mo12271u(23706926);
                List<TripsUIDestinationGuidePrimer.Component> listM108973a = tripsUIDestinationGuidePrimer.m108973a();
                ArrayList arrayList = new ArrayList(C41064g.m123540y(listM108973a, 10));
                Iterator<T> it = listM108973a.iterator();
                while (it.hasNext()) {
                    m143283q(modifier3, ((TripsUIDestinationGuidePrimer.Component) it.next()).getTripsUIDestinationGuidePrimerComponent(), new a(navigationAction), interfaceC3048aMo12172C, i18 & 14, 0);
                    arrayList.add(Unit.f159932a);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
            }
            interfaceC3048aMo12172C.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lv2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45448p.m143250C(modifier2, state, navigationAction, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m143250C(Modifier modifier, InterfaceC53426d3 interfaceC53426d3, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m143249B(modifier, interfaceC53426d3, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:248:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x012b  */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m143251D(md0.ContextInput r36, @org.jetbrains.annotations.NotNull final java.lang.String r37, @org.jetbrains.annotations.NotNull final java.lang.String r38, @org.jetbrains.annotations.NotNull final md0.z04 r39, java.util.List<java.lang.String> r40, @org.jetbrains.annotations.NotNull final java.lang.String r41, wz2.EnumC81214a r42, uz2.EnumC76865f r43, @org.jetbrains.annotations.NotNull final java.lang.String r44, vz2.AbstractC78634e r45, kotlin.jvm.functions.Function0<kotlin.Unit> r46, kotlin.jvm.functions.Function0<kotlin.Unit> r47, kotlin.jvm.functions.Function0<kotlin.Unit> r48, androidx.compose.runtime.InterfaceC3048a r49, final int r50, final int r51, final int r52) {
        /*
            Method dump skipped, instructions count: 1095
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lv2.C45448p.m143251D(md0.u40, java.lang.String, java.lang.String, md0.z04, java.util.List, java.lang.String, wz2.a, uz2.f, java.lang.String, vz2.e, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: E */
    public static final Unit m143252E() {
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m143253F(InterfaceC0087n interfaceC0087n, SharedUIAndroid_DestinationGuideQuery sharedUIAndroid_DestinationGuideQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, InterfaceC53449i1 interfaceC53449i1, AbstractC74249l0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof C74231c0) {
            C74231c0.Payload payload = ((C74231c0) it).getPayload();
            m143258K(interfaceC53449i1, payload != null ? payload.m233949a() : null);
        } else {
            interfaceC0087n.mo241L2(sharedUIAndroid_DestinationGuideQuery, enumC81214a, enumC76865f, true);
        }
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m143254G(ContextInput contextInput, String str, String str2, z04 z04Var, List list, String str3, EnumC81214a enumC81214a, EnumC76865f enumC76865f, String str4, AbstractC78634e abstractC78634e, Function0 function0, Function0 function02, Function0 function03, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m143251D(contextInput, str, str2, z04Var, list, str3, enumC81214a, enumC76865f, str4, abstractC78634e, function0, function02, function03, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m143255H() {
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m143256I() {
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final List<String> m143257J(InterfaceC53449i1<List<String>> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: K */
    public static final void m143258K(InterfaceC53449i1<List<String>> interfaceC53449i1, List<String> list) {
        interfaceC53449i1.setValue(list);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0100  */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m143259L(androidx.compose.p019ui.Modifier r12, @org.jetbrains.annotations.NotNull final java.lang.String r13, vz2.AbstractC78634e r14, androidx.compose.runtime.InterfaceC3048a r15, final int r16, final int r17) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lv2.C45448p.m143259L(androidx.compose.ui.Modifier, java.lang.String, vz2.e, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: M */
    public static final Unit m143260M(Modifier modifier, String str, AbstractC78634e abstractC78634e, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m143259L(modifier, str, abstractC78634e, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final void m143261N(@NotNull z04 tripsScreen, @NotNull String tripId, @NotNull String destinationContext, @NotNull EnumC81214a cacheStrategy, @NotNull EnumC76865f fetchStrategy, @NotNull AbstractC78634e batching) {
        Intrinsics.checkNotNullParameter(tripsScreen, "tripsScreen");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(destinationContext, "destinationContext");
        Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
        Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
        Intrinsics.checkNotNullParameter(batching, "batching");
        C66892f0.m209688m(batching, false, false, 6, null).mo241L2(new SharedUIAndroid_DestinationGuideQuery(C66892f0.m209689n().contextInput(), tripsScreen, destinationContext, tripId, null, 16, null), cacheStrategy, fetchStrategy, true);
    }

    /* renamed from: O */
    public static /* synthetic */ void m143262O(z04 z04Var, String str, String str2, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            enumC81214a = EnumC81214a.f335356f;
        }
        EnumC81214a enumC81214a2 = enumC81214a;
        if ((i14 & 16) != 0) {
            enumC76865f = EnumC76865f.f311913e;
        }
        EnumC76865f enumC76865f2 = enumC76865f;
        if ((i14 & 32) != 0) {
            abstractC78634e = AbstractC78634e.b.f322201b;
        }
        m143261N(z04Var, str, str2, enumC81214a2, enumC76865f2, abstractC78634e);
    }

    /* renamed from: P */
    public static final SharedUIAndroid_DestinationGuideQuery m143263P(ContextInput contextInput, z04 z04Var, String str, String str2, List<String> list, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(766293159);
        if ((i15 & 1) != 0) {
            contextInput = C66892f0.m209675E(interfaceC3048a, 0);
        }
        ContextInput contextInput2 = contextInput;
        List<String> list2 = (i15 & 16) != 0 ? null : list;
        if (C3049b.m12463J()) {
            C3049b.m12472S(766293159, i14, -1, "com.eg.shareduicomponents.trips.primers.destinationGuide.getTripsPrimerDestinationGuideQueryComposable (TripsPrimerDestinationGuide.kt:136)");
        }
        interfaceC3048a.mo12271u(-95600186);
        boolean zMo12268t = interfaceC3048a.mo12268t(contextInput2) | ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12268t(z04Var)) || (i14 & 48) == 32) | ((((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(str)) || (i14 & 384) == 256) | ((((i14 & 7168) ^ 3072) > 2048 && interfaceC3048a.mo12268t(str2)) || (i14 & 3072) == 2048) | interfaceC3048a.mo12268t(list2);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            SharedUIAndroid_DestinationGuideQuery sharedUIAndroid_DestinationGuideQuery = new SharedUIAndroid_DestinationGuideQuery(contextInput2, z04Var, str2, str, AbstractC46506w0.INSTANCE.m146519c(list2));
            interfaceC3048a.mo12187I(sharedUIAndroid_DestinationGuideQuery);
            objMo12199O = sharedUIAndroid_DestinationGuideQuery;
        }
        SharedUIAndroid_DestinationGuideQuery sharedUIAndroid_DestinationGuideQuery2 = (SharedUIAndroid_DestinationGuideQuery) objMo12199O;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return sharedUIAndroid_DestinationGuideQuery2;
    }

    /* renamed from: Q */
    public static final InterfaceC0087n<SharedUIAndroid_DestinationGuideQuery.Data> m143264Q(AbstractC78634e abstractC78634e, String str, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1464748682);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1464748682, i14, -1, "com.eg.shareduicomponents.trips.primers.destinationGuide.getTripsPrimerDestinationGuideViewModel (TripsPrimerDestinationGuide.kt:127)");
        }
        InterfaceC0087n<SharedUIAndroid_DestinationGuideQuery.Data> interfaceC0087nM209701z = C66892f0.m209701z(abstractC78634e, false, false, str, interfaceC3048a, AbstractC78634e.f322198a | (i14 & 14) | ((i14 << 6) & 7168), 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC0087nM209701z;
    }

    /* renamed from: R */
    public static final bm2 m143265R(String str) {
        bm2 next;
        Iterator<bm2> it = bm2.m147877b().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(next.getRawValue(), str)) {
                break;
            }
        }
        bm2 bm2Var = next;
        return bm2Var == null ? bm2.f188622h : bm2Var;
    }

    /* renamed from: S */
    public static final uf0 m143266S(String str) {
        uf0 next;
        Iterator<uf0> it = uf0.m159130b().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(next.getRawValue(), str)) {
                break;
            }
        }
        uf0 uf0Var = next;
        return uf0Var == null ? uf0.f202205h : uf0Var;
    }

    /* renamed from: o */
    public static final void m143281o(final TripsUIDestinationGuidePrimerBestTimeToGoComponent tripsUIDestinationGuidePrimerBestTimeToGoComponent, final InterfaceC45644m0 interfaceC45644m0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-763461828);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(tripsUIDestinationGuidePrimerBestTimeToGoComponent) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC45644m0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-763461828, i15, -1, "com.eg.shareduicomponents.trips.primers.destinationGuide.BestTimeToGo (TripsPrimerDestinationGuide.kt:288)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), "TripsPrimerDestinationGuide_BestTimeToGo");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C9189m1.m36161b(tripsUIDestinationGuidePrimerBestTimeToGoComponent.getRegionId(), null, null, null, null, false, null, null, null, interfaceC45644m0, null, false, interfaceC3048aMo12172C, (i15 << 24) & 1879048192, 54, 510);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lv2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45448p.m143282p(tripsUIDestinationGuidePrimerBestTimeToGoComponent, interfaceC45644m0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m143282p(TripsUIDestinationGuidePrimerBestTimeToGoComponent tripsUIDestinationGuidePrimerBestTimeToGoComponent, InterfaceC45644m0 interfaceC45644m0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m143281o(tripsUIDestinationGuidePrimerBestTimeToGoComponent, interfaceC45644m0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0109  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m143283q(androidx.compose.p019ui.Modifier r9, final jc0.TripsUIDestinationGuidePrimerComponent r10, final ly1.InterfaceC45644m0 r11, androidx.compose.runtime.InterfaceC3048a r12, final int r13, final int r14) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lv2.C45448p.m143283q(androidx.compose.ui.Modifier, jc0.t, ly1.m0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: r */
    public static final Unit m143284r(Modifier modifier, TripsUIDestinationGuidePrimerComponent tripsUIDestinationGuidePrimerComponent, InterfaceC45644m0 interfaceC45644m0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m143283q(modifier, tripsUIDestinationGuidePrimerComponent, interfaceC45644m0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m143285s(@NotNull final TripsUIDestinationGuidePrimerHeadingComponent primer, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(primer, "primer");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-523837983);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(primer) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-523837983, i15, -1, "com.eg.shareduicomponents.trips.primers.destinationGuide.DestinationHeading (TripsPrimerDestinationGuide.kt:250)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), "TripsPrimerDestinationGuide_DestinationHeading");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            String regionId = primer.getRegionId();
            Function2<InterfaceC3048a, Integer, Unit> function2M143246a = C45433a.f182537a.m143246a();
            interfaceC3048aMo12172C.mo12271u(397436906);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: lv2.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C45448p.m143286t((DestinationShareData) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C63429l0.m197491b(regionId, null, null, null, null, null, null, false, null, null, null, null, null, function2M143246a, (Function1) objMo12199O, interfaceC3048a2, 0, 28080, 2046);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lv2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45448p.m143287u(primer, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m143286t(DestinationShareData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m143287u(TripsUIDestinationGuidePrimerHeadingComponent tripsUIDestinationGuidePrimerHeadingComponent, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m143285s(tripsUIDestinationGuidePrimerHeadingComponent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m143288v(Modifier modifier, @NotNull final TripsUIDestinationGuidePrimerRecommendationsComponent primer, @NotNull final InterfaceC45644m0 navigationAction, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(primer, "primer");
        Intrinsics.checkNotNullParameter(navigationAction, "navigationAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1696240680);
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
            i16 |= interfaceC3048aMo12172C.mo12268t(primer) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(navigationAction) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1696240680, i16, -1, "com.eg.shareduicomponents.trips.primers.destinationGuide.DestinationRecommendationCarousel (TripsPrimerDestinationGuide.kt:222)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), "TripsPrimerDestinationGuide_DestinationRecommendationCarousel");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            uf0 uf0VarM143266S = m143266S(primer.getPolicy());
            AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C84369h1.m265581b(uf0VarM143266S, null, companion2.m146518b(new TravelGuidePageContextInput(m143265R(primer.getPageType()), companion2.m146518b(primer.getRegionId()))), EnumC81214a.f335356f, EnumC76865f.f311916h, null, false, null, null, null, modifier4, true, navigationAction, null, false, interfaceC3048a2, 27648, (i16 & 14) | 27696 | (i16 & 896), 994);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lv2.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45448p.m143289w(modifier3, primer, navigationAction, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m143289w(Modifier modifier, TripsUIDestinationGuidePrimerRecommendationsComponent tripsUIDestinationGuidePrimerRecommendationsComponent, InterfaceC45644m0 interfaceC45644m0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m143288v(modifier, tripsUIDestinationGuidePrimerRecommendationsComponent, interfaceC45644m0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m143290x(final TripsUIDestinationGuidePrimerNeighborhoodComponent tripsUIDestinationGuidePrimerNeighborhoodComponent, final InterfaceC45644m0 interfaceC45644m0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1704296020);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(tripsUIDestinationGuidePrimerNeighborhoodComponent) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC45644m0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1704296020, i15, -1, "com.eg.shareduicomponents.trips.primers.destinationGuide.NeighborhoodGuide (TripsPrimerDestinationGuide.kt:307)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), "TripsPrimerDestinationGuide_NeighborhoodGuide");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C78589s0.m246832b(null, tripsUIDestinationGuidePrimerNeighborhoodComponent.getRegionId(), 5, null, null, null, false, null, null, null, interfaceC45644m0, null, interfaceC3048aMo12172C, 384, ((i15 >> 3) & 14) | 48, 1017);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lv2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45448p.m143291y(tripsUIDestinationGuidePrimerNeighborhoodComponent, interfaceC45644m0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m143291y(TripsUIDestinationGuidePrimerNeighborhoodComponent tripsUIDestinationGuidePrimerNeighborhoodComponent, InterfaceC45644m0 interfaceC45644m0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m143290x(tripsUIDestinationGuidePrimerNeighborhoodComponent, interfaceC45644m0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m143292z(@NotNull final TripsUIDestinationGuidePrimerThingsToDoComponent primer, @NotNull final InterfaceC45644m0 navigationAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(primer, "primer");
        Intrinsics.checkNotNullParameter(navigationAction, "navigationAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1396994730);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(primer) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(navigationAction) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1396994730, i15, -1, "com.eg.shareduicomponents.trips.primers.destinationGuide.ThingsToDo (TripsPrimerDestinationGuide.kt:270)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), "TripsPrimerDestinationGuide_ThingsToDo");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C86360c0.m271019b(primer.getRegionId(), null, null, null, null, false, null, null, null, navigationAction, null, interfaceC3048aMo12172C, (i15 << 24) & 1879048192, 6, 510);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lv2.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45448p.m143248A(primer, navigationAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
