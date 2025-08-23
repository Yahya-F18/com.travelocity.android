package xx1;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.foundation.lazy.C2079a0;
import androidx.compose.foundation.lazy.InterfaceC2135l;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import ca3.C7810a;
import com.expedia.bookings.data.SuggestionResultType;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import ey1.C26107c;
import ge.EgdsHeading;
import ge.EgdsStandardBadge;
import ge.EgdsStylizedText;
import iq1.C35325f;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import jb3.C36375d;
import kb3.EnumC39133a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma3.C46540c;
import md0.um0;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import na3.AbstractC53901a;
import na3.CarouselFreeScrollPeekStyle;
import na3.CarouselFreeScrollVisibleItemStyle;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p662v4.C77246a;
import p723x0.C81225c;
import qq1.C62919e0;
import qq1.C62931l;
import rz2.C66903q;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import sb3.EnumC68180e;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vb3.AbstractC77607a;
import vb3.AbstractC77610d;
import vb3.AbstractC77612f;
import vb3.EnumC77613g;
import wx1.AbstractC81038i;
import wx1.DealPriceSection;
import wx1.DealsTrackingCardData;
import wx1.DealsTrackingCarouselData;
import xv3.InterfaceC84103o0;
import xx1.C84337k;

/* compiled from: DealsTrackingCarousel.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001a3\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a3\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\f\u0010\r\u001a3\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lxx1/l;", "uiModel", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "", "", "onClick", "j", "(Lxx1/l;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lwx1/h;", "data", "l", "(Lwx1/h;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lwx1/g;", "q", "(Lwx1/g;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "o", "(Lwx1/g;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "w", "(Lwx1/g;Landroidx/compose/runtime/a;I)V", "u", "deal-discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xx1.k */
/* loaded from: classes18.dex */
public final class C84337k {

    /* compiled from: DealsTrackingCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.trackingCarousel.presentation.DealsTrackingCarouselKt$DealsTrackingCarouselCard$1$3$1$1", m123675f = "DealsTrackingCarousel.kt", m123676l = {SuggestionResultType.FLIGHT}, m123677m = "invokeSuspend")
    /* renamed from: xx1.k$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f347492d;

        /* renamed from: e */
        public final /* synthetic */ LazyListState f347493e;

        /* renamed from: f */
        public final /* synthetic */ Set<Integer> f347494f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f347495g;

        /* renamed from: h */
        public final /* synthetic */ List<DealsTrackingCardData> f347496h;

        /* compiled from: DealsTrackingCarousel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: xx1.k$a$a, reason: collision with other inner class name */
        public static final class C90318a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ Set<Integer> f347497d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC74590v f347498e;

            /* renamed from: f */
            public final /* synthetic */ List<DealsTrackingCardData> f347499f;

