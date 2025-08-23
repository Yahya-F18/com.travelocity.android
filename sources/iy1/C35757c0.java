package iy1;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import hy1.TravelShopResponse;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53512x1;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma3.C46540c;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52076d;
import na3.AbstractC53901a;
import na3.CarouselFreeScrollItemSpacingStyle;
import na3.CarouselFreeScrollPeekStyle;
import na3.CarouselFreeScrollVisibleItemStyle;
import org.jetbrains.annotations.NotNull;
import p396l2.C42769r;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vq1.C78233p;
import vq1.ComposableSize;

/* compiled from: TravelShopEntryPoint.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\u001aD\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, m122960d2 = {"Lhy1/c;", "travelShopResponse", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "url", "", "onAction", "", "canShowLink", "i", "(Lhy1/c;Lkotlin/jvm/functions/Function1;Ljava/lang/Boolean;Landroidx/compose/runtime/a;I)V", "travelShopHeading", "q", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "travelShopDescription", "n", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: iy1.c0 */
/* loaded from: classes18.dex */
public final class C35757c0 {

    /* compiled from: TravelShopEntryPoint.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iy1.c0$a */
    public static final class a implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TravelShopResponse f136871d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f136872e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(TravelShopResponse travelShopResponse, Function1<? super String, Unit> function1) {
            this.f136871d = travelShopResponse;
            this.f136872e = function1;
        }

        /* renamed from: a */
        public final void m106972a(InterfaceC2021k EGDSCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(EGDSCarousel, "$this$EGDSCarousel");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(640758280, i15, -1, "com.eg.shareduicomponents.destination.collections.entrypoint.TravelShopCarouselEntryPoint.<anonymous>.<anonymous> (TravelShopEntryPoint.kt:76)");
            }
            C35785t.m107035x(this.f136871d.m98620b().get(i14), this.f136872e, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m106972a(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: i */
    public static final void m106961i(@NotNull final TravelShopResponse travelShopResponse, @NotNull final Function1<? super String, Unit> onAction, final Boolean bool, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(travelShopResponse, "travelShopResponse");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-643836697);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(travelShopResponse) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onAction) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(bool) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-643836697, i15, -1, "com.eg.shareduicomponents.destination.collections.entrypoint.TravelShopCarouselEntryPoint (TravelShopEntryPoint.kt:36)");
            }
            interfaceC3048aMo12172C.mo12271u(1664830150);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1664831782);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53434f1 interfaceC53434f12 = (InterfaceC53434f1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion2, 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null);
            interfaceC3048aMo12172C.mo12271u(1664839604);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: iy1.u
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C35757c0.m106962j(interfaceC53434f1, interfaceC53434f12, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(modifierM7352o, (Function1) objMo12199O3);
            ClientSideAnalytics travelShopImpression = travelShopResponse.getTravelShopImpression();
            String referrerId = travelShopImpression != null ? travelShopImpression.getReferrerId() : null;
            if (referrerId == null) {
                referrerId = "";
            }
            String str = referrerId;
            ComposableSize composableSize = new ComposableSize(interfaceC53434f12.getIntValue(), interfaceC53434f1.getIntValue());
            interfaceC3048aMo12172C.mo12271u(1664851804);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(travelShopResponse);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: iy1.v
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C35757c0.m106963k(tracking, travelShopResponse);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245735z = C78233p.m245735z(modifierM14150a, str, composableSize, false, false, true, null, (Function0) objMo12199O4, 44, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM245735z);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            m106969q(travelShopResponse.getTravelShopHeader(), interfaceC3048aMo12172C, 0);
            m106966n(travelShopResponse.getTravelShopDescription(), interfaceC3048aMo12172C, 0);
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(companion2, 0.0f, 1, null), "travelShopCarousel");
            interfaceC3048aMo12172C.mo12271u(946748646);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function1() { // from class: iy1.w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C35757c0.m106964l((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            C46540c.m146582g(travelShopResponse.m98620b().size(), C77028m.m241497e(modifierM15206a, true, (Function1) objMo12199O5), null, new CarouselFreeScrollItemSpacingStyle(c18518c.m48120B5(interfaceC3048aMo12172C, i16), null), new CarouselFreeScrollVisibleItemStyle(2, 4, 4), new CarouselFreeScrollPeekStyle(c18518c.m48128C5(interfaceC3048aMo12172C, i16), null), new AbstractC53901a.a(c18518c.m48144E5(interfaceC3048aMo12172C, i16), null), null, false, false, null, null, null, null, C76975c.m241308e(640758280, true, new a(travelShopResponse, onAction), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (CarouselFreeScrollItemSpacingStyle.f216060d << 9) | (CarouselFreeScrollVisibleItemStyle.f216068d << 12) | (CarouselFreeScrollPeekStyle.f216064d << 15) | (AbstractC53901a.a.f216054e << 18), 24576, 16260);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12271u(946776740);
            if (Intrinsics.m123810e(bool, Boolean.TRUE)) {
                C35767h0.m106977e(travelShopResponse.getTravelShopBottomLink(), C1998d1.m7352o(companion2, 0.0f, 0.0f, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 7, null), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: iy1.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35757c0.m106965m(travelShopResponse, onAction, bool, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m106962j(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53434f1.setIntValue(C42769r.m134846g(it.mo14052b()));
        interfaceC53434f12.setIntValue(C42769r.m134845f(it.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m106963k(InterfaceC74590v interfaceC74590v, TravelShopResponse travelShopResponse) {
        C68042r.m213549l(interfaceC74590v, travelShopResponse.getTravelShopImpression());
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m106964l(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m106965m(TravelShopResponse travelShopResponse, Function1 function1, Boolean bool, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m106961i(travelShopResponse, function1, bool, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m106966n(@NotNull final String travelShopDescription, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(travelShopDescription, "travelShopDescription");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-960634574);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(travelShopDescription) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-960634574, i15, -1, "com.eg.shareduicomponents.destination.collections.entrypoint.TravelShopDescription (TravelShopEntryPoint.kt:106)");
            }
            AbstractC52073a.d dVar = new AbstractC52073a.d(EnumC52076d.f208148e, null, 0, null, 14, null);
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 6, null), "travelShopSubHeading");
            interfaceC3048aMo12172C.mo12271u(-655588221);
            int i17 = i15 & 14;
            boolean z14 = i17 == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: iy1.a0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C35757c0.m106967o(travelShopDescription, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(travelShopDescription, dVar, C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), 0, 0, null, interfaceC3048aMo12172C, i17 | (AbstractC52073a.d.f208128f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: iy1.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35757c0.m106968p(travelShopDescription, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m106967o(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m106968p(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m106966n(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m106969q(@NotNull final String travelShopHeading, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(travelShopHeading, "travelShopHeading");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2015048888);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(travelShopHeading) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2015048888, i15, -1, "com.eg.shareduicomponents.destination.collections.entrypoint.TravelShopHeading (TravelShopEntryPoint.kt:91)");
            }
            AbstractC52077e.g gVar = AbstractC52077e.g.f208213b;
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i16), 6, null), "travelShopHeading");
            interfaceC3048aMo12172C.mo12271u(821414885);
            int i17 = i15 & 14;
            boolean z14 = i17 == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: iy1.y
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C35757c0.m106970r(travelShopHeading, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18400a1.m45686b(travelShopHeading, gVar, C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), null, false, null, null, 0, interfaceC3048aMo12172C, i17 | (AbstractC52077e.g.f208222k << 3), 248);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: iy1.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35757c0.m106971s(travelShopHeading, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m106970r(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m106971s(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m106969q(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
