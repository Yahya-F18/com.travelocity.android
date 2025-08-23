package e52;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import e52.C24106v;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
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
import kotlin.text.StringsKt;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import p607t1.C71326e;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62201c;
import qr1.C62963h;
import ra2.C63916d;
import rr1.AbstractC65899b;
import s72.C68031g;
import s72.C68032h;
import sb3.EnumC68177b;

/* compiled from: FlightsDetailMessagingCard.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u0095\u0001\u0010\u0015\u001a\u00020\u00112\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00110\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a-\u0010\u0017\u001a\u00020\u00112\b\u0010\t\u001a\u0004\u0018\u00010\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0019\u0010\u0019\u001a\u00020\u00112\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0017\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"", "heading", GrowthMobileProviderImpl.MESSAGE, "Lrr1/b;", "graphic", "Landroidx/compose/ui/Modifier;", "modifier", "", "showBorder", "externalImageUrl", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "iconData", "Lsb3/b;", "background", "Landroidx/compose/foundation/layout/f1;", "overrideContentPadding", "Lkotlin/Function0;", "", "onClick", "Lkotlin/Function1;", "header", "l", "(Ljava/lang/String;Ljava/lang/String;Lrr1/b;Landroidx/compose/ui/Modifier;ZLjava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;Lsb3/b;Landroidx/compose/foundation/layout/f1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;III)V", "o", "(Ljava/lang/String;Lrr1/b;Lcom/bex/graphqlmodels/egds/fragment/Icon;Landroidx/compose/runtime/a;I)V", "g", "(Lcom/bex/graphqlmodels/egds/fragment/Icon;Landroidx/compose/runtime/a;I)V", "headingLabel", "i", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: e52.v */
/* loaded from: classes19.dex */
public final class C24106v {

    /* compiled from: FlightsDetailMessagingCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: e52.v$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2006f1 f85107d;

        /* renamed from: e */
        public final /* synthetic */ String f85108e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC65899b f85109f;

        /* renamed from: g */
        public final /* synthetic */ Icon f85110g;

        /* renamed from: h */
        public final /* synthetic */ String f85111h;

        /* renamed from: i */
        public final /* synthetic */ Function3<String, InterfaceC3048a, Integer, Unit> f85112i;

