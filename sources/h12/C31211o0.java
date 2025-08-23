package h12;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import g12.DipCardsTypes;
import g12.DipData;
import g12.DipDestinations;
import h12.C31211o0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p396l2.C42769r;
import s72.C68042r;
import tz2.InterfaceC74590v;

/* compiled from: DipCard.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u001a[\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u000228\u0010\f\u001a4\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0015\u0012\u0013\u0018\u00010\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012²\u0006\u000e\u0010\u0010\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0011\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lg12/b;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "url", "Lke/l;", "analytics", "", "onAction", "d", "(Lg12/b;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "engagement_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: h12.o0 */
/* loaded from: classes19.dex */
public final class C31211o0 {

    /* compiled from: DipCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: h12.o0$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DipData f116904d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f116905e;

        /* renamed from: f */
        public final /* synthetic */ Function2<String, ClientSideAnalytics, Unit> f116906f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(DipData dipData, InterfaceC74590v interfaceC74590v, Function2<? super String, ? super ClientSideAnalytics, Unit> function2) {
            this.f116904d = dipData;
            this.f116905e = interfaceC74590v;
            this.f116906f = function2;
        }

        /* renamed from: i */
        public static final Unit m93031i(InterfaceC74590v interfaceC74590v, DipData dipData, int i14) {
            C68042r.m213549l(interfaceC74590v, dipData.m85592c().get(i14).getDipTabsAnalytics());
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m93032k(Function2 function2, DipDestinations dipDestinations) {
            function2.invoke(dipDestinations.getDipDestinationButtonAction(), dipDestinations.getDipDestinationButtonAnalytics());
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m93033h(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            InterfaceC3048a interfaceC3048a2;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1637950124, i14, -1, "com.eg.shareduicomponents.engagement.dip.ui.DipCard.<anonymous> (DipCard.kt:48)");
            }
            final DipData dipData = this.f116904d;
            final InterfaceC74590v interfaceC74590v = this.f116905e;
            final Function2<String, ClientSideAnalytics, Unit> function2 = this.f116906f;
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
            C31230y.m93116x(dipData.getDipHeading(), interfaceC3048a, 0);
            List<DipDestinations> listM85592c = dipData.m85592c();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM85592c, 10));
            Iterator<T> it4 = listM85592c.iterator();
            while (it4.hasNext()) {
                arrayList.add(((DipDestinations) it4.next()).getDipDestinationsTitle());
            }
            interfaceC3048a.mo12271u(-2066122001);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion3.m12453a()) {
                objMo12199O = C53513x2.m167685f(0, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-2066118831);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC74590v) | interfaceC3048a.mo12203Q(dipData);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion3.m12453a()) {
                objMo12199O2 = new Function1() { // from class: h12.m0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C31211o0.a.m93031i(interfaceC74590v, dipData, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C31230y.m93078S(arrayList, interfaceC53449i1, (Function1) objMo12199O2, interfaceC3048a, 48);
            final DipDestinations dipDestinations = (DipDestinations) CollectionsKt.m123365x0(dipData.m85592c(), ((Number) interfaceC53449i1.getValue()).intValue());
            interfaceC3048a.mo12271u(-2066111986);
            if (dipDestinations != null) {
                List<DipCardsTypes> listM85596d = dipDestinations.m85596d();
                String dipDestinationButton = dipDestinations.getDipDestinationButton();
                interfaceC3048a.mo12271u(19787836);
                boolean zMo12268t = interfaceC3048a.mo12268t(function2) | interfaceC3048a.mo12203Q(dipDestinations);
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O3 == companion3.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: h12.n0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C31211o0.a.m93032k(function2, dipDestinations);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a2 = interfaceC3048a;
                C31197h0.m93009p(listM85596d, dipDestinationButton, (Function0) objMo12199O3, function2, interfaceC3048a2, 0);
            } else {
                interfaceC3048a2 = interfaceC3048a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m93033h(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m93021d(@org.jetbrains.annotations.NotNull final g12.DipData r21, androidx.compose.p019ui.Modifier r22, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.String, ? super ke.ClientSideAnalytics, kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h12.C31211o0.m93021d(g12.b, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final int m93022e(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: f */
    public static final Unit m93023f(DipData dipData, Modifier modifier, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m93021d(dipData, modifier, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m93024g(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: h */
    public static final int m93025h(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: i */
    public static final void m93026i(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: j */
    public static final Unit m93027j(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m93026i(interfaceC53449i1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m93024g(interfaceC53449i12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m93028k(InterfaceC74590v interfaceC74590v, DipData dipData) {
        C68042r.m213549l(interfaceC74590v, dipData.getDipAnalytics());
        return Unit.f159932a;
    }
}
