package kotlin;

import androidx.compose.foundation.gestures.C1934q0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.common.composable.C9068b;
import du3.C23268a;
import er2.C25553i;
import er2.EnumC25554j;
import fr2.AttachMarketingCoachMarkContent;
import kotlin.C32845p0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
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
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;
import p421m1.C45869m0;
import p421m1.InterfaceC45853e0;
import p658v0.C76975c;
import tz2.AbstractC74583o;
import w12.EnumC78671a;

/* compiled from: QuickAccessAllFiltersCoachMark.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a+\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0011\u0010\u000b\u001a\u00020\n*\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u0010²\u0006\f\u0010\r\u001a\u00020\u00018\nX\u008a\u0084\u0002²\u0006\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lkotlin/Pair;", "Ld1/g;", "", "allFilterPillPositionData", "Lfr2/a;", "coachMarkData", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkotlin/Pair;Lfr2/a;Landroidx/compose/runtime/a;I)V", "Ltz2/o;", "", PhoneLaunchActivity.TAG, "(Ltz2/o;)Z", "dialogPosition", "Landroidx/compose/ui/layout/w;", "dialogCoordinates", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hr2.p0 */
/* loaded from: classes2.dex */
public final class C32845p0 {

    /* compiled from: QuickAccessAllFiltersCoachMark.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hr2.p0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f123716d;

        /* renamed from: e */
        public final /* synthetic */ long f123717e;

        /* renamed from: f */
        public final /* synthetic */ AttachMarketingCoachMarkContent f123718f;

        /* renamed from: g */
        public final /* synthetic */ EnumC25554j f123719g;

        /* compiled from: QuickAccessAllFiltersCoachMark.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.quickaccess.QuickAccessAllFiltersCoachMarkKt$AllFiltersCoachMark$2$1$1", m123675f = "QuickAccessAllFiltersCoachMark.kt", m123676l = {64}, m123677m = "invokeSuspend")
        /* renamed from: hr2.p0$a$a, reason: collision with other inner class name */
        public static final class C89764a extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f123720d;