            public C90318a(Set<Integer> set, InterfaceC74590v interfaceC74590v, List<DealsTrackingCardData> list) {
                this.f347497d = set;
                this.f347498e = interfaceC74590v;
                this.f347499f = list;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<? extends InterfaceC2135l> list, Continuation<? super Unit> continuation) {
                Set<Integer> set = this.f347497d;
                InterfaceC74590v interfaceC74590v = this.f347498e;
                List<DealsTrackingCardData> list2 = this.f347499f;
                for (InterfaceC2135l interfaceC2135l : list) {
                    if (!set.contains(Boxing.m123672d(interfaceC2135l.getIndex()))) {
                        set.add(Boxing.m123672d(interfaceC2135l.getIndex()));
                        C26107c.m77409d(interfaceC74590v, list2.get(interfaceC2135l.getIndex()).getDisplayEgcsAnalytics());
                    }
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(LazyListState lazyListState, Set<Integer> set, InterfaceC74590v interfaceC74590v, List<DealsTrackingCardData> list, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f347493e = lazyListState;
            this.f347494f = set;
            this.f347495g = interfaceC74590v;
            this.f347496h = list;
        }

        /* renamed from: n */
        public static final List m265393n(LazyListState lazyListState) {
            return lazyListState.m7718t().mo7673h();
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f347493e, this.f347494f, this.f347495g, this.f347496h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f347492d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                final LazyListState lazyListState = this.f347493e;
                InterfaceC5604i interfaceC5604iM167632s = C53493s2.m167632s(new Function0() { // from class: xx1.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C84337k.a.m265393n(lazyListState);
                    }
                });
                C90318a c90318a = new C90318a(this.f347494f, this.f347495g, this.f347496h);
                this.f347492d = 1;
                if (interfaceC5604iM167632s.collect(c90318a, this) == objM68194g) {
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

    /* compiled from: DealsTrackingCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xx1.k$b */
    public static final class b implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DealsTrackingCarouselData f347500d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f347501e;

        /* JADX WARN: Multi-variable type inference failed */
        public b(DealsTrackingCarouselData dealsTrackingCarouselData, Function1<? super String, Unit> function1) {
            this.f347500d = dealsTrackingCarouselData;
            this.f347501e = function1;
        }

        /* renamed from: a */
        public final void m265395a(InterfaceC2021k EGDSCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(EGDSCarousel, "$this$EGDSCarousel");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1429836766, i15, -1, "com.eg.shareduicomponents.dealdiscovery.trackingCarousel.presentation.DealsTrackingCarouselCard.<anonymous>.<anonymous>.<anonymous> (DealsTrackingCarousel.kt:128)");
            }
            C84337k.m265383q(this.f347500d.m256320a().get(i14), C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48151F4(interfaceC3048a, C18518c.f60318b)), this.f347501e, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m265395a(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DealsTrackingCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xx1.k$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DealsTrackingCardData f347502d;

        public c(DealsTrackingCardData dealsTrackingCardData) {
            this.f347502d = dealsTrackingCardData;
        }

        /* renamed from: a */
        public final void m265396a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1193448212, i14, -1, "com.eg.shareduicomponents.dealdiscovery.trackingCarousel.presentation.DealsTrackingCarouselItemContainer.<anonymous> (DealsTrackingCarousel.kt:163)");
            }
            C84337k.m265381o(this.f347502d, C2043r1.m7571f(FocusableKt.m6657c(Modifier.INSTANCE, false, null, 3, null), 0.0f, 1, null), interfaceC3048a, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m265396a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: j */
    public static final void m265376j(@NotNull final C84338l uiModel, @NotNull final Modifier modifier, @NotNull final Function1<? super String, Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(uiModel, "uiModel");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-55505506);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(uiModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-55505506, i15, -1, "com.eg.shareduicomponents.dealdiscovery.trackingCarousel.presentation.DealsTrackingCarousel (DealsTrackingCarousel.kt:61)");
            }
            AbstractC81038i abstractC81038i = (AbstractC81038i) C77246a.m242495c(uiModel.m265400d(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue();
            if (abstractC81038i instanceof AbstractC81038i.Success) {
                m265378l(((AbstractC81038i.Success) abstractC81038i).getData(), modifier, onClick, interfaceC3048aMo12172C, i15 & 1008);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xx1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C84337k.m265377k(uiModel, modifier, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m265377k(C84338l c84338l, Modifier modifier, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m265376j(c84338l, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m265378l(@NotNull final DealsTrackingCarouselData data, @NotNull final Modifier modifier, @NotNull final Function1<? super String, Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        List<DealsTrackingCardData> list;
        float fM48461s5;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(965721231);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(965721231, i15, -1, "com.eg.shareduicomponents.dealdiscovery.trackingCarousel.presentation.DealsTrackingCarouselCard (DealsTrackingCarousel.kt:79)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "DealsTrackingCarouselCard");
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
            String heading = data.getHeading();
            interfaceC3048aMo12172C.mo12271u(822488413);
            if (heading != null) {
                C62931l.m195906b(C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "DealsTrackingCarouselHeading"), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), new EgdsHeading(heading, um0.f202304k), null, null, 0, interfaceC3048aMo12172C, 0, 28);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            List<DealsTrackingCardData> listM256320a = data.m256320a();
            if (listM256320a.isEmpty()) {
                listM256320a = null;
            }
            interfaceC3048aMo12172C.mo12271u(822502120);
            if (listM256320a == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
                LazyListState lazyListStateM7737c = C2079a0.m7737c(0, 0, interfaceC3048aMo12172C, 6, 2);
                Object[] objArr = new Object[0];
                interfaceC3048aMo12172C.mo12271u(75750940);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion2.m12453a()) {
                    objMo12199O = new Function0() { // from class: xx1.d
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C84337k.m265379m();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Set set = (Set) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048aMo12172C, 3072, 6);
                interfaceC3048aMo12172C.mo12271u(75754218);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(lazyListStateM7737c) | interfaceC3048aMo12172C.mo12203Q(set) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(listM256320a);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O2 == companion2.m12453a()) {
                    list = listM256320a;
                    objMo12199O2 = new a(lazyListStateM7737c, set, interfaceC74590vM234673a, list, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                } else {
                    list = listM256320a;
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(lazyListStateM7737c, (Function2) objMo12199O2, interfaceC3048aMo12172C, 0);
                int size = list.size();
                Modifier.Companion companion3 = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM7352o = C1998d1.m7352o(C36375d.m108759f(companion3, c18518c.m48216N5(interfaceC3048aMo12172C, i16), interfaceC3048aMo12172C, 6), 0.0f, 0.0f, 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i16), 7, null);
                CarouselFreeScrollVisibleItemStyle carouselFreeScrollVisibleItemStyle = new CarouselFreeScrollVisibleItemStyle(2, 4, 6);
                AbstractC53901a.a aVar = new AbstractC53901a.a(c18518c.m48216N5(interfaceC3048aMo12172C, i16), null);
                if (list.size() > 2) {
                    interfaceC3048aMo12172C.mo12271u(-1945104519);
                    fM48461s5 = c18518c.m48136D5(interfaceC3048aMo12172C, i16);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-1945031111);
                    fM48461s5 = c18518c.m48461s5(interfaceC3048aMo12172C, i16);
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C46540c.m146582g(size, modifierM7352o, lazyListStateM7737c, null, carouselFreeScrollVisibleItemStyle, new CarouselFreeScrollPeekStyle(fM48461s5, null), aVar, null, false, false, null, null, null, null, C76975c.m241308e(-1429836766, true, new b(data, onClick), interfaceC3048aMo12172C, 54), interfaceC3048a2, (CarouselFreeScrollVisibleItemStyle.f216068d << 12) | (CarouselFreeScrollPeekStyle.f216064d << 15) | (AbstractC53901a.a.f216054e << 18), 24576, 16264);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xx1.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C84337k.m265380n(data, modifier, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Set m265379m() {
        return new LinkedHashSet();
    }

    /* renamed from: n */
    public static final Unit m265380n(DealsTrackingCarouselData dealsTrackingCarouselData, Modifier modifier, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m265378l(dealsTrackingCarouselData, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m265381o(@NotNull final DealsTrackingCardData data, @NotNull final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(805515375);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(805515375, i15, -1, "com.eg.shareduicomponents.dealdiscovery.trackingCarousel.presentation.DealsTrackingCarouselItem (DealsTrackingCarousel.kt:176)");
            }
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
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
            int i16 = i15 & 14;
            m265387u(data, interfaceC3048aMo12172C, i16);
            C2049t1.m7612a(InterfaceC2039q.m7546b(c2044s, Modifier.INSTANCE, 1.0f, false, 2, null), interfaceC3048aMo12172C, 0);
            m265389w(data, interfaceC3048aMo12172C, i16);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xx1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C84337k.m265382p(data, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m265382p(DealsTrackingCardData dealsTrackingCardData, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m265381o(dealsTrackingCardData, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m265383q(final DealsTrackingCardData dealsTrackingCardData, final Modifier modifier, final Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1423544771);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(dealsTrackingCardData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1423544771, i15, -1, "com.eg.shareduicomponents.dealdiscovery.trackingCarousel.presentation.DealsTrackingCarouselItemContainer (DealsTrackingCarousel.kt:143)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(modifier, 0.0f, 1, null), "DealsTrackingCarouselItem");
            interfaceC3048aMo12172C.mo12271u(-680387672);
            int i16 = i15 & 14;
            boolean z14 = i16 == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: xx1.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C84337k.m265384r(dealsTrackingCardData, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM15206a, (Function1) objMo12199O);
            EGDSCardAttributes eGDSCardAttributes = new EGDSCardAttributes(new EGDSCardContent(true, EnumC68180e.f272738d, C76975c.m241308e(-1193448212, true, new c(dealsTrackingCardData), interfaceC3048aMo12172C, 54)), EnumC68177b.f272714f, null, null, EnumC68178c.f272727d, false, false, 108, null);
            interfaceC3048aMo12172C.mo12271u(-680384363);
            boolean zMo12203Q = (i16 == 4) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | ((i15 & 896) == 256);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: xx1.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C84337k.m265385s(dealsTrackingCardData, interfaceC74590vM234673a, function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18436j.m46018h(eGDSCardAttributes, modifierM241495c, (Function0) objMo12199O2, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xx1.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C84337k.m265386t(dealsTrackingCardData, modifier, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m265384r(DealsTrackingCardData dealsTrackingCardData, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, dealsTrackingCardData.getAccessibilityLabel());
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m265385s(DealsTrackingCardData dealsTrackingCardData, InterfaceC74590v interfaceC74590v, Function1 function1) {
        String redirectionUrl = dealsTrackingCardData.getRedirectionUrl();
        if (redirectionUrl != null) {
            C26107c.m77408c(interfaceC74590v, dealsTrackingCardData.m256311c());
            function1.invoke(redirectionUrl);
        }
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m265386t(DealsTrackingCardData dealsTrackingCardData, Modifier modifier, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m265383q(dealsTrackingCardData, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m265387u(@NotNull final DealsTrackingCardData data, InterfaceC3048a interfaceC3048a, final int i14) {
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2039251915);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12268t(data) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2039251915, i15, -1, "com.eg.shareduicomponents.dealdiscovery.trackingCarousel.presentation.DealsTrackingCarouselItemDestinationSection (DealsTrackingCarousel.kt:222)");
            }
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12809l = companion.m12809l();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12809l, interfaceC3048aMo12172C, 48);
            int i16 = 0;
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            String primary = data.getPrimary();
            if (primary == null) {
                primary = "";
            }
            C62931l.m195906b(InterfaceC2035o1.m7538e(c2038p1, C3519q2.m15206a(companion2, "DealsTrackingCarouselItemPrimary"), 0.9f, false, 2, null), new EgdsHeading(primary, um0.f202305l), EnumC39133a.f151749g, null, 0, interfaceC3048aMo12172C, 384, 24);
            interfaceC3048aMo12172C.mo12271u(-882756738);
            if (data.getShowNotification()) {
                Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, C3519q2.m15206a(companion2, "DealsTrackingCarouselNotificationBadge"), 0.1f, false, 2, null);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion.m12807j(), interfaceC3048aMo12172C, 48);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7538e);
                Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                C2044s c2044s = C2044s.f10280a;
                C7810a.m32195a(new AbstractC77610d.Notification(new AbstractC77612f.c(EnumC77613g.f316531d), AbstractC77607a.b.f316455a), null, null, null, null, interfaceC3048aMo12172C, AbstractC77610d.Notification.f316504e, 30);
                interfaceC3048aMo12172C.mo12244l();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(c2008g.m7434o(C18518c.f60317a.m48469t5(interfaceC3048aMo12172C, C18518c.f60318b)), companion.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a3);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7537b2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            interfaceC3048aMo12172C.mo12271u(-882733647);
            for (Object obj : data.m256317i()) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C41063f.m123537x();
                }
                InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                C18465v0.m46468a((String) obj, new AbstractC52073a.b(i16 == 0 ? EnumC52076d.f208149f : EnumC52076d.f208148e, i16 == 0 ? EnumC52075c.f208142m : EnumC52075c.f208143n, 0, null, 12, null), C3519q2.m15206a(Modifier.INSTANCE, "DealsTrackingCarouselSecondaries"), 0, 1, null, interfaceC3048a2, (AbstractC52073a.b.f208126f << 3) | 24960, 40);
                interfaceC3048aMo12172C = interfaceC3048a2;
                i16 = i17;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xx1.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C84337k.m265388v(data, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m265388v(DealsTrackingCardData dealsTrackingCardData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m265387u(dealsTrackingCardData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m265389w(@NotNull final DealsTrackingCardData data, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1846994288);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1846994288, i15, -1, "com.eg.shareduicomponents.dealdiscovery.trackingCarousel.presentation.DealsTrackingCarouselItemPriceSection (DealsTrackingCarousel.kt:188)");
            }
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12798a = companion.m12798a();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12798a, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(1590412725);
            DealPriceSection priceSection = data.getPriceSection();
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            EgdsStylizedText secondaryText = priceSection.getSecondaryText();
            interfaceC3048aMo12172C.mo12271u(362613313);
            if (secondaryText != null) {
                C62919e0.m195855b(C3519q2.m15206a(companion2, "DealsTrackingCarouselItemSecondary"), secondaryText, 0, 1, 0, interfaceC3048aMo12172C, 3078, 20);
            }
            interfaceC3048aMo12172C.mo12262r();
            EgdsStylizedText mainPrice = priceSection.getMainPrice();
            interfaceC3048aMo12172C.mo12271u(362623457);
            if (mainPrice != null) {
                C62919e0.m195855b(C3519q2.m15206a(companion2, "DealsTrackingCarouselItemMainPrice"), mainPrice, 0, 1, 0, interfaceC3048aMo12172C, 3078, 20);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12262r();
            EgdsStandardBadge dealsBadge = data.getDealsBadge();
            interfaceC3048aMo12172C.mo12271u(1590435264);
            if (dealsBadge != null) {
                Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, companion2, 1.0f, false, 2, null);
                InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion.m12807j(), interfaceC3048aMo12172C, 48);
                int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7538e);
                Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a3);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
                if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                    interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                    interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                }
                C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
                C35325f.m105605c(C3519q2.m15206a(C1998d1.m7352o(companion2, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), "DealsTrackingCarouselItemDealsBadge"), dealsBadge, null, interfaceC3048aMo12172C, 0, 4);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12244l();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xx1.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C84337k.m265390x(data, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m265390x(DealsTrackingCardData dealsTrackingCardData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m265389w(dealsTrackingCardData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
