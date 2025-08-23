package g22;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.pager.C2275a0;
import androidx.compose.foundation.pager.C2287l;
import androidx.compose.foundation.pager.InterfaceC2281f;
import androidx.compose.foundation.pager.InterfaceC2296u;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3351x0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import e22.C23881b;
import f22.InterfaceC26297a;
import g22.C28750d2;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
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
import okio.Segment;
import p396l2.C42759h;
import p396l2.C42769r;
import p658v0.C76975c;
import vq1.C78226i;
import y12.CarouselConfig;
import y12.ClientSideAnalytics;
import y12.TemplateComponent;

/* compiled from: TemplateCarousel.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a;\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001aS\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lf22/a;", "viewModel", "Landroidx/compose/ui/Modifier;", "modifier", "Ly12/u0;", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "o", "(Lf22/a;Landroidx/compose/ui/Modifier;Ly12/u0;Landroidx/compose/runtime/a;II)V", "", "items", "Ln0/f1;", "heightIntValue", "Ln0/i1;", "", "heightAdjusted", "l", "(Lf22/a;Ljava/util/List;Ln0/f1;Ln0/i1;Landroidx/compose/runtime/a;I)V", "Ly12/e;", "config", "Ll2/h;", "maxContainerWidth", CarouselElement.JSON_PROPERTY_PEEK, "h", "(Ly12/e;Lf22/a;Ljava/util/List;Ln0/f1;Ln0/i1;FZLandroidx/compose/runtime/a;I)V", "fast-track_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: g22.d2 */
/* loaded from: classes19.dex */
public final class C28750d2 {

    /* compiled from: TemplateCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: g22.d2$a */
    public static final class a implements Function4<InterfaceC2296u, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<TemplateComponent> f106707d;

        /* renamed from: e */
        public final /* synthetic */ CarouselConfig f106708e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC26297a f106709f;

        public a(List<TemplateComponent> list, CarouselConfig carouselConfig, InterfaceC26297a interfaceC26297a) {
            this.f106707d = list;
            this.f106708e = carouselConfig;
            this.f106709f = interfaceC26297a;
        }

