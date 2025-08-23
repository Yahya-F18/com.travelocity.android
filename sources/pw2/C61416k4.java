package pw2;

import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import av2.TripsItineraryTemplateChangedPayload;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21571b;
import db3.C21575f;
import db3.C21584o;
import db3.EGDSColorTheme;
import du3.C23268a;
import ge.EgdsStandardSwitch;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import ot2.C58349o;
import p415lq.UIGraphicFragment;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import rz2.C66903q;
import s72.C68042r;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import tv2.AbstractC74249l0;
import tv2.C74270w;
import tv2.C74273y;
import tv2.EnumC74261r0;
import tv2.InterfaceC74271w0;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import u90.TripsUIItineraryBuilderHeadingCard;
import vj0.InterfaceC77835d;
import xv2.C84037a;
import xv3.AbstractC84089k2;
import xv3.C84060e1;
import xv3.InterfaceC84103o0;

/* compiled from: TripsUIItineraryBuilderHeadingCard.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a5\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00040\u000bH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a%\u0010\u0012\u001a\u0018\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00110\u0010\u0012\u0004\u0012\u00020\u00040\u000bH\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a#\u0010\u001a\u001a\u00020\u00042\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00040\u000bH\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001aE\u0010!\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u00022\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u000bH\u0001¢\u0006\u0004\b!\u0010\"\u001aG\u0010&\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010$\u001a\u0004\u0018\u00010#2\u001c\u0010%\u001a\u0018\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00110\u0010\u0012\u0004\u0012\u00020\u00040\u000bH\u0000¢\u0006\u0004\b&\u0010'¨\u0006("}, m122960d2 = {"Lu90/h1;", "card", "", "preferencesSet", "", "p", "(Lu90/h1;ZLandroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "Lke/n;", "analytics", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/f1;", "mainContent", "o", "(Landroidx/compose/ui/Modifier;Lke/n;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "", "Ltv2/l0;", "B", "(Landroidx/compose/runtime/a;I)Lkotlin/jvm/functions/Function1;", "Llq/fi;", "graphic", "s", "(Llq/fi;Landroidx/compose/runtime/a;I)V", "Ltv2/w0;", "onMutationSignal", "l", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lge/u8;", "switch", "checked", "enabled", "onToggle", "w", "(Landroidx/compose/ui/Modifier;Lge/u8;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lpw2/l;", "action", "onResult", "A", "(ZZLpw2/l;Lkotlin/jvm/functions/Function1;)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pw2.k4 */
/* loaded from: classes2.dex */
public final class C61416k4 {

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: pw2.k4$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f244252d;

