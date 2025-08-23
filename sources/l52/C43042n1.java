package l52;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ge.EgdsPriceLockup;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;

/* compiled from: PriceLockupFareExpandoCard.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\b\u001a5\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u000f\u0010\u000e\u001a!\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a!\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0016\u0010\u0014\u001a!\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0018\u0010\u0014\u001a!\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u001a\u0010\u0014\u001a'\u0010\u001d\u001a\u00020\b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00100\u001b2\b\b\u0002\u0010\u0012\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a!\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u000bH\u0003¢\u0006\u0004\b \u0010\u0014\u001a'\u0010\"\u001a\u00020\b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00100\u001b2\b\b\u0002\u0010\u0012\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\"\u0010\u001e¨\u0006#"}, m122960d2 = {"Lge/r6;", "priceLockup", "Landroidx/compose/ui/Modifier;", "modifier", "Ll52/b1;", "align", "", "isExpanded", "", "r", "(Lge/r6;Landroidx/compose/ui/Modifier;Ll52/b1;ZLandroidx/compose/runtime/a;II)V", "Li2/j;", OTUXParamsKeys.OT_UX_TEXT_ALIGNMENT, "C", "(Lge/r6;ILandroidx/compose/runtime/a;I)V", "A", "", "strikeThroughPrice", "textAlign", "E", "(Ljava/lang/String;ILandroidx/compose/runtime/a;II)V", "lockupPrice", "p", "leadingCaption", "l", "lockupFormattedPoints", "n", "", "priceSubtextFirst", "w", "(Ljava/util/List;ILandroidx/compose/runtime/a;II)V", "priceSubtextBold", "u", "priceSubtextStandard", "y", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l52.n1 */
/* loaded from: classes19.dex */
public final class C43042n1 {
    /* renamed from: A */
    public static final void m135656A(final EgdsPriceLockup egdsPriceLockup, final int i14, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1302316582);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(egdsPriceLockup) ? 4 : 2) | i15;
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
                C3049b.m12472S(1302316582, i16, -1, "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.flightsFareInformation.fareInformationCard.RenderNotStrikeThroughFirst (PriceLockupFareExpandoCard.kt:70)");
            }
            if (egdsPriceLockup.getIsPointsFirst()) {
                interfaceC3048aMo12172C.mo12271u(-1132895831);
                String strikeThroughPrice = egdsPriceLockup.getStrikeThroughPrice();
                if (strikeThroughPrice == null || StringsKt.m130339n0(strikeThroughPrice)) {
                    strikeThroughPrice = null;
                }
                interfaceC3048aMo12172C.mo12271u(-175090641);
                if (strikeThroughPrice != null) {
                    m135660E(strikeThroughPrice, i14, interfaceC3048aMo12172C, i16 & 112, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                String lockupFormattedPoints = egdsPriceLockup.getLockupFormattedPoints();
                if (lockupFormattedPoints == null || StringsKt.m130339n0(lockupFormattedPoints)) {
                    lockupFormattedPoints = null;
                }
                interfaceC3048aMo12172C.mo12271u(-175086862);
                if (lockupFormattedPoints != null) {
                    m135675n(lockupFormattedPoints, i14, interfaceC3048aMo12172C, i16 & 112, 0);
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                InterfaceC3070c.c cVarM12798a = InterfaceC3070c.INSTANCE.m12798a();
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "PointsFirst");
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12798a, interfaceC3048aMo12172C, 48);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
                String leadingCaption = egdsPriceLockup.getLeadingCaption();
                if (leadingCaption == null || StringsKt.m130339n0(leadingCaption)) {
                    leadingCaption = null;
                }
                interfaceC3048aMo12172C.mo12271u(821883114);
                if (leadingCaption != null) {
                    m135673l(leadingCaption, i14, interfaceC3048aMo12172C, i16 & 112, 0);
                    Unit unit3 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                String lockupPrice = egdsPriceLockup.getLockupPrice();
                String str = (lockupPrice == null || StringsKt.m130339n0(lockupPrice)) ? null : lockupPrice;
                interfaceC3048aMo12172C.mo12271u(821886567);
                if (str != null) {
                    m135677p(str, i14, interfaceC3048aMo12172C, i16 & 112, 0);
                    Unit unit4 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1132289905);
                InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                InterfaceC3070c.c cVarM12806i = companion2.m12806i();
                Modifier.Companion companion3 = Modifier.INSTANCE;
                Modifier modifierM15206a2 = C3519q2.m15206a(companion3, "StrikeThroughNorPointsFirst");
                C2008g c2008g = C2008g.f10113a;
                InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a2);
                InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b2, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                C2038p1 c2038p12 = C2038p1.f10238a;
                String strikeThroughPrice2 = egdsPriceLockup.getStrikeThroughPrice();
                if (strikeThroughPrice2 == null || StringsKt.m130339n0(strikeThroughPrice2)) {
                    strikeThroughPrice2 = null;
                }
                interfaceC3048aMo12172C.mo12271u(821895986);
                if (strikeThroughPrice2 != null) {
                    m135660E(strikeThroughPrice2, i14, interfaceC3048aMo12172C, i16 & 112, 0);
                    C2049t1.m7612a(C2043r1.m7557A(companion3, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                    Unit unit5 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                String lockupPrice2 = egdsPriceLockup.getLockupPrice();
                if (lockupPrice2 == null || StringsKt.m130339n0(lockupPrice2)) {
                    lockupPrice2 = null;
                }
                interfaceC3048aMo12172C.mo12271u(821902663);
                if (lockupPrice2 != null) {
                    m135677p(lockupPrice2, i14, interfaceC3048aMo12172C, i16 & 112, 0);
                    Unit unit6 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
                InterfaceC3321k0 interfaceC3321k0M7537b3 = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048aMo12172C, 0);
                int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, companion3);
                Function0<InterfaceC3377c> function0M14357a3 = companion4.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a3);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7537b3, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion4.m14358b();
                if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                    interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                    interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                }
                C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion4.m14362f());
                String leadingCaption2 = egdsPriceLockup.getLeadingCaption();
                if (leadingCaption2 == null || StringsKt.m130339n0(leadingCaption2)) {
                    leadingCaption2 = null;
                }
                interfaceC3048aMo12172C.mo12271u(821906890);
                if (leadingCaption2 != null) {
                    m135673l(leadingCaption2, i14, interfaceC3048aMo12172C, i16 & 112, 0);
                    Unit unit7 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                String lockupFormattedPoints2 = egdsPriceLockup.getLockupFormattedPoints();
                String str2 = (lockupFormattedPoints2 == null || StringsKt.m130339n0(lockupFormattedPoints2)) ? null : lockupFormattedPoints2;
                interfaceC3048aMo12172C.mo12271u(821910701);
                if (str2 != null) {
                    m135675n(str2, i14, interfaceC3048aMo12172C, i16 & 112, 0);
                    Unit unit8 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: l52.g1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C43042n1.m135657B(egdsPriceLockup, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m135657B(EgdsPriceLockup egdsPriceLockup, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m135656A(egdsPriceLockup, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m135658C(final EgdsPriceLockup egdsPriceLockup, final int i14, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-517121039);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(egdsPriceLockup) ? 4 : 2) | i15;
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
                C3049b.m12472S(-517121039, i16, -1, "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.flightsFareInformation.fareInformationCard.RenderStrikeThroughFirst (PriceLockupFareExpandoCard.kt:46)");
            }
            String strikeThroughPrice = egdsPriceLockup.getStrikeThroughPrice();
            String str = null;
            if (strikeThroughPrice == null || StringsKt.m130339n0(strikeThroughPrice)) {
                strikeThroughPrice = null;
            }
            interfaceC3048aMo12172C.mo12271u(2063461912);
            if (strikeThroughPrice != null) {
                m135660E(strikeThroughPrice, i14, interfaceC3048aMo12172C, i16 & 112, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            if (egdsPriceLockup.getIsPointsFirst()) {
                interfaceC3048aMo12172C.mo12271u(-457097259);
                String lockupFormattedPoints = egdsPriceLockup.getLockupFormattedPoints();
                if (lockupFormattedPoints == null || StringsKt.m130339n0(lockupFormattedPoints)) {
                    lockupFormattedPoints = null;
                }
                interfaceC3048aMo12172C.mo12271u(2063466875);
                if (lockupFormattedPoints != null) {
                    m135675n(lockupFormattedPoints, i14, interfaceC3048aMo12172C, i16 & 112, 0);
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "StrikeThroughAndPointsFirst");
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
                String leadingCaption = egdsPriceLockup.getLeadingCaption();
                if (leadingCaption == null || StringsKt.m130339n0(leadingCaption)) {
                    leadingCaption = null;
                }
                interfaceC3048aMo12172C.mo12271u(1320293811);
                if (leadingCaption != null) {
                    m135673l(leadingCaption, i14, interfaceC3048aMo12172C, i16 & 112, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                String lockupPrice = egdsPriceLockup.getLockupPrice();
                if (lockupPrice != null && !StringsKt.m130339n0(lockupPrice)) {
                    str = lockupPrice;
                }
                interfaceC3048aMo12172C.mo12271u(1320297264);
                if (str != null) {
                    m135677p(str, i14, interfaceC3048aMo12172C, i16 & 112, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-456644318);
                String lockupPrice2 = egdsPriceLockup.getLockupPrice();
                if (lockupPrice2 == null || StringsKt.m130339n0(lockupPrice2)) {
                    lockupPrice2 = null;
                }
                interfaceC3048aMo12172C.mo12271u(2063481137);
                if (lockupPrice2 != null) {
                    m135677p(lockupPrice2, i14, interfaceC3048aMo12172C, i16 & 112, 0);
                    Unit unit3 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM15206a2 = C3519q2.m15206a(Modifier.INSTANCE, "StrikeThroughFirst");
                InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a2);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b2, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
                C2038p1 c2038p12 = C2038p1.f10238a;
                String leadingCaption2 = egdsPriceLockup.getLeadingCaption();
                if (leadingCaption2 == null || StringsKt.m130339n0(leadingCaption2)) {
                    leadingCaption2 = null;
                }
                interfaceC3048aMo12172C.mo12271u(1320307475);
                if (leadingCaption2 != null) {
                    m135673l(leadingCaption2, i14, interfaceC3048aMo12172C, i16 & 112, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                String lockupFormattedPoints2 = egdsPriceLockup.getLockupFormattedPoints();
                if (lockupFormattedPoints2 != null && !StringsKt.m130339n0(lockupFormattedPoints2)) {
                    str = lockupFormattedPoints2;
                }
                interfaceC3048aMo12172C.mo12271u(1320311286);
                if (str != null) {
                    m135675n(str, i14, interfaceC3048aMo12172C, i16 & 112, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: l52.i1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C43042n1.m135659D(egdsPriceLockup, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m135659D(EgdsPriceLockup egdsPriceLockup, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m135658C(egdsPriceLockup, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00af  */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m135660E(final java.lang.String r18, int r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            r0 = r18
            r9 = r21
            r10 = r22
            r1 = 1131085427(0x436afe73, float:234.99394)
            r2 = r20
            androidx.compose.runtime.a r6 = r2.mo12172C(r1)
            r2 = r10 & 1
            if (r2 == 0) goto L16
            r2 = r9 | 6
            goto L26
        L16:
            r2 = r9 & 6
            if (r2 != 0) goto L25
            boolean r2 = r6.mo12268t(r0)
            if (r2 == 0) goto L22
            r2 = 4
            goto L23
        L22:
            r2 = 2
        L23:
            r2 = r2 | r9
            goto L26
        L25:
            r2 = r9
        L26:
            r3 = r9 & 48
            if (r3 != 0) goto L3f
            r3 = r10 & 2
            if (r3 != 0) goto L39
            r3 = r19
            boolean r4 = r6.mo12283y(r3)
            if (r4 == 0) goto L3b
            r4 = 32
            goto L3d
        L39:
            r3 = r19
        L3b:
            r4 = 16
        L3d:
            r2 = r2 | r4
            goto L41
        L3f:
            r3 = r19
        L41:
            r4 = r2 & 19
            r5 = 18
            if (r4 != r5) goto L53
            boolean r4 = r6.mo12229d()
            if (r4 != 0) goto L4e
            goto L53
        L4e:
            r6.mo12256p()
            r14 = r3
            goto Lb2
        L53:
            r6.mo12207S()
            r4 = r9 & 1
            if (r4 == 0) goto L6c
            boolean r4 = r6.mo12259q()
            if (r4 == 0) goto L61
            goto L6c
        L61:
            r6.mo12256p()
            r4 = r10 & 2
            if (r4 == 0) goto L6a
        L68:
            r2 = r2 & (-113(0xffffffffffffff8f, float:NaN))
        L6a:
            r14 = r3
            goto L77
        L6c:
            r4 = r10 & 2
            if (r4 == 0) goto L6a
            i2.j$a r3 = p307i2.C33519j.INSTANCE
            int r3 = r3.m99530f()
            goto L68
        L77:
            r6.mo12189J()
            boolean r3 = androidx.compose.runtime.C3049b.m12463J()
            if (r3 == 0) goto L86
            r3 = -1
            java.lang.String r4 = "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.flightsFareInformation.fareInformationCard.StrikeThroughPrice (PriceLockupFareExpandoCard.kt:105)"
            androidx.compose.runtime.C3049b.m12472S(r1, r2, r3, r4)
        L86:
            i2.k$a r1 = p307i2.C33520k.INSTANCE
            i2.k r15 = r1.m99539b()
            md3.a$b r11 = new md3.a$b
            r16 = 3
            r17 = 0
            r12 = 0
            r13 = 0
            r11.<init>(r12, r13, r14, r15, r16, r17)
            r1 = r2 & 14
            int r2 = md3.AbstractC52073a.b.f208126f
            int r2 = r2 << 3
            r7 = r1 | r2
            r8 = 60
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r1 = r11
            com.expediagroup.egds.components.core.composables.C18465v0.m46468a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            boolean r1 = androidx.compose.runtime.C3049b.m12463J()
            if (r1 == 0) goto Lb2
            androidx.compose.runtime.C3049b.m12471R()
        Lb2:
            n0.i2 r1 = r6.mo12181F()
            if (r1 == 0) goto Lc0
            l52.m1 r2 = new l52.m1
            r2.<init>()
            r1.mo12535a(r2)
        Lc0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: l52.C43042n1.m135660E(java.lang.String, int, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: F */
    public static final Unit m135661F(String str, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m135660E(str, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ab  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m135673l(final java.lang.String r18, int r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            r0 = r18
            r9 = r21
            r10 = r22
            r1 = -864140643(0xffffffffcc7e429d, float:-6.6652788E7)
            r2 = r20
            androidx.compose.runtime.a r6 = r2.mo12172C(r1)
            r2 = r10 & 1
            if (r2 == 0) goto L16
            r2 = r9 | 6
            goto L26
        L16:
            r2 = r9 & 6
            if (r2 != 0) goto L25
            boolean r2 = r6.mo12268t(r0)
            if (r2 == 0) goto L22
            r2 = 4
            goto L23
        L22:
            r2 = 2
        L23:
            r2 = r2 | r9
            goto L26
        L25:
            r2 = r9
        L26:
            r3 = r9 & 48
            if (r3 != 0) goto L3f
            r3 = r10 & 2
            if (r3 != 0) goto L39
            r3 = r19
            boolean r4 = r6.mo12283y(r3)
            if (r4 == 0) goto L3b
            r4 = 32
            goto L3d
        L39:
            r3 = r19
        L3b:
            r4 = 16
        L3d:
            r2 = r2 | r4
            goto L41
        L3f:
            r3 = r19
        L41:
            r4 = r2 & 19
            r5 = 18
            if (r4 != r5) goto L53
            boolean r4 = r6.mo12229d()
            if (r4 != 0) goto L4e
            goto L53
        L4e:
            r6.mo12256p()
            r14 = r3
            goto Lae
        L53:
            r6.mo12207S()
            r4 = r9 & 1
            if (r4 == 0) goto L6c
            boolean r4 = r6.mo12259q()
            if (r4 == 0) goto L61
            goto L6c
        L61:
            r6.mo12256p()
            r4 = r10 & 2
            if (r4 == 0) goto L6a
        L68:
            r2 = r2 & (-113(0xffffffffffffff8f, float:NaN))
        L6a:
            r14 = r3
            goto L77
        L6c:
            r4 = r10 & 2
            if (r4 == 0) goto L6a
            i2.j$a r3 = p307i2.C33519j.INSTANCE
            int r3 = r3.m99530f()
            goto L68
        L77:
            r6.mo12189J()
            boolean r3 = androidx.compose.runtime.C3049b.m12463J()
            if (r3 == 0) goto L86
            r3 = -1
            java.lang.String r4 = "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.flightsFareInformation.fareInformationCard.LeadingCaption (PriceLockupFareExpandoCard.kt:134)"
            androidx.compose.runtime.C3049b.m12472S(r1, r2, r3, r4)
        L86:
            md3.a$e r11 = new md3.a$e
            md3.d r12 = md3.EnumC52076d.f208150g
            r16 = 10
            r17 = 0
            r13 = 0
            r15 = 0
            r11.<init>(r12, r13, r14, r15, r16, r17)
            r1 = r2 & 14
            int r2 = md3.AbstractC52073a.e.f208129f
            int r2 = r2 << 3
            r7 = r1 | r2
            r8 = 60
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r1 = r11
            com.expediagroup.egds.components.core.composables.C18465v0.m46468a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            boolean r1 = androidx.compose.runtime.C3049b.m12463J()
            if (r1 == 0) goto Lae
            androidx.compose.runtime.C3049b.m12471R()
        Lae:
            n0.i2 r1 = r6.mo12181F()
            if (r1 == 0) goto Lbc
            l52.l1 r2 = new l52.l1
            r2.<init>()
            r1.mo12535a(r2)
        Lbc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: l52.C43042n1.m135673l(java.lang.String, int, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m135674m(String str, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m135673l(str, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ab  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m135675n(final java.lang.String r18, int r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            r0 = r18
            r9 = r21
            r10 = r22
            r1 = 810248474(0x304b691a, float:7.400033E-10)
            r2 = r20
            androidx.compose.runtime.a r6 = r2.mo12172C(r1)
            r2 = r10 & 1
            if (r2 == 0) goto L16
            r2 = r9 | 6
            goto L26
        L16:
            r2 = r9 & 6
            if (r2 != 0) goto L25
            boolean r2 = r6.mo12268t(r0)
            if (r2 == 0) goto L22
            r2 = 4
            goto L23
        L22:
            r2 = 2
        L23:
            r2 = r2 | r9
            goto L26
        L25:
            r2 = r9
        L26:
            r3 = r9 & 48
            if (r3 != 0) goto L3f
            r3 = r10 & 2
            if (r3 != 0) goto L39
            r3 = r19
            boolean r4 = r6.mo12283y(r3)
            if (r4 == 0) goto L3b
            r4 = 32
            goto L3d
        L39:
            r3 = r19
        L3b:
            r4 = 16
        L3d:
            r2 = r2 | r4
            goto L41
        L3f:
            r3 = r19
        L41:
            r4 = r2 & 19
            r5 = 18
            if (r4 != r5) goto L53
            boolean r4 = r6.mo12229d()
            if (r4 != 0) goto L4e
            goto L53
        L4e:
            r6.mo12256p()
            r14 = r3
            goto Lae
        L53:
            r6.mo12207S()
            r4 = r9 & 1
            if (r4 == 0) goto L6c
            boolean r4 = r6.mo12259q()
            if (r4 == 0) goto L61
            goto L6c
        L61:
            r6.mo12256p()
            r4 = r10 & 2
            if (r4 == 0) goto L6a
        L68:
            r2 = r2 & (-113(0xffffffffffffff8f, float:NaN))
        L6a:
            r14 = r3
            goto L77
        L6c:
            r4 = r10 & 2
            if (r4 == 0) goto L6a
            i2.j$a r3 = p307i2.C33519j.INSTANCE
            int r3 = r3.m99530f()
            goto L68
        L77:
            r6.mo12189J()
            boolean r3 = androidx.compose.runtime.C3049b.m12463J()
            if (r3 == 0) goto L86
            r3 = -1
            java.lang.String r4 = "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.flightsFareInformation.fareInformationCard.LockupFormattedPoints (PriceLockupFareExpandoCard.kt:148)"
            androidx.compose.runtime.C3049b.m12472S(r1, r2, r3, r4)
        L86:
            md3.a$e r11 = new md3.a$e
            md3.d r12 = md3.EnumC52076d.f208150g
            r16 = 10
            r17 = 0
            r13 = 0
            r15 = 0
            r11.<init>(r12, r13, r14, r15, r16, r17)
            r1 = r2 & 14
            int r2 = md3.AbstractC52073a.e.f208129f
            int r2 = r2 << 3
            r7 = r1 | r2
            r8 = 60
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r1 = r11
            com.expediagroup.egds.components.core.composables.C18465v0.m46468a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            boolean r1 = androidx.compose.runtime.C3049b.m12463J()
            if (r1 == 0) goto Lae
            androidx.compose.runtime.C3049b.m12471R()
        Lae:
            n0.i2 r1 = r6.mo12181F()
            if (r1 == 0) goto Lbc
            l52.d1 r2 = new l52.d1
            r2.<init>()
            r1.mo12535a(r2)
        Lbc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: l52.C43042n1.m135675n(java.lang.String, int, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: o */
    public static final Unit m135676o(String str, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m135675n(str, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ac  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m135677p(final java.lang.String r18, int r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            r0 = r18
            r9 = r21
            r10 = r22
            r1 = -1428621276(0xffffffffaad8f824, float:-3.854149E-13)
            r2 = r20
            androidx.compose.runtime.a r6 = r2.mo12172C(r1)
            r2 = r10 & 1
            if (r2 == 0) goto L16
            r2 = r9 | 6
            goto L26
        L16:
            r2 = r9 & 6
            if (r2 != 0) goto L25
            boolean r2 = r6.mo12268t(r0)
            if (r2 == 0) goto L22
            r2 = 4
            goto L23
        L22:
            r2 = 2
        L23:
            r2 = r2 | r9
            goto L26
        L25:
            r2 = r9
        L26:
            r3 = r9 & 48
            if (r3 != 0) goto L3f
            r3 = r10 & 2
            if (r3 != 0) goto L39
            r3 = r19
            boolean r4 = r6.mo12283y(r3)
            if (r4 == 0) goto L3b
            r4 = 32
            goto L3d
        L39:
            r3 = r19
        L3b:
            r4 = 16
        L3d:
            r2 = r2 | r4
            goto L41
        L3f:
            r3 = r19
        L41:
            r4 = r2 & 19
            r5 = 18
            if (r4 != r5) goto L53
            boolean r4 = r6.mo12229d()
            if (r4 != 0) goto L4e
            goto L53
        L4e:
            r6.mo12256p()
            r14 = r3
            goto Laf
        L53:
            r6.mo12207S()
            r4 = r9 & 1
            if (r4 == 0) goto L6c
            boolean r4 = r6.mo12259q()
            if (r4 == 0) goto L61
            goto L6c
        L61:
            r6.mo12256p()
            r4 = r10 & 2
            if (r4 == 0) goto L6a
        L68:
            r2 = r2 & (-113(0xffffffffffffff8f, float:NaN))
        L6a:
            r14 = r3
            goto L77
        L6c:
            r4 = r10 & 2
            if (r4 == 0) goto L6a
            i2.j$a r3 = p307i2.C33519j.INSTANCE
            int r3 = r3.m99530f()
            goto L68
        L77:
            r6.mo12189J()
            boolean r3 = androidx.compose.runtime.C3049b.m12463J()
            if (r3 == 0) goto L86
            r3 = -1
            java.lang.String r4 = "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.flightsFareInformation.fareInformationCard.LockupPrice (PriceLockupFareExpandoCard.kt:119)"
            androidx.compose.runtime.C3049b.m12472S(r1, r2, r3, r4)
        L86:
            md3.a$d r11 = new md3.a$d
            md3.d r12 = md3.EnumC52076d.f208149f
            md3.c r13 = md3.EnumC52075c.f208135f
            r16 = 8
            r17 = 0
            r15 = 0
            r11.<init>(r12, r13, r14, r15, r16, r17)
            r1 = r2 & 14
            int r2 = md3.AbstractC52073a.d.f208128f
            int r2 = r2 << 3
            r7 = r1 | r2
            r8 = 60
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r1 = r11
            com.expediagroup.egds.components.core.composables.C18465v0.m46468a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            boolean r1 = androidx.compose.runtime.C3049b.m12463J()
            if (r1 == 0) goto Laf
            androidx.compose.runtime.C3049b.m12471R()
        Laf:
            n0.i2 r1 = r6.mo12181F()
            if (r1 == 0) goto Lbd
            l52.k1 r2 = new l52.k1
            r2.<init>()
            r1.mo12535a(r2)
        Lbd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: l52.C43042n1.m135677p(java.lang.String, int, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m135678q(String str, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m135677p(str, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x018d  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m135679r(@org.jetbrains.annotations.NotNull final ge.EgdsPriceLockup r17, androidx.compose.p019ui.Modifier r18, l52.EnumC43006b1 r19, boolean r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 515
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l52.C43042n1.m135679r(ge.r6, androidx.compose.ui.Modifier, l52.b1, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: s */
    public static final Unit m135680s(EgdsPriceLockup egdsPriceLockup, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, egdsPriceLockup.getAccessibilityPrice());
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m135681t(EgdsPriceLockup egdsPriceLockup, Modifier modifier, EnumC43006b1 enumC43006b1, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m135679r(egdsPriceLockup, modifier, enumC43006b1, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00be  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m135682u(final java.lang.String r18, int r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            r0 = r18
            r9 = r21
            r10 = r22
            r1 = 603398758(0x23f72266, float:2.6794362E-17)
            r2 = r20
            androidx.compose.runtime.a r6 = r2.mo12172C(r1)
            r2 = r10 & 1
            if (r2 == 0) goto L16
            r2 = r9 | 6
            goto L26
        L16:
            r2 = r9 & 6
            if (r2 != 0) goto L25
            boolean r2 = r6.mo12268t(r0)
            if (r2 == 0) goto L22
            r2 = 4
            goto L23
        L22:
            r2 = 2
        L23:
            r2 = r2 | r9
            goto L26
        L25:
            r2 = r9
        L26:
            r3 = r9 & 48
            if (r3 != 0) goto L3f
            r3 = r10 & 2
            if (r3 != 0) goto L39
            r3 = r19
            boolean r4 = r6.mo12283y(r3)
            if (r4 == 0) goto L3b
            r4 = 32
            goto L3d
        L39:
            r3 = r19
        L3b:
            r4 = 16
        L3d:
            r2 = r2 | r4
            goto L41
        L3f:
            r3 = r19
        L41:
            r4 = r2 & 19
            r5 = 18
            if (r4 != r5) goto L54
            boolean r4 = r6.mo12229d()
            if (r4 != 0) goto L4e
            goto L54
        L4e:
            r6.mo12256p()
            r14 = r3
            goto Lc1
        L54:
            r6.mo12207S()
            r4 = r9 & 1
            if (r4 == 0) goto L6d
            boolean r4 = r6.mo12259q()
            if (r4 == 0) goto L62
            goto L6d
        L62:
            r6.mo12256p()
            r4 = r10 & 2
            if (r4 == 0) goto L6b
        L69:
            r2 = r2 & (-113(0xffffffffffffff8f, float:NaN))
        L6b:
            r14 = r3
            goto L78
        L6d:
            r4 = r10 & 2
            if (r4 == 0) goto L6b
            i2.j$a r3 = p307i2.C33519j.INSTANCE
            int r3 = r3.m99530f()
            goto L69
        L78:
            r6.mo12189J()
            boolean r3 = androidx.compose.runtime.C3049b.m12463J()
            if (r3 == 0) goto L87
            r3 = -1
            java.lang.String r4 = "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.flightsFareInformation.fareInformationCard.PriceSubtextBold (PriceLockupFareExpandoCard.kt:179)"
            androidx.compose.runtime.C3049b.m12472S(r1, r2, r3, r4)
        L87:
            md3.a$a r11 = new md3.a$a
            md3.d r12 = md3.EnumC52076d.f208150g
            r16 = 10
            r17 = 0
            r13 = 0
            r15 = 0
            r11.<init>(r12, r13, r14, r15, r16, r17)
            r1 = r2 & 14
            int r2 = md3.AbstractC52073a.a.f208125f
            int r2 = r2 << 3
            r7 = r1 | r2
            r8 = 60
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r1 = r11
            com.expediagroup.egds.components.core.composables.C18465v0.m46468a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.p019ui.Modifier.INSTANCE
            com.expediagroup.egds.tokens.c r2 = com.expediagroup.egds.tokens.C18518c.f60317a
            int r3 = com.expediagroup.egds.tokens.C18518c.f60318b
            float r2 = r2.m48469t5(r6, r3)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.C2043r1.m7574i(r1, r2)
            r2 = 0
            androidx.compose.foundation.layout.C2049t1.m7612a(r1, r6, r2)
            boolean r1 = androidx.compose.runtime.C3049b.m12463J()
            if (r1 == 0) goto Lc1
            androidx.compose.runtime.C3049b.m12471R()
        Lc1:
            n0.i2 r1 = r6.mo12181F()
            if (r1 == 0) goto Lcf
            l52.j1 r2 = new l52.j1
            r2.<init>()
            r1.mo12535a(r2)
        Lcf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: l52.C43042n1.m135682u(java.lang.String, int, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: v */
    public static final Unit m135683v(String str, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m135682u(str, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ce  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m135684w(final java.util.List<java.lang.String> r19, int r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l52.C43042n1.m135684w(java.util.List, int, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: x */
    public static final Unit m135685x(List list, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m135684w(list, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ce  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m135686y(final java.util.List<java.lang.String> r19, int r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l52.C43042n1.m135686y(java.util.List, int, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: z */
    public static final Unit m135687z(List list, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m135686y(list, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }
}
