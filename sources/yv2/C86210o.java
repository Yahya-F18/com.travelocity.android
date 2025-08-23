package yv2;

import a03.InterfaceC0087n;
import a90.TripsUIActionGroupCard;
import a90.TripsUICardActionGroup;
import a90.TripsUIPillActionGroup;
import androidx.compose.foundation.layout.C1997d0;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.layout.InterfaceC2022k0;
import androidx.compose.foundation.lazy.C2079a0;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18439k0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import db0.TripsUIScheduleItemSheet;
import db0.TripsUITripScheduleTripItemPrimer;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90463m0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma3.C46540c;
import md0.ContextInput;
import md0.GraphQLPairInput;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import na3.AbstractC53901a;
import na3.CarouselFreeScrollItemSpacingStyle;
import na3.CarouselFreeScrollPeekStyle;
import na3.CarouselFreeScrollVisibleItemStyle;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qr1.C62963h;
import rz2.C66892f0;
import rz2.C66903q;
import s72.C68031g;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68178c;
import t50.TripsUISheetToolbar;
import t50.TripsUITag;
import t50.TripsUITagFilterAction;
import tv2.AbstractC74249l0;
import tv2.C74231c0;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vj0.InterfaceC77835d;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;
import y80.SharedUIAndroid_TripActionGroupQuery;
import yv2.C86210o;

/* compiled from: TripActionGroupView.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\u001a\u0093\u0001\u0010\u0013\u001a\u00020\u000f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a+\u0010\u0017\u001a\u00020\u000f2\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a-\u0010\u001d\u001a\u00020\u000f2\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u0019H\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001a%\u0010\"\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0003¢\u0006\u0004\b\"\u0010#\u001a%\u0010&\u001a\u00020\u000f2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u001f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0003¢\u0006\u0004\b&\u0010'\u001a%\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001b0(2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b)\u0010*\u001a5\u0010,\u001a\u00020+2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0005H\u0003¢\u0006\u0004\b,\u0010-\"\u0018\u00101\u001a\u00020.*\u00020 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u00100\"\u001a\u00105\u001a\u0004\u0018\u000102*\u00020 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b3\u00104\"\u0018\u00108\u001a\u00020\u0002*\u00020 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b6\u00107\"\u0018\u0010:\u001a\u00020\u0002*\u00020 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b9\u00107\"*\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<\"*\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u001f*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b=\u0010<¨\u0006@²\u0006\u0010\u0010>\u001a\u0004\u0018\u00010\u00028\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010?\u001a\u00020.8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lmd0/u40;", "context", "", "viewModelKey", "groupCategory", "", "groupIdentifiers", "launchedEffectKey", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "Lkotlin/Function0;", "", "onStart", "onComplete", "onError", "t", "(Lmd0/u40;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Lwz2/a;Luz2/f;Lvz2/e;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)V", "Landroidx/compose/ui/Modifier;", "modifier", "z", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lvz2/e;Landroidx/compose/runtime/a;II)V", "Ln0/d3;", "Luz2/d;", "Ly80/a$b;", "state", "A", "(Landroidx/compose/ui/Modifier;Ln0/d3;Landroidx/compose/runtime/a;II)V", "", "La90/r$a;", "pills", "o", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Landroidx/compose/runtime/a;I)V", "La90/o$a;", "cards", "k", "(Ljava/util/List;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "La03/n;", "R", "(Ljava/lang/String;Lvz2/e;Landroidx/compose/runtime/a;I)La03/n;", "Ly80/a;", "O", "(Lmd0/u40;Ljava/lang/String;Ljava/util/Map;Landroidx/compose/runtime/a;II)Ly80/a;", "", "P", "(La90/r$a;)Z", "selected", "Lt50/k4;", "Q", "(La90/r$a;)Lt50/k4;", "tag", "L", "(La90/r$a;)Ljava/lang/String;", "id", "M", PillElement.JSON_PROPERTY_LABEL, "N", "(Ln0/d3;)Ljava/util/List;", "K", "selectedPill", "onClickSchedulePlan", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yv2.o */
/* loaded from: classes2.dex */
public final class C86210o {

    /* compiled from: TripActionGroupView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: yv2.o$a */
    public static final class a implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<TripsUICardActionGroup.Card> f355851d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f355852e;