        /* renamed from: e */
        public /* synthetic */ Object f244253e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f244254f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f244255g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f244256h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f244257i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f244254f = interfaceC77835d;
            this.f244255g = coroutineContext;
            this.f244256h = function1;
            this.f244257i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f244254f, this.f244255g, this.f244256h, this.f244257i, continuation);
            aVar.f244253e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f244252d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f244253e;
            this.f244254f.subscribe(Reflection.m123839c(C74273y.class), interfaceC84103o0, this.f244255g, this.f244256h, this.f244257i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsUIItineraryBuilderHeadingCard.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItinerary.TripsUIItineraryBuilderHeadingCardKt$TripsUIItineraryBuilderHeadingCard$2$1", m123675f = "TripsUIItineraryBuilderHeadingCard.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: pw2.k4$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f244258d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f244259e;

        /* renamed from: f */
        public final /* synthetic */ ClientSideImpressionEventAnalytics f244260f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC74590v interfaceC74590v, ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f244259e = interfaceC74590v;
            this.f244260f = clientSideImpressionEventAnalytics;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f244259e, this.f244260f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f244258d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C84037a.m264406c(this.f244259e, this.f244260f, null, 2, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsUIItineraryBuilderHeadingCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pw2.k4$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f244261d;

        /* renamed from: e */
        public final /* synthetic */ Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> f244262e;

        /* compiled from: TripsUIItineraryBuilderHeadingCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: pw2.k4$c$a */
        public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> f244263d;

            /* JADX WARN: Multi-variable type inference failed */
            public a(Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
                this.f244263d = function3;
            }

            /* renamed from: a */
            public final void m191886a(InterfaceC2006f1 cardPadding, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(cardPadding, "cardPadding");
                if ((i14 & 6) == 0) {
                    i14 |= interfaceC3048a.mo12268t(cardPadding) ? 4 : 2;
                }
                if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1661363558, i14, -1, "com.eg.shareduicomponents.trips.tripItinerary.TripsUIItineraryBuilderHeadingCard.<anonymous>.<anonymous> (TripsUIItineraryBuilderHeadingCard.kt:86)");
                }
                Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> function3 = this.f244263d;
                Modifier.Companion companion = Modifier.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2044s c2044s = C2044s.f10280a;
                function3.invoke(cardPadding, interfaceC3048a, Integer.valueOf(i14 & 14));
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
                m191886a(interfaceC2006f1, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(Modifier modifier, Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            this.f244261d = modifier;
            this.f244262e = function3;
        }

        /* renamed from: a */
        public final void m191885a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(855739096, i14, -1, "com.eg.shareduicomponents.trips.tripItinerary.TripsUIItineraryBuilderHeadingCard.<anonymous> (TripsUIItineraryBuilderHeadingCard.kt:78)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(this.f244261d, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C18436j.m46020j(true, C1998d1.m7349l(modifierM7573h, c18518c.m48247R4(interfaceC3048a, i15), c18518c.m48183J4(interfaceC3048a, i15)), null, EnumC68177b.f272714f, EnumC68178c.f272727d, false, false, false, null, null, C76975c.m241308e(-1661363558, true, new a(this.f244262e), interfaceC3048a, 54), interfaceC3048a, 27654, 6, 996);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m191885a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m191856A(boolean z14, boolean z15, InterfaceC61418l interfaceC61418l, @NotNull Function1<? super List<? extends AbstractC74249l0<?>>, Unit> onResult) {
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        if (!z14 || z15 || interfaceC61418l == null) {
            onResult.invoke(C41062e.m123518e(new C74270w(new TripsItineraryTemplateChangedPayload(null, !z14, 1, null))));
        } else {
            interfaceC61418l.execute();
        }
    }

    @NotNull
    /* renamed from: B */
    public static final Function1<List<? extends AbstractC74249l0<?>>, Unit> m191857B(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-332935059);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-332935059, i14, -1, "com.eg.shareduicomponents.trips.tripItinerary.signalPublisher (TripsUIItineraryBuilderHeadingCard.kt:95)");
        }
        final InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048a.mo12231e(C66903q.m209713L());
        interfaceC3048a.mo12271u(756303011);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC77835d);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: pw2.b4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C61416k4.m191858C(interfaceC77835d, (List) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        Function1<List<? extends AbstractC74249l0<?>>, Unit> function1 = (Function1) objMo12199O;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return function1;
    }

    /* renamed from: C */
    public static final Unit m191858C(InterfaceC77835d interfaceC77835d, List signals) {
        Intrinsics.checkNotNullParameter(signals, "signals");
        Iterator it = signals.iterator();
        while (it.hasNext()) {
            interfaceC77835d.publish((AbstractC74249l0) it.next());
        }
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m191870l(@NotNull final Function1<? super InterfaceC74271w0, Unit> onMutationSignal, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(onMutationSignal, "onMutationSignal");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(421059224);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(onMutationSignal) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(421059224, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.TemplateChangeMutationListener (TripsUIItineraryBuilderHeadingCard.kt:120)");
            }
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            interfaceC3048aMo12172C.mo12271u(-524239325);
            boolean z14 = (i15 & 14) == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: pw2.j4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C61416k4.m191871m(onMutationSignal, (C74273y) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12197N(-780939221);
            Unit unit = Unit.f159932a;
            AbstractC84089k2 abstractC84089k2M264496c = C84060e1.m264496c();
            interfaceC3048aMo12172C.mo12197N(-1623276805);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | interfaceC3048aMo12172C.mo12203Q(abstractC84089k2M264496c) | interfaceC3048aMo12172C.mo12268t(null) | interfaceC3048aMo12172C.mo12268t(function1);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                Object aVar = new a(interfaceC77835d, abstractC84089k2M264496c, null, function1, null);
                interfaceC3048aMo12172C.mo12187I(aVar);
                objMo12199O2 = aVar;
            }
            interfaceC3048aMo12172C.mo12221Z();
            C90423g0.m167427g(unit, (Function2) objMo12199O2, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw2.a4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61416k4.m191872n(onMutationSignal, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m191871m(Function1 function1, C74273y signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (signal.getTopic() == EnumC74261r0.f300094t) {
            function1.invoke(signal.getPayload());
        }
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m191872n(Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m191870l(function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m191873o(Modifier modifier, @NotNull final ClientSideImpressionEventAnalytics analytics, @NotNull final Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> mainContent, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        EGDSColorTheme eGDSColorThemeM63419a;
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(mainContent, "mainContent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(294955812);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(analytics) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(mainContent) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(294955812, i16, -1, "com.eg.shareduicomponents.trips.tripItinerary.TripsUIItineraryBuilderHeadingCard (TripsUIItineraryBuilderHeadingCard.kt:71)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(-1628518031);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(analytics);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new b(tracking, analytics, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(analytics, (Function2) objMo12199O, interfaceC3048aMo12172C, (i16 >> 3) & 14);
            if (C2654u.m10476a(interfaceC3048aMo12172C, 0)) {
                interfaceC3048aMo12172C.mo12271u(-1628515335);
                eGDSColorThemeM63419a = C21571b.m63344a(interfaceC3048aMo12172C, 0);
            } else {
                interfaceC3048aMo12172C.mo12271u(-1628514598);
                eGDSColorThemeM63419a = C21584o.m63419a(interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            C21575f.m63405d(eGDSColorThemeM63419a, C76975c.m241308e(855739096, true, new c(modifier, mainContent), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw2.c4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61416k4.m191876r(modifier2, analytics, mainContent, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final void m191874p(@NotNull final TripsUIItineraryBuilderHeadingCard card, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(card, "card");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(253517800);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(card) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(253517800, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.TripsUIItineraryBuilderHeadingCard (TripsUIItineraryBuilderHeadingCard.kt:47)");
            }
            if (card.getTripsUIItineraryBuilderRecommendationsCard() != null) {
                interfaceC3048aMo12172C.mo12271u(1054591685);
                C61469s4.m192018k(card.getTripsUIItineraryBuilderRecommendationsCard(), z14, interfaceC3048aMo12172C, i15 & 112);
                interfaceC3048aMo12172C.mo12262r();
            } else if (card.getTripsUIItineraryBuilderPreferencesCard() != null) {
                interfaceC3048aMo12172C.mo12271u(1054833485);
                C61342a0.m191620u(card.getTripsUIItineraryBuilderPreferencesCard(), z14, interfaceC3048aMo12172C, i15 & 112);
                interfaceC3048aMo12172C.mo12262r();
            } else if (card.getTripsUIItineraryBuilderRecommendationsErrorCard() != null) {
                interfaceC3048aMo12172C.mo12271u(1055076959);
                C61430m4.m191904b(card.getTripsUIItineraryBuilderRecommendationsErrorCard(), z14, interfaceC3048aMo12172C, i15 & 112);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1055256666);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw2.z3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61416k4.m191875q(card, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m191875q(TripsUIItineraryBuilderHeadingCard tripsUIItineraryBuilderHeadingCard, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m191874p(tripsUIItineraryBuilderHeadingCard, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m191876r(Modifier modifier, ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics, Function3 function3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m191873o(modifier, clientSideImpressionEventAnalytics, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m191877s(@NotNull UIGraphicFragment graphic, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Modifier modifierM7587v;
        final UIGraphicFragment uIGraphicFragment;
        Icon icon;
        Intrinsics.checkNotNullParameter(graphic, "graphic");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1587577064);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(graphic) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            uIGraphicFragment = graphic;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1587577064, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.TripsUIItineraryBuilderHeadingCardGraphic (TripsUIItineraryBuilderHeadingCard.kt:106)");
            }
            UIGraphicFragment.OnIcon onIcon = graphic.getOnIcon();
            boolean z14 = ((onIcon == null || (icon = onIcon.getIcon()) == null) ? null : icon.getSpotLight()) != null;
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-1919161827);
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048aMo12172C.mo12271u(-1919160742);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: pw2.d4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C61416k4.m191879u((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                modifierM7587v = C77028m.m241497e(companion, true, (Function1) objMo12199O);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1919157031);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                interfaceC3048aMo12172C.mo12271u(-1919158182);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: pw2.e4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C61416k4.m191880v((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                modifierM7587v = C2043r1.m7587v(C77028m.m241497e(companion2, true, (Function1) objMo12199O2), C18518c.f60317a.m48295X4(interfaceC3048aMo12172C, C18518c.f60318b));
                interfaceC3048aMo12172C.mo12262r();
            }
            uIGraphicFragment = graphic;
            C58349o.m182600k(modifierM7587v, z14, uIGraphicFragment, interfaceC3048aMo12172C, (i15 << 6) & 896, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw2.f4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61416k4.m191878t(uIGraphicFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m191878t(UIGraphicFragment uIGraphicFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m191877s(uIGraphicFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m191879u(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m191880v(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0133  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m191881w(androidx.compose.p019ui.Modifier r17, @org.jetbrains.annotations.NotNull final ge.EgdsStandardSwitch r18, final boolean r19, final boolean r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 539
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pw2.C61416k4.m191881w(androidx.compose.ui.Modifier, ge.u8, boolean, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: x */
    public static final Unit m191882x(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (str == null) {
            str = "";
        }
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m191883y(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, Function1 function1, boolean z14) {
        C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        function1.invoke(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m191884z(Modifier modifier, EgdsStandardSwitch egdsStandardSwitch, boolean z14, boolean z15, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m191881w(modifier, egdsStandardSwitch, z14, z15, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
