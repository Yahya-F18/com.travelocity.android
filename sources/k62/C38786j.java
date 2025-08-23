package k62;

import android.content.res.Configuration;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2809s0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ca3.C7810a;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import com.google.android.libraries.places.api.model.PlaceTypes;
import du3.C23268a;
import ge.EgdsStandardBadge;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import ke.UiPrimaryButton;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vr0;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p714wr.EGDSStylizedTextFragment;
import p819zq.NearbyAirportOptionsFragment;
import p819zq.NearbyAirportSelectionFragment;
import qq1.C62919e0;
import rz2.C66903q;
import s72.C68038n;
import s72.C68042r;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vb3.AbstractC77610d;
import vb3.EnumC77608b;
import vb3.EnumC77615i;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;

/* compiled from: NearbyAirportsSheet.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a7\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a-\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\f\u0010\r\u001a-\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lk62/b;", "data", "Lkotlin/Function1;", "Lzq/v0$d;", "", "onSelectAirport", "p", "(Landroidx/compose/ui/Modifier;Lk62/b;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lzq/e1$b;", "section", "n", "(Lzq/e1$b;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lzq/v0;", PlaceTypes.AIRPORT, "j", "(Lzq/v0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lge/r7;", "badge", "Ltz2/v;", "tracking", "h", "(Lge/r7;Ltz2/v;Landroidx/compose/runtime/a;I)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: k62.j */
/* loaded from: classes19.dex */
public final class C38786j {

