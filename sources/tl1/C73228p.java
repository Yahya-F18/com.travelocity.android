package tl1;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18430g0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.C18472z;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import gd3.EGDSIconSpotlightAttributes;
import ge.EgdsStandardMessagingCard;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vh1;
import md0.wh1;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import p275h1.AbstractC31158c;
import p607t1.C71326e;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import pc3.EnumC59868b;
import qr1.C62963h;
import s72.C68031g;
import s72.C68032h;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tl1.C73228p;

/* compiled from: BookingServicingMessagingCard.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\u001a[\u0010\u000e\u001a\u00020\r2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001f\u0010\u0010\u001a\u00020\r2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a)\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a)\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0015\u0010\u0014\u001a!\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a!\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0018\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"", "heading", GrowthMobileProviderImpl.MESSAGE, "Lge/b8$g;", "graphic", "Landroidx/compose/ui/Modifier;", "modifier", "", "showBorder", "iconAsSpotLight", "", "Lge/b8$i;", OTUXParamsKeys.OT_UX_LINKS, "", "j", "(Ljava/lang/String;Ljava/lang/String;Lge/b8$g;Landroidx/compose/ui/Modifier;ZZLjava/util/List;Landroidx/compose/runtime/a;II)V", "t", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "iconAsSpotlight", "l", "(Lge/b8$g;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "n", "r", "(Lge/b8$g;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "p", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tl1.p */
/* loaded from: classes18.dex */
public final class C73228p {

    /* compiled from: BookingServicingMessagingCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: tl1.p$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EgdsStandardMessagingCard.Graphic f295817d;

        /* renamed from: e */
        public final /* synthetic */ boolean f295818e;

        /* renamed from: f */
        public final /* synthetic */ String f295819f;

        /* renamed from: g */
        public final /* synthetic */ String f295820g;

        /* renamed from: h */
        public final /* synthetic */ List<EgdsStandardMessagingCard.Link> f295821h;

        public a(EgdsStandardMessagingCard.Graphic graphic, boolean z14, String str, String str2, List<EgdsStandardMessagingCard.Link> list) {
            this.f295817d = graphic;
            this.f295818e = z14;
            this.f295819f = str;
            this.f295820g = str2;
            this.f295821h = list;
        }

        /* renamed from: k */
        public static final Unit m230829k(InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241675z(clearAndSetSemantics);
            return Unit.f159932a;
        }

