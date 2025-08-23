package l42;

import android.content.res.Resources;
import androidx.compose.animation.C1811f;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2809s0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ge.EgdsParagraph;
import j42.FlightInfoSiteExpandoMessagingCardModel;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.io0;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsTextSection;
import p658v0.C76975c;
import pc3.EnumC59867a;
import qq1.C62940u;
import qr1.C62963h;
import sb3.EGDSCardContent;

/* compiled from: FlightInfoSiteBrandPolicyExpandoCard.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a%\u0010\u000f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0003¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011²\u0006\u000e\u0010\b\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lj42/a;", "flightInfoSiteExpandoMessagingCardModel", "Landroidx/compose/ui/Modifier;", "modifier", "", "g", "(Lj42/a;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "", "expanded", "Lsb3/d;", "n", "(Lj42/a;Z)Lsb3/d;", "", "Llq/tf$b;", TextNodeElement.JSON_PROPERTY_TEXT, "e", "(ZLjava/util/List;Landroidx/compose/runtime/a;I)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l42.p */
/* loaded from: classes19.dex */
public final class C42979p {

    /* compiled from: FlightInfoSiteBrandPolicyExpandoCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: l42.p$a */
    public static final class a implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<FlightsTextSection.Message> f171327d;

        public a(List<FlightsTextSection.Message> list) {
            this.f171327d = list;
        }

        /* renamed from: a */
        public final void m135564a(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1063393879, i14, -1, "com.eg.shareduicomponents.flights.flightInfoSite.flightdetails.presentation.FlightInfoAnimatedComponent.<anonymous> (FlightInfoSiteBrandPolicyExpandoCard.kt:104)");
            }
            C2809s0.m11172a(null, C18516a.f60310a.m47024L3(interfaceC3048a, C18516a.f60311b), C18518c.f60317a.m48107A0(interfaceC3048a, C18518c.f60318b), 0.0f, interfaceC3048a, 0, 9);
            List<FlightsTextSection.Message> list = this.f171327d;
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
            interfaceC3048a.mo12271u(-1563062658);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                C62940u.m195924b(C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b)), null, false, null, null, 0, new EgdsParagraph(((FlightsTextSection.Message) it.next()).getCompleteText(), io0.f193083i), interfaceC3048a, 0, 62);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
            m135564a(interfaceC1813g, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightInfoSiteBrandPolicyExpandoCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: l42.p$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f171328d;

        /* renamed from: e */
        public final /* synthetic */ FlightInfoSiteExpandoMessagingCardModel f171329e;

        /* renamed from: f */
        public final /* synthetic */ String f171330f;

        public b(boolean z14, FlightInfoSiteExpandoMessagingCardModel flightInfoSiteExpandoMessagingCardModel, String str) {
            this.f171328d = z14;
            this.f171329e = flightInfoSiteExpandoMessagingCardModel;
            this.f171330f = str;
        }

        /* renamed from: a */
        public final void m135565a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1952289287, i14, -1, "com.eg.shareduicomponents.flights.flightInfoSite.flightdetails.presentation.brandPolicyCardContent.<anonymous> (FlightInfoSiteBrandPolicyExpandoCard.kt:66)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM6645g = BorderKt.m6645g(C3080h.m12843a(companion, C2329e.m8720d(c18518c.m48115B0(interfaceC3048a, i15))), c18518c.m48107A0(interfaceC3048a, i15), C18516a.f60310a.m47024L3(interfaceC3048a, C18516a.f60311b), C18436j.m46035y(interfaceC3048a, 0));
            boolean z14 = this.f171328d;
            FlightInfoSiteExpandoMessagingCardModel flightInfoSiteExpandoMessagingCardModel = this.f171329e;
            String str = this.f171330f;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM6645g);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12806i(), interfaceC3048a, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7573h);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C18400a1.m45686b(flightInfoSiteExpandoMessagingCardModel.getHeading(), AbstractC52077e.g.f208213b, C1998d1.m7349l(InterfaceC2035o1.m7538e(C2038p1.f10238a, companion, 1.0f, false, 2, null), c18518c.m48128C5(interfaceC3048a, i15), c18518c.m48112A5(interfaceC3048a, i15)), null, false, null, null, 0, interfaceC3048a, AbstractC52077e.g.f208222k << 3, 248);
            Integer numM195972m = C62963h.m195972m(str, null, interfaceC3048a, 0, 1);
            interfaceC3048a.mo12271u(-2103182446);
            if (numM195972m != null) {
                C18470y.m46500a(numM195972m.intValue(), EnumC59867a.f237977h, C1998d1.m7348k(companion, c18518c.m48128C5(interfaceC3048a, i15)), null, null, interfaceC3048a, 48, 24);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            C42979p.m135554e(z14, flightInfoSiteExpandoMessagingCardModel.m108151d(), interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m135565a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: e */
    public static final void m135554e(boolean z14, final List<FlightsTextSection.Message> list, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final boolean z15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(401948719);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            z15 = z14;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(401948719, i15, -1, "com.eg.shareduicomponents.flights.flightInfoSite.flightdetails.presentation.FlightInfoAnimatedComponent (FlightInfoSiteBrandPolicyExpandoCard.kt:102)");
            }
            z15 = z14;
            C1811f.m6367g(z15, null, null, null, null, C76975c.m241308e(1063393879, true, new a(list), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i15 & 14) | 196608, 30);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: l42.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C42979p.m135555f(z15, list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m135555f(boolean z14, List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m135554e(z14, list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m135556g(@org.jetbrains.annotations.NotNull final j42.FlightInfoSiteExpandoMessagingCardModel r21, androidx.compose.p019ui.Modifier r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l42.C42979p.m135556g(j42.a, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final boolean m135557h(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: i */
    public static final void m135558i(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: j */
    public static final Unit m135559j(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m135558i(interfaceC53449i1, z14);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m135560k(Function1 function1, InterfaceC53449i1 interfaceC53449i1) {
        function1.invoke(Boolean.valueOf(!m135557h(interfaceC53449i1)));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m135561l(FlightInfoSiteExpandoMessagingCardModel flightInfoSiteExpandoMessagingCardModel, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m135556g(flightInfoSiteExpandoMessagingCardModel, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: n */
    public static final EGDSCardContent m135563n(@NotNull FlightInfoSiteExpandoMessagingCardModel flightInfoSiteExpandoMessagingCardModel, boolean z14) {
        Intrinsics.checkNotNullParameter(flightInfoSiteExpandoMessagingCardModel, "flightInfoSiteExpandoMessagingCardModel");
        return new EGDSCardContent(false, null, C76975c.m241306c(-1952289287, true, new b(z14, flightInfoSiteExpandoMessagingCardModel, z14 ? flightInfoSiteExpandoMessagingCardModel.getCollapsedIcon() : flightInfoSiteExpandoMessagingCardModel.getExpandedIcon())), 2, null);
    }
}
