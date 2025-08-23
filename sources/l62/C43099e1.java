package l62;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.material.C2809s0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import dd3.EnumC21643f;
import du3.C23268a;
import ge.EgdsHeading;
import ge.EgdsTextWrapper;
import java.util.List;
import kb3.EnumC39133a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ww0;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p603sq.FlightsOneClickFareUpgradeLoadingQuery;
import p607t1.C71326e;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59869c;
import qq1.C62927i0;
import qr1.C62963h;
import s72.C68031g;
import s72.C68032h;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;

/* compiled from: OneClickFareUpgradeLoading.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u000f\u0010\u0011\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0019²\u0006\u0014\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00178\nX\u008a\u0084\u0002"}, m122960d2 = {"Ll62/w;", "oneClickFareUpgradeDataHelper", "Ll62/k1;", "viewModel", "", "n", "(Ll62/w;Ll62/k1;Landroidx/compose/runtime/a;II)V", "Lsq/b$b;", "data", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "j", "(Lsq/b$b;ILandroidx/compose/runtime/a;I)V", "Lsq/b$g;", "cardData", "l", "(Lsq/b$g;Landroidx/compose/runtime/a;I)V", "h", "(Landroidx/compose/runtime/a;I)V", "Ll62/f1;", "oneClickFareUpgradeTitle", "q", "(Ll62/f1;Landroidx/compose/runtime/a;I)V", "Luz2/d;", "loadingDataState", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l62.e1 */
/* loaded from: classes19.dex */
public final class C43099e1 {