        /* renamed from: m */
        public static final Unit m230830m(String str, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, str);
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m230831n(String str, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, str);
            return Unit.f159932a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r12v5 */
        /* JADX WARN: Type inference failed for: r12v6, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r12v7 */
        /* renamed from: i */
        public final void m230832i(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            List<EgdsStandardMessagingCard.Link> list;
            InterfaceC3048a interfaceC3048a2;
            final String str;
            Modifier.Companion companion;
            int i16;
            List<EgdsStandardMessagingCard.Link> list2;
            ?? r122;
            InterfaceC3048a interfaceC3048a3;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(it) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(735216750, i15, -1, "com.eg.shareduicomponents.bookingservicing.messaging.BookingServicingMessagingCard.<anonymous> (BookingServicingMessagingCard.kt:61)");
            }
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7347j = C1998d1.m7347j(companion2, it);
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion3.m12806i();
            EgdsStandardMessagingCard.Graphic graphic = this.f295817d;
            boolean z14 = this.f295818e;
            final String str2 = this.f295819f;
            String str3 = this.f295820g;
            List<EgdsStandardMessagingCard.Link> list3 = this.f295821h;
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int i17 = 0;
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7347j);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048a.mo12271u(306344962);
            if (graphic == null) {
                str = str3;
                interfaceC3048a2 = interfaceC3048a;
                list = list3;
            } else {
                Modifier modifierM7352o = C1998d1.m7352o(companion2, 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 0.0f, 11, null);
                interfaceC3048a.mo12271u(-1838875725);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: tl1.m
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C73228p.a.m230829k((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM241495c = C77028m.m241495c(modifierM7352o, (Function1) objMo12199O);
                i17 = 0;
                list = list3;
                interfaceC3048a2 = interfaceC3048a;
                str = str3;
                C73228p.m230811l(graphic, z14, modifierM241495c, interfaceC3048a2, 0, 0);
            }
            interfaceC3048a2.mo12262r();
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion3.m12808k(), interfaceC3048a2, i17);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a2, i17);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, companion2);
            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a2.mo12271u(-1838871859);
            if (str2 == null) {
                i16 = 1;
                list2 = list;
                companion = companion2;
                r122 = i17;
                interfaceC3048a3 = interfaceC3048a2;
            } else {
                List<EgdsStandardMessagingCard.Link> list4 = list;
                boolean z15 = i17;
                companion = companion2;
                Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion2, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48469t5(interfaceC3048a2, C18518c.f60318b), 7, null), "BookingServicingMessagingCardHeader");
                interfaceC3048a2.mo12271u(-994308364);
                boolean zMo12268t = interfaceC3048a2.mo12268t(str2);
                Object objMo12199O2 = interfaceC3048a2.mo12199O();
                if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: tl1.n
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C73228p.a.m230830m(str2, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O2);
                }
                interfaceC3048a2.mo12262r();
                Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, z15, (Function1) objMo12199O2, 1, null);
                AbstractC52073a.c cVar = new AbstractC52073a.c(EnumC52076d.f208150g, null, 0, null, 14, null);
                int i18 = AbstractC52073a.c.f208127f << 3;
                i16 = 1;
                list2 = list4;
                r122 = z15 ? 1 : 0;
                interfaceC3048a3 = interfaceC3048a;
                C18465v0.m46468a(str2, cVar, modifierM241498f, 0, 0, null, interfaceC3048a3, i18, 56);
            }
            interfaceC3048a3.mo12262r();
            AbstractC52073a.c cVar2 = new AbstractC52073a.c(null, null, 0, null, 15, null);
            interfaceC3048a3.mo12271u(-1838850363);
            boolean zMo12268t2 = interfaceC3048a3.mo12268t(str);
            Object objMo12199O3 = interfaceC3048a3.mo12199O();
            if (zMo12268t2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: tl1.o
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C73228p.a.m230831n(str, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a3.mo12187I(objMo12199O3);
            }
            interfaceC3048a3.mo12262r();
            C18465v0.m46468a(str, cVar2, C77028m.m241498f(companion, r122, (Function1) objMo12199O3, i16, null), 0, 0, null, interfaceC3048a3, AbstractC52073a.c.f208127f << 3, 56);
            C73228p.m230819t(list2, interfaceC3048a3, r122);
            interfaceC3048a3.mo12244l();
            interfaceC3048a3.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m230832i(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0107  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m230809j(final java.lang.String r25, @org.jetbrains.annotations.NotNull final java.lang.String r26, final ge.EgdsStandardMessagingCard.Graphic r27, androidx.compose.p019ui.Modifier r28, boolean r29, boolean r30, java.util.List<ge.EgdsStandardMessagingCard.Link> r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 365
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tl1.C73228p.m230809j(java.lang.String, java.lang.String, ge.b8$g, androidx.compose.ui.Modifier, boolean, boolean, java.util.List, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m230810k(String str, String str2, EgdsStandardMessagingCard.Graphic graphic, Modifier modifier, boolean z14, boolean z15, List list, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m230809j(str, str2, graphic, modifier, z14, z15, list, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m230811l(EgdsStandardMessagingCard.Graphic graphic, boolean z14, Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final boolean z15;
        final EgdsStandardMessagingCard.Graphic graphic2;
        final Modifier modifier2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1541268035);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(graphic) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            z15 = z14;
            graphic2 = graphic;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1541268035, i16, -1, "com.eg.shareduicomponents.bookingservicing.messaging.Graphic (BookingServicingMessagingCard.kt:134)");
            }
            if (graphic.getOnIcon() != null) {
                interfaceC3048aMo12172C.mo12271u(-1295518310);
                m230813n(graphic, z14, modifier3, interfaceC3048aMo12172C, i16 & 1022, 0);
                graphic2 = graphic;
                z15 = z14;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                z15 = z14;
                graphic2 = graphic;
                if (graphic2.getOnMark() != null) {
                    interfaceC3048aMo12172C.mo12271u(-1295515639);
                    m230817r(graphic2, modifier3, interfaceC3048aMo12172C, (i16 & 14) | ((i16 >> 3) & 112), 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else if (graphic2.getOnIllustration() != null) {
                    interfaceC3048aMo12172C.mo12271u(-1295513231);
                    m230815p(graphic2, modifier3, interfaceC3048aMo12172C, (i16 & 14) | ((i16 >> 3) & 112), 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-1506160103);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tl1.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C73228p.m230812m(graphic2, z15, modifier2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m230812m(EgdsStandardMessagingCard.Graphic graphic, boolean z14, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m230811l(graphic, z14, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m230813n(final EgdsStandardMessagingCard.Graphic graphic, final boolean z14, Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Icon icon;
        Icon icon2;
        Icon icon3;
        EnumC59868b enumC59868bM213510a;
        Icon icon4;
        vh1 spotLight;
        Icon icon5;
        Icon icon6;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1597726414);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(graphic) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1597726414, i16, -1, "com.eg.shareduicomponents.bookingservicing.messaging.GraphicAsIcon (BookingServicingMessagingCard.kt:147)");
            }
            EgdsStandardMessagingCard.OnIcon onIcon = graphic.getOnIcon();
            wh1 theme = null;
            description = null;
            String description = null;
            theme = null;
            String token = (onIcon == null || (icon6 = onIcon.getIcon()) == null) ? null : icon6.getToken();
            interfaceC3048aMo12172C.mo12271u(-947432051);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12262r();
            if (numM195972m != null) {
                int iIntValue = numM195972m.intValue();
                if (z14) {
                    interfaceC3048aMo12172C.mo12271u(-2076859144);
                    EgdsStandardMessagingCard.OnIcon onIcon2 = graphic.getOnIcon();
                    if (onIcon2 != null && (icon5 = onIcon2.getIcon()) != null) {
                        description = icon5.getDescription();
                    }
                    String str = description != null ? description : "";
                    EgdsStandardMessagingCard.OnIcon onIcon3 = graphic.getOnIcon();
                    if (onIcon3 == null || (icon4 = onIcon3.getIcon()) == null || (spotLight = icon4.getSpotLight()) == null || (enumC59868bM213510a = C68032h.m213510a(spotLight)) == null) {
                        enumC59868bM213510a = EnumC59868b.f237984f;
                    }
                    C18472z.m46564b(new EGDSIconSpotlightAttributes(iIntValue, true, str, enumC59868bM213510a), C3519q2.m15206a(modifier, "IconGraphicSpotlight"), interfaceC3048aMo12172C, 0, 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-2076357905);
                    Modifier modifierM15206a = C3519q2.m15206a(modifier, "IconGraphic");
                    AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(iIntValue, interfaceC3048aMo12172C, 0);
                    EgdsStandardMessagingCard.OnIcon onIcon4 = graphic.getOnIcon();
                    EnumC59867a enumC59867aM213507b = C68031g.m213507b((onIcon4 == null || (icon3 = onIcon4.getIcon()) == null) ? null : icon3.getSize());
                    EgdsStandardMessagingCard.OnIcon onIcon5 = graphic.getOnIcon();
                    String description2 = (onIcon5 == null || (icon2 = onIcon5.getIcon()) == null) ? null : icon2.getDescription();
                    if (description2 == null) {
                        description2 = "";
                    }
                    EgdsStandardMessagingCard.OnIcon onIcon6 = graphic.getOnIcon();
                    if (onIcon6 != null && (icon = onIcon6.getIcon()) != null) {
                        theme = icon.getTheme();
                    }
                    C18470y.m46501b(abstractC31158cM223049c, enumC59867aM213507b, modifierM15206a, description2, C68032h.m213511b(theme), interfaceC3048aMo12172C, 0, 0);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tl1.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C73228p.m230814o(graphic, z14, modifier2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m230814o(EgdsStandardMessagingCard.Graphic graphic, boolean z14, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m230813n(graphic, z14, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m230815p(final ge.EgdsStandardMessagingCard.Graphic r21, androidx.compose.p019ui.Modifier r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tl1.C73228p.m230815p(ge.b8$g, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m230816q(EgdsStandardMessagingCard.Graphic graphic, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m230815p(graphic, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m230817r(final EgdsStandardMessagingCard.Graphic graphic, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(114017082);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(graphic) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(114017082, i16, -1, "com.eg.shareduicomponents.bookingservicing.messaging.GraphicAsMark (BookingServicingMessagingCard.kt:176)");
            }
            EgdsStandardMessagingCard.OnMark onMark = graphic.getOnMark();
            String token = onMark != null ? onMark.getToken() : null;
            interfaceC3048aMo12172C.mo12271u(-834639967);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, CarConstants.KEY_MARK, interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12262r();
            if (numM195972m != null) {
                int iIntValue = numM195972m.intValue();
                Modifier modifierM15206a = C3519q2.m15206a(modifier, "MarkGraphic");
                EgdsStandardMessagingCard.OnMark onMark2 = graphic.getOnMark();
                C18430g0.m45932a(iIntValue, modifierM15206a, onMark2 != null ? onMark2.getDescription() : null, interfaceC3048aMo12172C, 0, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tl1.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C73228p.m230818s(graphic, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m230818s(EgdsStandardMessagingCard.Graphic graphic, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m230817r(graphic, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m230819t(final List<EgdsStandardMessagingCard.Link> list, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(208300394);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(208300394, i15, -1, "com.eg.shareduicomponents.bookingservicing.messaging.MessagingCardsLinks (BookingServicingMessagingCard.kt:99)");
            }
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            if (list != null) {
                Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "BookingServicingMessagingCardLink");
                interfaceC3048aMo12172C.mo12271u(-422739237);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(list);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: tl1.j
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C73228p.m230820u(list, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null);
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241498f);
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
                interfaceC3048aMo12172C.mo12271u(-2037338143);
                for (final EgdsStandardMessagingCard.Link link : list) {
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    AbstractC72106j.d dVar = new AbstractC72106j.d(link.getText(), EnumC72105i.f289076g, false, !link.getDisabled(), C18515R.drawable.icon__open_in_new, null, 36, null);
                    interfaceC3048aMo12172C.mo12271u(2097182089);
                    boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(link) | interfaceC3048aMo12172C.mo12203Q(context);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function0() { // from class: tl1.k
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C73228p.m230822w(link, context);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C18409b0.m45711a(dVar, companion2, (Function0) objMo12199O2, false, interfaceC3048aMo12172C, AbstractC72106j.d.f289106l | 48, 8);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tl1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C73228p.m230823x(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m230820u(List list, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, CollectionsKt.m123302E0(list, ", ", null, null, 0, null, new Function1() { // from class: tl1.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C73228p.m230821v((EgdsStandardMessagingCard.Link) obj);
            }
        }, 30, null));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final CharSequence m230821v(EgdsStandardMessagingCard.Link it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* renamed from: w */
    public static final Unit m230822w(EgdsStandardMessagingCard.Link link, Context context) {
        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(link.getAction().getResource().getValue())));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m230823x(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m230819t(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