        /* renamed from: j */
        public final /* synthetic */ String f85113j;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC2006f1 interfaceC2006f1, String str, AbstractC65899b abstractC65899b, Icon icon, String str2, Function3<? super String, ? super InterfaceC3048a, ? super Integer, Unit> function3, String str3) {
            this.f85107d = interfaceC2006f1;
            this.f85108e = str;
            this.f85109f = abstractC65899b;
            this.f85110g = icon;
            this.f85111h = str2;
            this.f85112i = function3;
            this.f85113j = str3;
        }

        /* renamed from: h */
        public static final Unit m71029h(String str, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, str);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m71030g(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            InterfaceC2006f1 defaultContentPadding = interfaceC2006f1;
            Intrinsics.checkNotNullParameter(defaultContentPadding, "defaultContentPadding");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(defaultContentPadding) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1595468706, i15, -1, "com.eg.shareduicomponents.flights.internal.FlightsDetailMessagingCard.<anonymous> (FlightsDetailMessagingCard.kt:59)");
            }
            InterfaceC2006f1 interfaceC2006f12 = this.f85107d;
            if (interfaceC2006f12 != null) {
                defaultContentPadding = interfaceC2006f12;
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7347j = C1998d1.m7347j(companion, defaultContentPadding);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion2.m12806i();
            String str = this.f85108e;
            AbstractC65899b abstractC65899b = this.f85109f;
            Icon icon = this.f85110g;
            String str2 = this.f85111h;
            Function3<String, InterfaceC3048a, Integer, Unit> function3 = this.f85112i;
            final String str3 = this.f85113j;
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7347j);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.mo12169B()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C24106v.m71024o(str, abstractC65899b, icon, interfaceC3048a, 0);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7421b(), companion2.m12808k(), interfaceC3048a, 6);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, companion);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.mo12169B()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a.mo12271u(131243423);
            if (str2 != null && !StringsKt.m130339n0(str2)) {
                Intrinsics.m123812g(str2);
                function3.invoke(str2, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, 0, null, 15, null);
            interfaceC3048a.mo12271u(131251279);
            boolean zMo12268t = interfaceC3048a.mo12268t(str3);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: e52.u
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C24106v.a.m71029h(str3, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18465v0.m46468a(str3, cVar, C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 56);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m71030g(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: g */
    public static final void m71016g(final Icon icon, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1219914375);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(icon) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1219914375, i15, -1, "com.eg.shareduicomponents.flights.internal.CardLeftIcon (FlightsDetailMessagingCard.kt:102)");
            }
            if (icon != null) {
                Integer numM195972m = C62963h.m195972m(icon.getToken(), "icon__", interfaceC3048aMo12172C, 48, 0);
                interfaceC3048aMo12172C.mo12271u(-1564670142);
                if (numM195972m != null) {
                    C18470y.m46501b(C71326e.m223049c(numM195972m.intValue(), interfaceC3048aMo12172C, 0), icon.getSize() != null ? C68031g.m213507b(icon.getSize()) : EnumC59867a.f237979j, null, icon.getDescription(), C68032h.m213511b(icon.getTheme()), interfaceC3048aMo12172C, 0, 4);
                    C2049t1.m7612a(C2043r1.m7557A(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: e52.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24106v.m71017h(icon, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m71017h(Icon icon, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m71016g(icon, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m71018i(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(213880950);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(213880950, i15, -1, "com.eg.shareduicomponents.flights.internal.DefaultTitle (FlightsDetailMessagingCard.kt:118)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), "FlightsDetailMessagingCardHeading");
            interfaceC3048aMo12172C.mo12271u(-1705396034);
            int i16 = i15 & 14;
            boolean z14 = i16 == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: e52.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C24106v.m71019j(str, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(str, new AbstractC52073a.c(EnumC52076d.f208150g, null, 0, null, 14, null), C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), 0, 0, null, interfaceC3048aMo12172C, i16 | (AbstractC52073a.c.f208127f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: e52.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24106v.m71020k(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m71019j(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m71020k(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m71018i(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:169:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0101  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m71021l(final java.lang.String r31, @org.jetbrains.annotations.NotNull final java.lang.String r32, final rr1.AbstractC65899b r33, androidx.compose.p019ui.Modifier r34, boolean r35, java.lang.String r36, com.bex.graphqlmodels.egds.fragment.Icon r37, sb3.EnumC68177b r38, androidx.compose.foundation.layout.InterfaceC2006f1 r39, kotlin.jvm.functions.Function0<kotlin.Unit> r40, kotlin.jvm.functions.Function3<? super java.lang.String, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r41, androidx.compose.runtime.InterfaceC3048a r42, final int r43, final int r44, final int r45) {
        /*
            Method dump skipped, instructions count: 616
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e52.C24106v.m71021l(java.lang.String, java.lang.String, rr1.b, androidx.compose.ui.Modifier, boolean, java.lang.String, com.bex.graphqlmodels.egds.fragment.Icon, sb3.b, androidx.compose.foundation.layout.f1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m71022m() {
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m71023n(String str, String str2, AbstractC65899b abstractC65899b, Modifier modifier, boolean z14, String str3, Icon icon, EnumC68177b enumC68177b, InterfaceC2006f1 interfaceC2006f1, Function0 function0, Function3 function3, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m71021l(str, str2, abstractC65899b, modifier, z14, str3, icon, enumC68177b, interfaceC2006f1, function0, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m71024o(String str, AbstractC65899b abstractC65899b, final Icon icon, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        final String str2;
        final AbstractC65899b abstractC65899b2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1523108364);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(abstractC65899b) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(icon) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
            abstractC65899b2 = abstractC65899b;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1523108364, i15, -1, "com.eg.shareduicomponents.flights.internal.StartImage (FlightsDetailMessagingCard.kt:78)");
            }
            if (str == null || StringsKt.m130339n0(str)) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                if (abstractC65899b != null) {
                    interfaceC3048a2.mo12271u(302402544);
                    Modifier.Companion companion = Modifier.INSTANCE;
                    Modifier modifierM15206a = C3519q2.m15206a(companion, "FlightsDetailMessagingCardIcon");
                    C18518c c18518c = C18518c.f60317a;
                    int i16 = C18518c.f60318b;
                    str2 = str;
                    abstractC65899b2 = abstractC65899b;
                    C63916d.m198792b(abstractC65899b2, C2043r1.m7587v(modifierM15206a, c18518c.m48354f2(interfaceC3048a2, i16)), null, 0, null, interfaceC3048a2, (i15 >> 3) & 14, 28);
                    C2049t1.m7612a(C2043r1.m7557A(companion, c18518c.m48120B5(interfaceC3048a2, i16)), interfaceC3048a2, 0);
                    interfaceC3048a2.mo12262r();
                } else {
                    str2 = str;
                    abstractC65899b2 = abstractC65899b;
                    interfaceC3048a2.mo12271u(1395235989);
                    m71016g(icon, interfaceC3048a2, (i15 >> 6) & 14);
                    interfaceC3048a2.mo12262r();
                }
            } else {
                interfaceC3048aMo12172C.mo12271u(301939621);
                AbstractC62206h.Remote remote = new AbstractC62206h.Remote(str, false, null, false, 14, null);
                C18518c c18518c2 = C18518c.f60317a;
                int i17 = C18518c.f60318b;
                AbstractC62205g.SizeValue sizeValue = new AbstractC62205g.SizeValue(c18518c2.m48354f2(interfaceC3048aMo12172C, i17), c18518c2.m48354f2(interfaceC3048aMo12172C, i17), null);
                EnumC62201c enumC62201c = EnumC62201c.f247586d;
                Modifier.Companion companion2 = Modifier.INSTANCE;
                C18399a0.m45666b(remote, C3519q2.m15206a(companion2, "FlightsDetailMessagingCardIconRemote"), null, sizeValue, null, null, enumC62201c, 0, false, null, null, null, null, interfaceC3048aMo12172C, 1572912, 0, 8116);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C2049t1.m7612a(C2043r1.m7557A(companion2, c18518c2.m48120B5(interfaceC3048a2, i17)), interfaceC3048a2, 0);
                interfaceC3048a2.mo12262r();
                str2 = str;
                abstractC65899b2 = abstractC65899b;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: e52.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24106v.m71025p(str2, abstractC65899b2, icon, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m71025p(String str, AbstractC65899b abstractC65899b, Icon icon, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m71024o(str, abstractC65899b, icon, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