            /* renamed from: e */
            public /* synthetic */ Object f123721e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f123722f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89764a(InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super C89764a> continuation) {
                super(2, continuation);
                this.f123722f = interfaceC53449i1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: n */
            public static final Unit m97416n(InterfaceC53449i1 interfaceC53449i1, C21061g c21061g) {
                interfaceC53449i1.setValue(Boolean.FALSE);
                return Unit.f159932a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C89764a c89764a = new C89764a(this.f123722f, continuation);
                c89764a.f123721e = obj;
                return c89764a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f123720d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f123721e;
                    final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f123722f;
                    Function1 function1 = new Function1() { // from class: hr2.o0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return C32845p0.a.C89764a.m97416n(interfaceC53449i1, (C21061g) obj2);
                        }
                    };
                    this.f123720d = 1;
                    if (C1934q0.m7069j(interfaceC45853e0, null, null, null, function1, this, 7, null) == objM68194g) {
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
            public final Object invoke(InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
                return ((C89764a) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public a(InterfaceC53449i1<Boolean> interfaceC53449i1, long j14, AttachMarketingCoachMarkContent attachMarketingCoachMarkContent, EnumC25554j enumC25554j) {
            this.f123716d = interfaceC53449i1;
            this.f123717e = j14;
            this.f123718f = attachMarketingCoachMarkContent;
            this.f123719g = enumC25554j;
        }

        /* renamed from: h */
        public static final long m97411h(InterfaceC53449i1<C21061g> interfaceC53449i1) {
            return interfaceC53449i1.getValue().getPackedValue();
        }

        /* renamed from: i */
        public static final void m97412i(InterfaceC53449i1<InterfaceC3348w> interfaceC53449i1, InterfaceC3348w interfaceC3348w) {
            interfaceC53449i1.setValue(interfaceC3348w);
        }

        /* renamed from: k */
        public static final Unit m97413k(InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w coordinates) {
            Intrinsics.checkNotNullParameter(coordinates, "coordinates");
            m97412i(interfaceC53449i1, coordinates);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m97414g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1782488144, i14, -1, "com.eg.shareduicomponents.sortandfilter.quickaccess.AllFiltersCoachMark.<anonymous> (QuickAccessAllFiltersCoachMark.kt:59)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
            Unit unit = Unit.f159932a;
            interfaceC3048a.mo12271u(756717960);
            InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f123716d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new C89764a(interfaceC53449i1, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C45869m0.m144485d(modifierM7571f, unit, (Function2) objMo12199O), "QuickAccessAllFiltersCoachMark");
            long j14 = this.f123717e;
            AttachMarketingCoachMarkContent attachMarketingCoachMarkContent = this.f123718f;
            EnumC25554j enumC25554j = this.f123719g;
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2024l c2024l = C2024l.f10204a;
            interfaceC3048a.mo12271u(-315911559);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(C21061g.m61887d(C21061g.INSTANCE.m61908c()), null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-315908922);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            final InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048a.mo12262r();
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            interfaceC3048a.mo12271u(-315902409);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (objMo12199O4 == companion2.m12453a()) {
                objMo12199O4 = new Function1() { // from class: hr2.n0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C32845p0.a.m97413k(interfaceC53449i13, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(modifierM7573h, (Function1) objMo12199O4);
            float fM134769v = C42759h.m134760k(((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6766x(C21061g.m61896m(j14) - C21061g.m61896m(m97411h(interfaceC53449i12)))).m134769v();
            interfaceC3048a.mo12271u(-315893700);
            float fM134762p = C42759h.m134762p(((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6766x(C21061g.m61897n(j14)) + C18518c.f60317a.m48152F5(interfaceC3048a, C18518c.f60318b));
            interfaceC3048a.mo12262r();
            Modifier modifierM7643d = C2066z0.m7643d(modifierM14150a, fM134769v, fM134762p);
            InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion3.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7643d);
            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h2, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C25553i.m75812h(c2024l.mo7508d(companion, companion3.m12812o()), attachMarketingCoachMarkContent, enumC25554j, C32864t.f123877a.m97574a(), interfaceC3048a, 3072, 0);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m97414g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: c */
    public static final void m97406c(@NotNull final Pair<C21061g, Integer> allFilterPillPositionData, @NotNull AttachMarketingCoachMarkContent coachMarkData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final AttachMarketingCoachMarkContent attachMarketingCoachMarkContent;
        Intrinsics.checkNotNullParameter(allFilterPillPositionData, "allFilterPillPositionData");
        Intrinsics.checkNotNullParameter(coachMarkData, "coachMarkData");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2073830994);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(allFilterPillPositionData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(coachMarkData) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            attachMarketingCoachMarkContent = coachMarkData;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2073830994, i15, -1, "com.eg.shareduicomponents.sortandfilter.quickaccess.AllFiltersCoachMark (QuickAccessAllFiltersCoachMark.kt:44)");
            }
            long packedValue = allFilterPillPositionData.m122967a().getPackedValue();
            EnumC25554j enumC25554j = allFilterPillPositionData.m122968b().intValue() < 2 ? EnumC25554j.f92202d : EnumC25554j.f92203e;
            interfaceC3048aMo12172C.mo12271u(969296948);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
                interfaceC3048aMo12172C.mo12271u(969303539);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: hr2.l0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C32845p0.m97407d(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                attachMarketingCoachMarkContent = coachMarkData;
                C9068b.m35798d(true, true, (Function0) objMo12199O2, C76975c.m241308e(1782488144, true, new a(interfaceC53449i1, packedValue, attachMarketingCoachMarkContent, enumC25554j), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 3510, 0);
            } else {
                attachMarketingCoachMarkContent = coachMarkData;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hr2.m0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32845p0.m97408e(allFilterPillPositionData, attachMarketingCoachMarkContent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m97407d(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m97408e(Pair pair, AttachMarketingCoachMarkContent attachMarketingCoachMarkContent, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m97406c(pair, attachMarketingCoachMarkContent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final boolean m97409f(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return abstractC74583o.resolveExperiment(EnumC78671a.f322448R1.getId()).isVariant1();
    }
}
