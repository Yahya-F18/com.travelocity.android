package il2;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18465v0;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p307i2.C33529t;
import rz2.C66903q;
import sy.RatePlan;
import tz2.AbstractC74583o;
import x12.C81455a;

/* compiled from: RedesignPriceSummaryExtended.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\u001ac\u0010\u000f\u001a\u00020\r2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00002\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\fH\u0001¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"", "d", "(Landroidx/compose/runtime/a;I)Z", "Lsy/qt;", "ratePlan", "", "totalPriceLabel", "totalPriceAmount", "triggerSecondary", "isDateless", "triggerLabel", "isLoyaltyActive", "Lkotlin/Function1;", "", "reserveButtonHandler", "b", "(Lsy/qt;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "pricing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: il2.p */
/* loaded from: classes2.dex */
public final class C34899p {
    /* renamed from: b */
    public static final void m104393b(final RatePlan ratePlan, final String str, final String str2, final String str3, final boolean z14, @NotNull final String triggerLabel, final boolean z15, @NotNull final Function1<? super RatePlan, Unit> reserveButtonHandler, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Modifier.Companion companion;
        int i16;
        int i17;
        Modifier.Companion companion2;
        Modifier.Companion companion3;
        Intrinsics.checkNotNullParameter(triggerLabel, "triggerLabel");
        Intrinsics.checkNotNullParameter(reserveButtonHandler, "reserveButtonHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-458714696);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(ratePlan) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str3) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(triggerLabel) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(reserveButtonHandler) ? 8388608 : 4194304;
        }
        if ((4793491 & i15) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-458714696, i15, -1, "com.eg.shareduicomponents.priceextended.RedesignPriceSummaryExtended (RedesignPriceSummaryExtended.kt:34)");
            }
            Modifier.Companion companion4 = Modifier.INSTANCE;
            C2008g c2008g = C2008g.f10113a;
            C2008g.e eVarM7426g = c2008g.m7426g();
            InterfaceC3070c.Companion companion5 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion5.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion4);
            InterfaceC3377c.Companion companion6 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion6.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion6.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion6.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion6.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion6.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(-1713439992);
            if (str == null) {
                companion = companion4;
                i16 = i15;
                i17 = 0;
            } else {
                companion = companion4;
                i16 = i15;
                i17 = 0;
                C18465v0.m46468a(str, new AbstractC52073a.d(EnumC52076d.f208150g, null, 0, null, 14, null), C3519q2.m15206a(companion4, "price summary extended label"), C33529t.INSTANCE.m99604b(), 1, null, interfaceC3048aMo12172C, (AbstractC52073a.d.f208128f << 3) | 28032, 32);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1713429975);
            if (str == null && str2 == null) {
                companion2 = companion;
            } else {
                companion2 = companion;
                C2049t1.m7612a(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), interfaceC3048aMo12172C, i17);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1713425111);
            if (str2 == null) {
                companion3 = companion2;
            } else {
                companion3 = companion2;
                C18465v0.m46468a(str2, new AbstractC52073a.d(EnumC52076d.f208150g, null, 0, null, 14, null), C3519q2.m15206a(companion2, "price summary extended amount"), C33529t.INSTANCE.m99604b(), 1, null, interfaceC3048aMo12172C, (AbstractC52073a.d.f208128f << 3) | 28032, 32);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(c2008g.m7426g(), companion5.m12809l(), interfaceC3048aMo12172C, 6);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, i17);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion3);
            Function0<InterfaceC3377c> function0M14357a2 = companion6.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b2, companion6.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion6.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion6.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion6.m14362f());
            interfaceC3048aMo12172C.mo12271u(-1713412354);
            if (str3 != null) {
                C18465v0.m46468a(str3, new AbstractC52073a.c(null, EnumC52075c.f208134e, 0, null, 13, null), C3519q2.m15206a(companion3, "price summary extended trigger secondary"), C33529t.INSTANCE.m99604b(), 1, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 28032, 32);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1713401623);
            if (str != null || str2 != null) {
                C2049t1.m7612a(InterfaceC2035o1.m7538e(c2038p1, companion3, 1.0f, false, 2, null), interfaceC3048aMo12172C, i17);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1713396997);
            if (ratePlan != null) {
                interfaceC3048aMo12172C.mo12271u(-1713396449);
                if (!z14) {
                    int i18 = i16 >> 12;
                    C34897n.m104379r(ratePlan, triggerLabel, z15, reserveButtonHandler, interfaceC3048aMo12172C, (i16 & 14) | (i18 & 112) | (i18 & 896) | (i18 & 7168));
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: il2.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34899p.m104394c(ratePlan, str, str2, str3, z14, triggerLabel, z15, reserveButtonHandler, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m104394c(RatePlan ratePlan, String str, String str2, String str3, boolean z14, String str4, boolean z15, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m104393b(ratePlan, str, str2, str3, z14, str4, z15, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: d */
    public static final boolean m104395d(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(364762249);
        if (C3049b.m12463J()) {
            C3049b.m12472S(364762249, i14, -1, "com.eg.shareduicomponents.priceextended.isRedesignPriceBlockEnabled (RedesignPriceSummaryExtended.kt:18)");
        }
        boolean zM257919b = C81455a.m257919b((AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M()));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return zM257919b;
    }
}