        /* compiled from: TripActionGroupView.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: yv2.o$a$a, reason: collision with other inner class name */
        public static final class C90347a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ TripsUIActionGroupCard f355853d;

            public C90347a(TripsUIActionGroupCard tripsUIActionGroupCard) {
                this.f355853d = tripsUIActionGroupCard;
            }

            /* renamed from: h */
            public static final Unit m270672h(InterfaceC77038w clearAndSetSemantics) {
                Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m270673g(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-920886757, i14, -1, "com.eg.shareduicomponents.trips.tripActionGroup.CardsActionGroup.<anonymous>.<anonymous>.<anonymous> (TripActionGroupView.kt:212)");
                }
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
                C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
                InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
                TripsUIActionGroupCard tripsUIActionGroupCard = this.f355853d;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7421b, bVarM12804g, interfaceC3048a, 54);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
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
                Integer numM195972m = C62963h.m195972m(tripsUIActionGroupCard.getIcon().getIcon().getToken(), null, interfaceC3048a, 0, 1);
                interfaceC3048a.mo12271u(1520360952);
                if (numM195972m != null) {
                    C18470y.m46500a(numM195972m.intValue(), C68031g.m213507b(tripsUIActionGroupCard.getIcon().getIcon().getSize()), null, null, Integer.valueOf(EnumC52075c.f208134e.getColor()), interfaceC3048a, 0, 12);
                }
                interfaceC3048a.mo12262r();
                C2049t1.m7612a(C1998d1.m7348k(companion, C18518c.f60317a.m48469t5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
                interfaceC3048a.mo12271u(1520379086);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: yv2.n
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C86210o.a.C90347a.m270672h((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C18465v0.m46468a(tripsUIActionGroupCard.getPrimary(), new AbstractC52073a.a(null, null, 0, null, 15, null), C77028m.m241495c(companion, (Function1) objMo12199O), 0, 0, null, interfaceC3048a, AbstractC52073a.a.f208125f << 3, 56);
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m270673g(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a(List<TripsUICardActionGroup.Card> list, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f355851d = list;
            this.f355852e = interfaceC53449i1;
        }

        /* renamed from: k */
        public static final Unit m270667k(TripsUIActionGroupCard tripsUIActionGroupCard, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
            C77035t.m241632d0(semantics, tripsUIActionGroupCard.getPrimary());
            return Unit.f159932a;
        }

        /* renamed from: m */
        public static final Unit m270668m(TripsUIActionGroupCard tripsUIActionGroupCard, InterfaceC53449i1 interfaceC53449i1) {
            if (tripsUIActionGroupCard.getAction().getTripsUIActionGroupCardAction().getTripsUIScheduleItemSheet() != null) {
                C86210o.m270650m(interfaceC53449i1, true);
            }
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m270669n(InterfaceC53449i1 interfaceC53449i1) {
            C86210o.m270650m(interfaceC53449i1, false);
            return Unit.f159932a;
        }

        /* renamed from: i */
        public final void m270670i(InterfaceC2021k EGDSCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            TripsUIScheduleItemSheet tripsUIScheduleItemSheet;
            Intrinsics.checkNotNullParameter(EGDSCarousel, "$this$EGDSCarousel");
            if ((i15 & 48) == 0) {
                i16 = i15 | (interfaceC3048a.mo12283y(i14) ? 32 : 16);
            } else {
                i16 = i15;
            }
            if ((i16 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-932041843, i16, -1, "com.eg.shareduicomponents.trips.tripActionGroup.CardsActionGroup.<anonymous>.<anonymous> (TripActionGroupView.kt:207)");
            }
            final TripsUIActionGroupCard tripsUIActionGroupCard = this.f355851d.get(i14).getTripsUIActionGroupCard();
            EGDSCardAttributes eGDSCardAttributes = new EGDSCardAttributes(new EGDSCardContent(true, null, C76975c.m241308e(-920886757, true, new C90347a(tripsUIActionGroupCard), interfaceC3048a, 54), 2, null), null, null, null, EnumC68178c.f272728e, false, false, 110, null);
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(650851638);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(tripsUIActionGroupCard);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: yv2.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C86210o.a.m270667k(tripsUIActionGroupCard, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), 0.0f, 1, null), "TripActionGroupView_Card");
            interfaceC3048a.mo12271u(650843427);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(tripsUIActionGroupCard);
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f355852e;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: yv2.l
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C86210o.a.m270668m(tripsUIActionGroupCard, interfaceC53449i1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C18436j.m46018h(eGDSCardAttributes, modifierM15206a, (Function0) objMo12199O2, interfaceC3048a, EGDSCardAttributes.f272704i, 0);
            interfaceC3048a.mo12271u(650862048);
            C20475j c20475j = new C20475j();
            int i17 = C20475j.f70343e;
            c20475j.m59707d(interfaceC3048a, i17);
            interfaceC3048a.mo12262r();
            if (C86210o.m270649l(this.f355852e) && (tripsUIScheduleItemSheet = tripsUIActionGroupCard.getAction().getTripsUIActionGroupCardAction().getTripsUIScheduleItemSheet()) != null) {
                final InterfaceC53449i1<Boolean> interfaceC53449i12 = this.f355852e;
                TripsUITripScheduleTripItemPrimer tripsUITripScheduleTripItemPrimer = tripsUIScheduleItemSheet.getPrimer().getTripsUITripScheduleItemPrimer().getTripsUITripScheduleTripItemPrimer();
                interfaceC3048a.mo12271u(650870965);
                if (tripsUITripScheduleTripItemPrimer != null) {
                    TripsUISheetToolbar tripsUISheetToolbar = tripsUIScheduleItemSheet.getToolbar().getTripsUISheetToolbar();
                    interfaceC3048a.mo12271u(1520421035);
                    Object objMo12199O3 = interfaceC3048a.mo12199O();
                    if (objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O3 = new Function0() { // from class: yv2.m
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C86210o.a.m270669n(interfaceC53449i12);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O3);
                    }
                    interfaceC3048a.mo12262r();
                    C90463m0.m270801B((Function0) objMo12199O3, tripsUITripScheduleTripItemPrimer, c20475j, tripsUISheetToolbar, interfaceC3048a, (i17 << 6) | 6, 0);
                }
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m270670i(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripActionGroupView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: yv2.o$b */
    public static final class b implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<TripsUIPillActionGroup.Pill> f355854d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<String> f355855e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f355856f;

        public b(List<TripsUIPillActionGroup.Pill> list, InterfaceC53449i1<String> interfaceC53449i1, InterfaceC77835d interfaceC77835d) {
            this.f355854d = list;
            this.f355855e = interfaceC53449i1;
            this.f355856f = interfaceC77835d;
        }

        /* renamed from: h */
        public static final Unit m270675h(TripsUIPillActionGroup.Pill pill, InterfaceC77835d interfaceC77835d, InterfaceC53449i1 interfaceC53449i1) {
            String key;
            TripsUITag tripsUITagM270636Q = C86210o.m270636Q(pill);
            if (tripsUITagM270636Q != null && (key = tripsUITagM270636Q.getKey()) != null) {
                C86210o.m270654q(interfaceC53449i1, C86210o.m270631L(pill));
                interfaceC77835d.publish(new C74231c0(new C74231c0.Payload(C41062e.m123518e(key))));
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m270676g(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 17) == 16 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1848651278, i14, -1, "com.eg.shareduicomponents.trips.tripActionGroup.PillsActionGroup.<anonymous> (TripActionGroupView.kt:165)");
            }
            List<TripsUIPillActionGroup.Pill> list = this.f355854d;
            final InterfaceC53449i1<String> interfaceC53449i1 = this.f355855e;
            final InterfaceC77835d interfaceC77835d = this.f355856f;
            for (final TripsUIPillActionGroup.Pill pill : list) {
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "TripActionGroupView_Pill");
                String strM270632M = C86210o.m270632M(pill);
                boolean zM123810e = Intrinsics.m123810e(C86210o.m270653p(interfaceC53449i1), C86210o.m270631L(pill));
                interfaceC3048a2.mo12271u(692241559);
                boolean zMo12203Q = interfaceC3048a2.mo12203Q(pill) | interfaceC3048a2.mo12268t(interfaceC53449i1) | interfaceC3048a2.mo12203Q(interfaceC77835d);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: yv2.p
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C86210o.b.m270675h(pill, interfaceC77835d, interfaceC53449i1);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                interfaceC3048a2.mo12262r();
                C18439k0.m46044c(strM270632M, zM123810e, modifierM15206a, null, null, false, null, false, null, (Function0) objMo12199O, interfaceC3048a2, 384, 504);
                interfaceC3048a2 = interfaceC3048a;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m270676g(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripActionGroupView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripActionGroup.TripActionGroupViewKt$TripActionGroupData$5$1", m123675f = "TripActionGroupView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: yv2.o$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f355857d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<SharedUIAndroid_TripActionGroupQuery.Data> f355858e;

        /* renamed from: f */
        public final /* synthetic */ SharedUIAndroid_TripActionGroupQuery f355859f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f355860g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f355861h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC0087n<SharedUIAndroid_TripActionGroupQuery.Data> interfaceC0087n, SharedUIAndroid_TripActionGroupQuery sharedUIAndroid_TripActionGroupQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f355858e = interfaceC0087n;
            this.f355859f = sharedUIAndroid_TripActionGroupQuery;
            this.f355860g = enumC81214a;
            this.f355861h = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f355858e, this.f355859f, this.f355860g, this.f355861h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f355857d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f355858e.mo242w(this.f355859f, this.f355860g, this.f355861h, true, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final void m270620A(final Modifier modifier, @NotNull final InterfaceC53426d3<? extends AbstractC76863d<SharedUIAndroid_TripActionGroupQuery.Data>> state, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1099273576);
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
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1099273576, i16, -1, "com.eg.shareduicomponents.trips.tripActionGroup.TripActionGroupView (TripActionGroupView.kt:130)");
            }
            if (state.getValue() instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(-1350237315);
                if (!m270633N(state).isEmpty()) {
                    m270652o(modifier, m270633N(state), interfaceC3048aMo12172C, i16 & 14);
                }
                interfaceC3048aMo12172C.mo12262r();
                if (!m270630K(state).isEmpty()) {
                    m270648k(m270630K(state), modifier, interfaceC3048aMo12172C, (i16 << 3) & 112);
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yv2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86210o.m270622C(modifier, state, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m270621B(Modifier modifier, String str, AbstractC78634e abstractC78634e, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m270663z(modifier, str, abstractC78634e, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m270622C(Modifier modifier, InterfaceC53426d3 interfaceC53426d3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m270620A(modifier, interfaceC53426d3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final List<TripsUICardActionGroup.Card> m270630K(InterfaceC53426d3<? extends AbstractC76863d<SharedUIAndroid_TripActionGroupQuery.Data>> interfaceC53426d3) {
        TripsUICardActionGroup tripsUICardActionGroup;
        SharedUIAndroid_TripActionGroupQuery.Data dataMo240752a = interfaceC53426d3.getValue().mo240752a();
        List<TripsUICardActionGroup.Card> listM997a = null;
        if (dataMo240752a != null && (tripsUICardActionGroup = dataMo240752a.getTripActionGroup().getTripsUIActionGroup().getTripsUICardActionGroup()) != null) {
            listM997a = tripsUICardActionGroup.m997a();
        }
        return listM997a == null ? C41063f.m123527n() : listM997a;
    }

    /* renamed from: L */
    public static final String m270631L(TripsUIPillActionGroup.Pill pill) {
        String id4 = pill.getTripsUIActionGroupPill().getPill().getEGDSBasicPillFragment().getId();
        return id4 == null ? "" : id4;
    }

    /* renamed from: M */
    public static final String m270632M(TripsUIPillActionGroup.Pill pill) {
        String primary = pill.getTripsUIActionGroupPill().getPill().getEGDSBasicPillFragment().getPrimary();
        return primary == null ? "" : primary;
    }

    /* renamed from: N */
    public static final List<TripsUIPillActionGroup.Pill> m270633N(InterfaceC53426d3<? extends AbstractC76863d<SharedUIAndroid_TripActionGroupQuery.Data>> interfaceC53426d3) {
        TripsUIPillActionGroup tripsUIPillActionGroup;
        SharedUIAndroid_TripActionGroupQuery.Data dataMo240752a = interfaceC53426d3.getValue().mo240752a();
        List<TripsUIPillActionGroup.Pill> listM1004a = null;
        if (dataMo240752a != null && (tripsUIPillActionGroup = dataMo240752a.getTripActionGroup().getTripsUIActionGroup().getTripsUIPillActionGroup()) != null) {
            listM1004a = tripsUIPillActionGroup.m1004a();
        }
        return listM1004a == null ? C41063f.m123527n() : listM1004a;
    }

    /* renamed from: O */
    public static final SharedUIAndroid_TripActionGroupQuery m270634O(ContextInput contextInput, String str, Map<String, String> map, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(-1675569840);
        boolean z14 = true;
        if ((i15 & 1) != 0) {
            contextInput = C66892f0.m209675E(interfaceC3048a, 0);
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1675569840, i14, -1, "com.eg.shareduicomponents.trips.tripActionGroup.getQuery (TripActionGroupView.kt:276)");
        }
        interfaceC3048a.mo12271u(1849420023);
        if ((((i14 & 112) ^ 48) <= 32 || !interfaceC3048a.mo12268t(str)) && (i14 & 48) != 32) {
            z14 = false;
        }
        boolean zMo12268t = interfaceC3048a.mo12268t(map) | z14 | interfaceC3048a.mo12268t(contextInput);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                arrayList.add(new GraphQLPairInput(entry.getKey(), entry.getValue()));
            }
            objMo12199O = new SharedUIAndroid_TripActionGroupQuery(contextInput, str, arrayList);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        SharedUIAndroid_TripActionGroupQuery sharedUIAndroid_TripActionGroupQuery = (SharedUIAndroid_TripActionGroupQuery) objMo12199O;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return sharedUIAndroid_TripActionGroupQuery;
    }

    /* renamed from: P */
    public static final boolean m270635P(TripsUIPillActionGroup.Pill pill) {
        return pill.getTripsUIActionGroupPill().getPill().getEGDSBasicPillFragment().getSelected();
    }

    /* renamed from: Q */
    public static final TripsUITag m270636Q(TripsUIPillActionGroup.Pill pill) {
        TripsUITagFilterAction.Tag tag;
        TripsUITagFilterAction tripsUITagFilterAction = pill.getTripsUIActionGroupPill().getAction().getTripsUIActionGroupPillAction().getTripsUITagFilterAction();
        if (tripsUITagFilterAction == null || (tag = tripsUITagFilterAction.getTag()) == null) {
            return null;
        }
        return tag.getTripsUITag();
    }

    /* renamed from: R */
    public static final InterfaceC0087n<SharedUIAndroid_TripActionGroupQuery.Data> m270637R(String str, AbstractC78634e abstractC78634e, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1789618487);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1789618487, i14, -1, "com.eg.shareduicomponents.trips.tripActionGroup.getTripActionGroupViewModel (TripActionGroupView.kt:266)");
        }
        InterfaceC0087n<SharedUIAndroid_TripActionGroupQuery.Data> interfaceC0087nM209701z = C66892f0.m209701z(abstractC78634e, false, false, str, interfaceC3048a, AbstractC78634e.f322198a | ((i14 >> 3) & 14) | ((i14 << 9) & 7168), 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC0087nM209701z;
    }

    /* renamed from: k */
    public static final void m270648k(final List<TripsUICardActionGroup.Card> list, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(779067808);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(779067808, i15, -1, "com.eg.shareduicomponents.trips.tripActionGroup.CardsActionGroup (TripActionGroupView.kt:189)");
            }
            LazyListState lazyListStateM7737c = C2079a0.m7737c(0, 0, interfaceC3048aMo12172C, 6, 2);
            interfaceC3048aMo12172C.mo12271u(1793368178);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C46540c.m146582g(list.size(), C1998d1.m7352o(companion2, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), lazyListStateM7737c, new CarouselFreeScrollItemSpacingStyle(c18518c.m48112A5(interfaceC3048aMo12172C, i16), null), new CarouselFreeScrollVisibleItemStyle(2), new CarouselFreeScrollPeekStyle(c18518c.m48461s5(interfaceC3048aMo12172C, i16), null), new AbstractC53901a.a(c18518c.m48461s5(interfaceC3048aMo12172C, i16), c18518c.m48461s5(interfaceC3048aMo12172C, i16), c18518c.m48380i4(interfaceC3048aMo12172C, i16), null), null, false, false, null, null, null, null, C76975c.m241308e(-932041843, true, new a(list, interfaceC53449i1), interfaceC3048aMo12172C, 54), interfaceC3048a2, (CarouselFreeScrollItemSpacingStyle.f216060d << 9) | 100663296 | (CarouselFreeScrollVisibleItemStyle.f216068d << 12) | (CarouselFreeScrollPeekStyle.f216064d << 15) | (AbstractC53901a.a.f216054e << 18), 24576, 16000);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yv2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86210o.m270651n(list, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final boolean m270649l(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: m */
    public static final void m270650m(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: n */
    public static final Unit m270651n(List list, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m270648k(list, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m270652o(final Modifier modifier, final List<TripsUIPillActionGroup.Pill> list, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Object next;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1543867113);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1543867113, i15, -1, "com.eg.shareduicomponents.trips.tripActionGroup.PillsActionGroup (TripActionGroupView.kt:152)");
            }
            interfaceC3048aMo12172C.mo12271u(1896583182);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(list);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (m270635P((TripsUIPillActionGroup.Pill) next)) {
                            break;
                        }
                    }
                }
                TripsUIPillActionGroup.Pill pill = (TripsUIPillActionGroup.Pill) next;
                objMo12199O = C53513x2.m167685f(pill != null ? m270631L(pill) : null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            Modifier modifierM7573h = C2043r1.m7573h(modifier, 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(1896590612);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: yv2.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C86210o.m270655r((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM7573h, false, (Function1) objMo12199O2, 1, null);
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C1997d0.m7318a(modifierM241498f, c2008g.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i16)), c2008g.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i16)), 0, 0, null, C76975c.m241308e(1848651278, true, new b(list, interfaceC53449i1, interfaceC77835d), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572864, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yv2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86210o.m270656s(modifier, list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final String m270653p(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: q */
    public static final void m270654q(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: r */
    public static final Unit m270655r(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m270656s(Modifier modifier, List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m270652o(modifier, list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:220:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0124  */
    /* JADX WARN: Type inference failed for: r23v1 */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r23v5 */
    /* JADX WARN: Type inference failed for: r6v1, types: [androidx.compose.runtime.a] */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m270657t(md0.ContextInput r25, @org.jetbrains.annotations.NotNull final java.lang.String r26, @org.jetbrains.annotations.NotNull final java.lang.String r27, @org.jetbrains.annotations.NotNull final java.util.Map<java.lang.String, java.lang.String> r28, @org.jetbrains.annotations.NotNull final java.lang.String r29, wz2.EnumC81214a r30, uz2.EnumC76865f r31, vz2.AbstractC78634e r32, kotlin.jvm.functions.Function0<kotlin.Unit> r33, kotlin.jvm.functions.Function0<kotlin.Unit> r34, kotlin.jvm.functions.Function0<kotlin.Unit> r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38, final int r39) {
        /*
            Method dump skipped, instructions count: 963
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yv2.C86210o.m270657t(md0.u40, java.lang.String, java.lang.String, java.util.Map, java.lang.String, wz2.a, uz2.f, vz2.e, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: u */
    public static final Unit m270658u() {
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m270659v() {
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m270660w() {
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m270661x(InterfaceC0087n interfaceC0087n, SharedUIAndroid_TripActionGroupQuery sharedUIAndroid_TripActionGroupQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC74249l0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC0087n.mo242w(sharedUIAndroid_TripActionGroupQuery, enumC81214a, enumC76865f, true, null);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m270662y(ContextInput contextInput, String str, String str2, Map map, String str3, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, Function0 function0, Function0 function02, Function0 function03, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m270657t(contextInput, str, str2, map, str3, enumC81214a, enumC76865f, abstractC78634e, function0, function02, function03, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c7  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m270663z(androidx.compose.p019ui.Modifier r12, @org.jetbrains.annotations.NotNull final java.lang.String r13, vz2.AbstractC78634e r14, androidx.compose.runtime.InterfaceC3048a r15, final int r16, final int r17) {
        /*
            Method dump skipped, instructions count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yv2.C86210o.m270663z(androidx.compose.ui.Modifier, java.lang.String, vz2.e, androidx.compose.runtime.a, int, int):void");
    }
}