    /* compiled from: OneClickFareUpgradeLoading.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l62.e1$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ FlightsOneClickFareUpgradeLoadingQuery.OneClickFareUpgradeCard f171868d;

        public a(FlightsOneClickFareUpgradeLoadingQuery.OneClickFareUpgradeCard oneClickFareUpgradeCard) {
            this.f171868d = oneClickFareUpgradeCard;
        }

        /* renamed from: a */
        public final void m135851a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-445076117, i14, -1, "com.eg.shareduicomponents.flights.oneclickfareupgrade.OCULoadingCard.<anonymous>.<anonymous> (OneClickFareUpgradeLoading.kt:102)");
            }
            C43099e1.m135842l(this.f171868d, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m135851a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: OneClickFareUpgradeLoading.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.oneclickfareupgrade.OneClickFareUpgradeLoadingKt$OneClickFareUpgradeLoading$1$1", m123675f = "OneClickFareUpgradeLoading.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: l62.e1$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f171869d;

        /* renamed from: e */
        public final /* synthetic */ C43117k1 f171870e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C43117k1 c43117k1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f171870e = c43117k1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f171870e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f171869d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C43117k1.m135876H3(this.f171870e, null, 1, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: h */
    public static final void m135838h(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1802178020);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1802178020, i14, -1, "com.eg.shareduicomponents.flights.oneclickfareupgrade.OCUInitialLoading (OneClickFareUpgradeLoading.kt:131)");
            }
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C43088b.f171840a.m135819a(), 2, null), EnumC68177b.f272713e, null, null, EnumC68178c.f272728e, false, false, 108, null), C3519q2.m15206a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48263T4(interfaceC3048aMo12172C, C18518c.f60318b)), "FlightsOneClickFareUpgradeLoadingCard"), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: l62.y0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C43099e1.m135839i(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m135839i(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m135838h(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m135840j(@NotNull final FlightsOneClickFareUpgradeLoadingQuery.Data data, final int i14, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        List<FlightsOneClickFareUpgradeLoadingQuery.OneClickFareUpgradeCard> listM217221c;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-698169597);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-698169597, i16, -1, "com.eg.shareduicomponents.flights.oneclickfareupgrade.OCULoadingCard (OneClickFareUpgradeLoading.kt:89)");
            }
            FlightsOneClickFareUpgradeLoadingQuery.FlightsOneClickFareUpgrade flightsOneClickFareUpgrade = data.getFlightsDetail().getFlightsOneClickFareUpgrade();
            FlightsOneClickFareUpgradeLoadingQuery.OneClickFareUpgradeCard oneClickFareUpgradeCard = (flightsOneClickFareUpgrade == null || (listM217221c = flightsOneClickFareUpgrade.m217221c()) == null) ? null : (FlightsOneClickFareUpgradeLoadingQuery.OneClickFareUpgradeCard) CollectionsKt.m123365x0(listM217221c, i14);
            if (oneClickFareUpgradeCard != null) {
                C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(-445076117, true, new a(oneClickFareUpgradeCard), interfaceC3048aMo12172C, 54), 2, null), EnumC68177b.f272713e, null, null, EnumC68178c.f272728e, false, false, 108, null), C3519q2.m15206a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48263T4(interfaceC3048aMo12172C, C18518c.f60318b)), "FlightsOneClickFareUpgradeLoadingCard"), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: l62.c1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C43099e1.m135841k(data, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m135841k(FlightsOneClickFareUpgradeLoadingQuery.Data data, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m135840j(data, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m135842l(@NotNull final FlightsOneClickFareUpgradeLoadingQuery.OneClickFareUpgradeCard cardData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1417084277);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(cardData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1417084277, i15, -1, "com.eg.shareduicomponents.flights.oneclickfareupgrade.OCULoadingContent (OneClickFareUpgradeLoading.kt:111)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(modifierM7571f, c18518c.m48144E5(interfaceC3048aMo12172C, i16));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            OneClickFareUpgradeTitle oneClickFareUpgradeTitleM136028a = C43143w0.m136028a(cardData);
            interfaceC3048aMo12172C.mo12271u(1009158234);
            EgdsTextWrapper egdsTextWrapper = oneClickFareUpgradeTitleM136028a.getEgdsTextWrapper();
            interfaceC3048aMo12172C.mo12271u(1009159402);
            if (egdsTextWrapper != null) {
                m135847q(oneClickFareUpgradeTitleM136028a, interfaceC3048aMo12172C, 0);
                C2809s0.m11172a(C1998d1.m7350m(companion, 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i16), 1, null), 0L, 0.0f, 0.0f, interfaceC3048aMo12172C, 0, 14);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12262r();
            C18449p0.m46231a(EnumC21643f.f74846d, null, null, interfaceC3048aMo12172C, 6, 6);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48183J4(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            C18449p0.m46231a(EnumC21643f.f74847e, null, null, interfaceC3048aMo12172C, 6, 6);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: l62.d1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C43099e1.m135843m(cardData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m135843m(FlightsOneClickFareUpgradeLoadingQuery.OneClickFareUpgradeCard oneClickFareUpgradeCard, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m135842l(oneClickFareUpgradeCard, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01c9  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m135844n(@org.jetbrains.annotations.NotNull final l62.OneClickFareUpgradeDataHelper r11, final l62.C43117k1 r12, androidx.compose.runtime.InterfaceC3048a r13, final int r14, final int r15) {
        /*
            Method dump skipped, instructions count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l62.C43099e1.m135844n(l62.w, l62.k1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: o */
    public static final AbstractC76863d<FlightsOneClickFareUpgradeLoadingQuery.Data> m135845o(InterfaceC53426d3<? extends AbstractC76863d<FlightsOneClickFareUpgradeLoadingQuery.Data>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: p */
    public static final Unit m135846p(OneClickFareUpgradeDataHelper oneClickFareUpgradeDataHelper, C43117k1 c43117k1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m135844n(oneClickFareUpgradeDataHelper, c43117k1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m135847q(@NotNull final OneClickFareUpgradeTitle oneClickFareUpgradeTitle, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Modifier.Companion companion;
        Intrinsics.checkNotNullParameter(oneClickFareUpgradeTitle, "oneClickFareUpgradeTitle");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(642205153);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(oneClickFareUpgradeTitle) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(642205153, i15, -1, "com.eg.shareduicomponents.flights.oneclickfareupgrade.OneClickFareUpgradeTitle (OneClickFareUpgradeLoading.kt:156)");
            }
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion2, 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(-599433502);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(oneClickFareUpgradeTitle);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: l62.z0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C43099e1.m135848r(oneClickFareUpgradeTitle, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(modifierM7573h, true, (Function1) objMo12199O);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241497e);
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
            Icon icon = oneClickFareUpgradeTitle.getIcon();
            interfaceC3048aMo12172C.mo12271u(-462281099);
            if (icon == null) {
                companion = companion2;
            } else {
                Integer numM195972m = C62963h.m195972m(icon.getToken(), "icon__", interfaceC3048aMo12172C, 48, 0);
                interfaceC3048aMo12172C.mo12271u(-462278195);
                if (numM195972m == null) {
                    companion = companion2;
                } else {
                    AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(numM195972m.intValue(), interfaceC3048aMo12172C, 0);
                    EnumC59869c enumC59869cM213511b = C68032h.m213511b(icon.getTheme());
                    companion = companion2;
                    C18470y.m46501b(abstractC31158cM223049c, C68031g.m213507b(icon.getSize()), C1998d1.m7352o(companion2, 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 11, null), null, enumC59869cM213511b, interfaceC3048aMo12172C, 0, 8);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            EgdsTextWrapper egdsTextWrapper = oneClickFareUpgradeTitle.getEgdsTextWrapper();
            interfaceC3048aMo12172C.mo12271u(-462266157);
            if (egdsTextWrapper != null) {
                Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 11, null);
                interfaceC3048aMo12172C.mo12271u(1305040121);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: l62.a1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C43099e1.m135849s((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                C62927i0.m195871c(C77028m.m241495c(modifierM7352o, (Function1) objMo12199O2), egdsTextWrapper, null, null, null, EnumC39133a.f151750h.getMaxLines(), 0, null, null, interfaceC3048a2, 0, 476);
                interfaceC3048aMo12172C = interfaceC3048a2;
                ww0 fareNameAvailable = oneClickFareUpgradeTitle.getFareNameAvailable();
                interfaceC3048aMo12172C.mo12271u(-462256061);
                if (fareNameAvailable != null) {
                    interfaceC3048aMo12172C.mo12271u(1305045214);
                    if (fareNameAvailable == ww0.f205722h) {
                        C18449p0.m46231a(EnumC21643f.f74847e, null, null, interfaceC3048aMo12172C, 6, 6);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: l62.b1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C43099e1.m135850t(oneClickFareUpgradeTitle, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m135848r(OneClickFareUpgradeTitle oneClickFareUpgradeTitle, InterfaceC77038w semantics) {
        EgdsHeading egdsHeading;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        EgdsTextWrapper egdsTextWrapper = oneClickFareUpgradeTitle.getEgdsTextWrapper();
        String text = (egdsTextWrapper == null || (egdsHeading = egdsTextWrapper.getEgdsHeading()) == null) ? null : egdsHeading.getText();
        if (text == null) {
            text = "";
        }
        C77035t.m241632d0(semantics, text);
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m135849s(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m135850t(OneClickFareUpgradeTitle oneClickFareUpgradeTitle, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m135847q(oneClickFareUpgradeTitle, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