    /* compiled from: NearbyAirportsSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.nearbyAirports.sheet.NearbyAirportsSheetKt$NearbyAirportBadge$1$1", m123675f = "NearbyAirportsSheet.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: k62.j$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f150057d;

        /* renamed from: e */
        public final /* synthetic */ EgdsStandardBadge f150058e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f150059f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(EgdsStandardBadge egdsStandardBadge, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f150058e = egdsStandardBadge;
            this.f150059f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f150058e, this.f150059f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics;
            C23268a.m68194g();
            if (this.f150057d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            EgdsStandardBadge.ImpressionAnalytics impressionAnalytics = this.f150058e.getImpressionAnalytics();
            if (impressionAnalytics != null && (clientSideImpressionEventAnalytics = impressionAnalytics.getClientSideImpressionEventAnalytics()) != null) {
                InterfaceC74590v interfaceC74590v = this.f150059f;
                String referrerId = clientSideImpressionEventAnalytics.getReferrerId();
                String linkName = clientSideImpressionEventAnalytics.getLinkName();
                if (linkName == null) {
                    linkName = "";
                }
                C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics(linkName, referrerId, vr0.f205001h));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: NearbyAirportsSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: k62.j$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ NearbyAirportSelectionFragment.Airport f150060d;

        /* renamed from: e */
        public final /* synthetic */ Function1<NearbyAirportOptionsFragment.MultiItemShoppingAction, Unit> f150061e;

        /* JADX WARN: Multi-variable type inference failed */
        public b(NearbyAirportSelectionFragment.Airport airport, Function1<? super NearbyAirportOptionsFragment.MultiItemShoppingAction, Unit> function1) {
            this.f150060d = airport;
            this.f150061e = function1;
        }

        /* renamed from: a */
        public final void m115965a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1675439821, i14, -1, "com.eg.shareduicomponents.flights.nearbyAirports.sheet.NearbyAirportSection.<anonymous>.<anonymous> (NearbyAirportsSheet.kt:121)");
            }
            C38786j.m115956j(this.f150060d.getNearbyAirportOptionsFragment(), this.f150061e, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m115965a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: NearbyAirportsSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: k62.j$c */
    public static final class c implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ NearbyAirportsSheetData f150062d;

        /* renamed from: e */
        public final /* synthetic */ Function1<NearbyAirportOptionsFragment.MultiItemShoppingAction, Unit> f150063e;

        /* JADX WARN: Multi-variable type inference failed */
        public c(NearbyAirportsSheetData nearbyAirportsSheetData, Function1<? super NearbyAirportOptionsFragment.MultiItemShoppingAction, Unit> function1) {
            this.f150062d = nearbyAirportsSheetData;
            this.f150063e = function1;
        }

        /* renamed from: a */
        public final void m115966a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(528824649, i14, -1, "com.eg.shareduicomponents.flights.nearbyAirports.sheet.NearbyAirportSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (NearbyAirportsSheet.kt:83)");
            }
            List<NearbyAirportSelectionFragment.Section> listM277523a = this.f150062d.getAirportSelectionSheet().m277523a();
            Function1<NearbyAirportOptionsFragment.MultiItemShoppingAction, Unit> function1 = this.f150063e;
            NearbyAirportsSheetData nearbyAirportsSheetData = this.f150062d;
            for (NearbyAirportSelectionFragment.Section section : listM277523a) {
                C38786j.m115960n(section, function1, interfaceC3048a, 0);
                interfaceC3048a.mo12271u(522068733);
                if (Intrinsics.m123810e(CollectionsKt.m123361v0(nearbyAirportsSheetData.getAirportSelectionSheet().m277523a()), section)) {
                    C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48239Q4(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
                }
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m115966a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: h */
    public static final void m115954h(@NotNull final EgdsStandardBadge badge, @NotNull final InterfaceC74590v tracking, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(badge, "badge");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1457948008);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(badge) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1457948008, i15, -1, "com.eg.shareduicomponents.flights.nearbyAirports.sheet.NearbyAirportBadge (NearbyAirportsSheet.kt:226)");
            }
            Boolean bool = Boolean.TRUE;
            interfaceC3048aMo12172C.mo12271u(-29479962);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(badge) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(badge, tracking, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(bool, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "NearbyAirportsSheetBadge");
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C7810a.m32195a(new AbstractC77610d.Standard(EnumC77615i.f316547h, EnumC77608b.f316457k), C3080h.m12843a(C1998d1.m7352o(modifierM15206a, 0.0f, 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 7, null), C2329e.m8720d(c18518c.m48407m(interfaceC3048aMo12172C, i16))), badge.getText(), null, null, interfaceC3048aMo12172C, AbstractC77610d.Standard.f316509e, 24);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: k62.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C38786j.m115955i(badge, tracking, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m115955i(EgdsStandardBadge egdsStandardBadge, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m115954h(egdsStandardBadge, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m115956j(@NotNull final NearbyAirportOptionsFragment airport, @NotNull final Function1<? super NearbyAirportOptionsFragment.MultiItemShoppingAction, Unit> onSelectAirport, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        boolean z14;
        Intrinsics.checkNotNullParameter(airport, "airport");
        Intrinsics.checkNotNullParameter(onSelectAirport, "onSelectAirport");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1352738920);
        int i16 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(airport) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onSelectAirport) ? 32 : 16;
        }
        int i17 = i16;
        if ((i17 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1352738920, i17, -1, "com.eg.shareduicomponents.flights.nearbyAirports.sheet.NearbyAirportOptionContent (NearbyAirportsSheet.kt:137)");
            }
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7573h, c18518c.m48120B5(interfaceC3048aMo12172C, i18), c18518c.m48120B5(interfaceC3048aMo12172C, i18), c18518c.m48120B5(interfaceC3048aMo12172C, i18), 0.0f, 8, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12798a = companion2.m12798a();
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7424e(), cVarM12798a, interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            if (airport.getButton() != null) {
                interfaceC3048aMo12172C.mo12271u(341135347);
                i15 = (((Configuration) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenWidthDp / 2) + 30;
            } else {
                interfaceC3048aMo12172C.mo12271u(341137967);
                i15 = ((Configuration) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenWidthDp;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7559C = C2043r1.m7559C(companion, 0.0f, C42759h.m134762p(i15), 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7559C);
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
            NearbyAirportOptionsFragment.Badge badge = airport.getBadge();
            EgdsStandardBadge egdsStandardBadge = badge != null ? badge.getEgdsStandardBadge() : null;
            interfaceC3048aMo12172C.mo12271u(-2068075407);
            if (egdsStandardBadge != null) {
                m115954h(egdsStandardBadge, tracking, interfaceC3048aMo12172C, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(airport.getPrimary().getEGDSHeadingFragment().getText(), new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.d.f208128f << 3, 60);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48517z5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
            NearbyAirportOptionsFragment.Secondary secondary = (NearbyAirportOptionsFragment.Secondary) CollectionsKt.firstOrNull(airport.m277727f());
            EGDSStylizedTextFragment eGDSStylizedTextFragment = secondary != null ? secondary.getEGDSStylizedTextFragment() : null;
            interfaceC3048aMo12172C.mo12271u(-2068062112);
            if (eGDSStylizedTextFragment != null) {
                C18465v0.m46468a(eGDSStylizedTextFragment.getText(), new AbstractC52073a.b(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 60);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            if (airport.m277728g().isEmpty()) {
                interfaceC3048aMo12172C.mo12271u(314787113);
                z14 = false;
                C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48128C5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(314901813);
                C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12271u(-2068048536);
                for (NearbyAirportOptionsFragment.Tertiary tertiary : airport.m277728g()) {
                    interfaceC3048aMo12172C.mo12271u(-2068046756);
                    EGDSStylizedTextFragment eGDSStylizedTextFragment2 = tertiary.getEGDSStylizedTextFragment();
                    C18465v0.m46468a(eGDSStylizedTextFragment2.getText(), new AbstractC52073a.b(C68038n.m213519a(eGDSStylizedTextFragment2.getWeight()), C62919e0.m195866m(eGDSStylizedTextFragment2.getTheme()), 0, null, 12, null), C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
                    Unit unit3 = Unit.f159932a;
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
                z14 = false;
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            NearbyAirportOptionsFragment.Button button = airport.getButton();
            final UiPrimaryButton uiPrimaryButton = button != null ? button.getUiPrimaryButton() : null;
            interfaceC3048aMo12172C.mo12271u(341193161);
            if (uiPrimaryButton != null) {
                Modifier modifierM7352o2 = C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "NearbyAirportsSheetActionButton"), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null);
                interfaceC3048aMo12172C.mo12271u(-2068017753);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(uiPrimaryButton);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: k62.f
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C38786j.m115957k(uiPrimaryButton, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241495c = C77028m.m241495c(modifierM7352o2, (Function1) objMo12199O);
                EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340253g), null, uiPrimaryButton.getPrimary(), false, false, false, null, 122, null);
                interfaceC3048aMo12172C.mo12271u(-2068004801);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(uiPrimaryButton);
                if ((i17 & 112) == 32) {
                    z14 = true;
                }
                boolean zMo12203Q3 = zMo12203Q2 | z14 | interfaceC3048aMo12172C.mo12203Q(airport);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q3 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: k62.g
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C38786j.m115958l(tracking, uiPrimaryButton, onSelectAirport, airport);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O2, modifierM241495c, null, interfaceC3048aMo12172C, 0, 8);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                Unit unit4 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: k62.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C38786j.m115959m(airport, onSelectAirport, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m115957k(UiPrimaryButton uiPrimaryButton, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        String accessibility = uiPrimaryButton.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(clearAndSetSemantics, accessibility);
        C77035t.m241640h0(clearAndSetSemantics, true);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m115958l(InterfaceC74590v interfaceC74590v, UiPrimaryButton uiPrimaryButton, Function1 function1, NearbyAirportOptionsFragment nearbyAirportOptionsFragment) {
        UiPrimaryButton.Analytics1 analytics = uiPrimaryButton.getAnalytics();
        C68042r.m213549l(interfaceC74590v, analytics != null ? analytics.getClientSideAnalytics() : null);
        function1.invoke(nearbyAirportOptionsFragment.getMultiItemShoppingAction());
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m115959m(NearbyAirportOptionsFragment nearbyAirportOptionsFragment, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m115956j(nearbyAirportOptionsFragment, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m115960n(@NotNull final NearbyAirportSelectionFragment.Section section, @NotNull final Function1<? super NearbyAirportOptionsFragment.MultiItemShoppingAction, Unit> onSelectAirport, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(onSelectAirport, "onSelectAirport");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-382985928);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(section) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onSelectAirport) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-382985928, i15, -1, "com.eg.shareduicomponents.flights.nearbyAirports.sheet.NearbyAirportSection (NearbyAirportsSheet.kt:98)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18465v0.m46468a(section.getTitle(), new AbstractC52073a.c(EnumC52076d.f208150g, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048a2, AbstractC52073a.c.f208127f << 3, 60);
            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048a2, C18518c.f60318b)), interfaceC3048a2, 0);
            for (NearbyAirportSelectionFragment.Airport airport : section.m277528a()) {
                Modifier.Companion companion = Modifier.INSTANCE;
                C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(-1675439821, true, new b(airport, onSelectAirport), interfaceC3048a2, 54), 2, null), airport.getNearbyAirportOptionsFragment().getButton() != null ? EnumC68177b.f272713e : EnumC68177b.f272714f, null, null, EnumC68178c.f272728e, false, false, 108, null), C2043r1.m7573h(companion, 0.0f, 1, null), null, interfaceC3048a2, EGDSCardAttributes.f272704i | 48, 4);
                C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48120B5(interfaceC3048a2, C18518c.f60318b)), interfaceC3048a2, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: k62.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C38786j.m115961o(section, onSelectAirport, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m115961o(NearbyAirportSelectionFragment.Section section, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m115960n(section, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m115962p(Modifier modifier, @NotNull final NearbyAirportsSheetData data, @NotNull final Function1<? super NearbyAirportOptionsFragment.MultiItemShoppingAction, Unit> onSelectAirport, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onSelectAirport, "onSelectAirport");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-537768568);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onSelectAirport) ? 256 : 128;
        }
        int i18 = i16;
        if ((i18 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-537768568, i18, -1, "com.eg.shareduicomponents.flights.nearbyAirports.sheet.NearbyAirportSheet (NearbyAirportsSheet.kt:68)");
            }
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier3);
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
            boolean z14 = false;
            C2809s0.m11172a(null, 0L, 0.0f, 0.0f, interfaceC3048aMo12172C, 0, 15);
            Modifier modifierM7350m = C1998d1.m7350m(C2043r1.m7569d(C3519q2.m15206a(Modifier.INSTANCE, "NearbyAirportsSheet"), 0.0f, 1, null), C18518c.f60317a.m48183J4(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null);
            interfaceC3048aMo12172C.mo12271u(-2105202552);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(data);
            if ((i18 & 896) == 256) {
                z14 = true;
            }
            boolean z15 = z14 | zMo12203Q;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: k62.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C38786j.m115963q(data, onSelectAirport, (InterfaceC2252x) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2080b.m7739a(modifierM7350m, null, null, false, null, null, null, false, (Function1) objMo12199O, interfaceC3048aMo12172C, 0, 254);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: k62.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C38786j.m115964r(modifier3, data, onSelectAirport, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m115963q(NearbyAirportsSheetData nearbyAirportsSheetData, Function1 function1, InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        InterfaceC2252x.m8447f(LazyColumn, null, null, C38777a.f150031a.m115944a(), 3, null);
        InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(528824649, true, new c(nearbyAirportsSheetData, function1)), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m115964r(Modifier modifier, NearbyAirportsSheetData nearbyAirportsSheetData, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m115962p(modifier, nearbyAirportsSheetData, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