        /* renamed from: h */
        public static final Unit m85696h(CarouselConfig carouselConfig, InterfaceC26297a interfaceC26297a, int i14) {
            ClientSideAnalytics impressionAnalytics = carouselConfig.getImpressionAnalytics();
            if (impressionAnalytics != null) {
                interfaceC26297a.mo78035q0(impressionAnalytics);
            }
            ClientSideAnalytics scrollAnalytics = carouselConfig.getScrollAnalytics();
            if (scrollAnalytics != null) {
                interfaceC26297a.mo78035q0(ClientSideAnalytics.m266313b(scrollAnalytics, null, null, scrollAnalytics.getReferrerId() + TypeaheadConstants.DOT_VALUE + i14, null, 11, null));
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m85697g(InterfaceC2296u HorizontalPager, final int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(HorizontalPager, "$this$HorizontalPager");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-660854369, i15, -1, "com.eg.shareduicomponents.fastTrack.ui.views.ShowHorizontalPager.<anonymous> (TemplateCarousel.kt:151)");
            }
            boolean z14 = true;
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            String id4 = this.f106707d.get(i14).getId();
            interfaceC3048a.mo12271u(663176722);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f106708e) | interfaceC3048a.mo12203Q(this.f106709f);
            if ((((i15 & 112) ^ 48) <= 32 || !interfaceC3048a.mo12283y(i14)) && (i15 & 48) != 32) {
                z14 = false;
            }
            boolean z15 = zMo12203Q | z14;
            final CarouselConfig carouselConfig = this.f106708e;
            final InterfaceC26297a interfaceC26297a = this.f106709f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: g22.c2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C28750d2.a.m85696h(carouselConfig, interfaceC26297a, i14);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C23881b.m70231b(this.f106707d.get(i14), this.f106709f, C78226i.m245677h(modifierM7573h, id4, false, false, (Function0) objMo12199O, 6, null), interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2296u interfaceC2296u, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m85697g(interfaceC2296u, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: h */
    public static final void m85685h(final CarouselConfig carouselConfig, final InterfaceC26297a interfaceC26297a, final List<TemplateComponent> list, final InterfaceC53434f1 interfaceC53434f1, final InterfaceC53449i1<Boolean> interfaceC53449i1, final float f14, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-689000067);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(carouselConfig) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC26297a) : interfaceC3048aMo12172C.mo12203Q(interfaceC26297a) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53434f1) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 16384 : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i15) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-689000067, i15, -1, "com.eg.shareduicomponents.fastTrack.ui.views.ShowHorizontalPager (TemplateCarousel.kt:128)");
            }
            interfaceC3048aMo12172C.mo12271u(1659841464);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(list);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: g22.x1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(C28750d2.m85686i(list));
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i16 = i15;
            PagerState pagerStateM8532k = C2275a0.m8532k(0, 0.0f, (Function0) objMo12199O, interfaceC3048aMo12172C, 0, 3);
            interfaceC3048aMo12172C.mo12271u(1659843064);
            InterfaceC2281f.b bVar = z14 ? new InterfaceC2281f.b(C42759h.m134762p(f14 - C18518c.f60317a.m48508y4(interfaceC3048aMo12172C, C18518c.f60318b)), null) : new InterfaceC2281f.b(f14, null);
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7573h = C2043r1.m7573h(C3519q2.m15206a(Modifier.INSTANCE, "PAGER"), 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(1659852925);
            boolean z15 = ((57344 & i16) == 16384) | ((i16 & 7168) == 2048);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: g22.y1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C28750d2.m85687j(interfaceC53449i1, interfaceC53434f1, (C42769r) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2287l.m8566a(pagerStateM8532k, C3351x0.m14163a(modifierM7573h, (Function1) objMo12199O2), null, bVar, 0, C42759h.m134762p(16), InterfaceC3070c.INSTANCE.m12809l(), null, true, false, null, null, null, C76975c.m241308e(-660854369, true, new a(list, carouselConfig, interfaceC26297a), interfaceC3048aMo12172C, 54), interfaceC3048a2, 102432768, 3072, 7828);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: g22.z1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28750d2.m85688k(carouselConfig, interfaceC26297a, list, interfaceC53434f1, interfaceC53449i1, f14, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final int m85686i(List list) {
        return list.size();
    }

    /* renamed from: j */
    public static final Unit m85687j(InterfaceC53449i1 interfaceC53449i1, InterfaceC53434f1 interfaceC53434f1, C42769r c42769r) {
        if (!((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
            interfaceC53449i1.setValue(Boolean.TRUE);
            interfaceC53434f1.setIntValue(C42769r.m134845f(c42769r.getPackedValue()));
        }
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m85688k(CarouselConfig carouselConfig, InterfaceC26297a interfaceC26297a, List list, InterfaceC53434f1 interfaceC53434f1, InterfaceC53449i1 interfaceC53449i1, float f14, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m85685h(carouselConfig, interfaceC26297a, list, interfaceC53434f1, interfaceC53449i1, f14, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m85689l(final InterfaceC26297a interfaceC26297a, final List<TemplateComponent> list, final InterfaceC53434f1 interfaceC53434f1, final InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC26297a interfaceC26297a2 = interfaceC26297a;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1701623594);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC26297a2) : interfaceC3048aMo12172C.mo12203Q(interfaceC26297a2) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53434f1) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 2048 : 1024;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1701623594, i16, -1, "com.eg.shareduicomponents.fastTrack.ui.views.ShowRow (TemplateCarousel.kt:92)");
            }
            Modifier modifierM6663b = ScrollKt.m6663b(C2043r1.m7573h(C3519q2.m15206a(Modifier.INSTANCE, "ROW"), 0.0f, 1, null), ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null);
            interfaceC3048aMo12172C.mo12271u(2130685048);
            boolean z14 = ((i16 & 896) == 256) | ((i16 & 7168) == 2048);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: g22.a2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C28750d2.m85690m(interfaceC53449i1, interfaceC53434f1, (C42769r) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM14163a = C3351x0.m14163a(modifierM6663b, (Function1) objMo12199O);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM14163a);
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
            interfaceC3048aMo12172C.mo12271u(747092773);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                C23881b.m70231b((TemplateComponent) it.next(), interfaceC26297a2, null, interfaceC3048aMo12172C, (i16 << 3) & 112, 4);
                interfaceC26297a2 = interfaceC26297a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: g22.b2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28750d2.m85691n(interfaceC26297a, list, interfaceC53434f1, interfaceC53449i1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m85690m(InterfaceC53449i1 interfaceC53449i1, InterfaceC53434f1 interfaceC53434f1, C42769r c42769r) {
        if (!((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
            interfaceC53449i1.setValue(Boolean.TRUE);
            interfaceC53434f1.setIntValue(C42769r.m134845f(c42769r.getPackedValue()));
        }
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m85691n(InterfaceC26297a interfaceC26297a, List list, InterfaceC53434f1 interfaceC53434f1, InterfaceC53449i1 interfaceC53449i1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m85689l(interfaceC26297a, list, interfaceC53434f1, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x023b  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m85692o(@org.jetbrains.annotations.NotNull final f22.InterfaceC26297a r16, androidx.compose.p019ui.Modifier r17, @org.jetbrains.annotations.NotNull final y12.TemplateComponent r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 588
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g22.C28750d2.m85692o(f22.a, androidx.compose.ui.Modifier, y12.u0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m85693p(InterfaceC26297a interfaceC26297a, Modifier modifier, TemplateComponent templateComponent, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m85692o(interfaceC26297a, modifier, templateComponent, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m85694q(InterfaceC26297a interfaceC26297a, Modifier modifier, TemplateComponent templateComponent, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m85692o(interfaceC26297a, modifier, templateComponent, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
