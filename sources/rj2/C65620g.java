package rj2;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3073a;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsBadge;
import ge.EgdsStandardBadge;
import iq1.C35325f;
import java.util.List;
import ke.Image;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.PackageSearchCardMediaSection;
import kotlin.PackageSearchCardMediaSectionGallery;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;

/* compiled from: MediaSection.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a/\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\u0014\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000bH\u0003¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Ldh1/p;", "mediaSectionData", "", "m", "(Ldh1/p;Landroidx/compose/runtime/a;I)V", "Lge/r7;", "badge", "g", "(Lge/r7;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "Ln0/i1;", "", "Lke/c2;", "data", "j", "(Landroidx/compose/ui/Modifier;Ln0/i1;Landroidx/compose/runtime/a;II)V", "packages_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rj2.g */
/* loaded from: classes2.dex */
public final class C65620g {
    /* renamed from: g */
    public static final void m205189g(final EgdsStandardBadge egdsStandardBadge, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-574756184);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egdsStandardBadge) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-574756184, i15, -1, "com.eg.shareduicomponents.packages.packageSearch.card.Badge (MediaSection.kt:59)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7569d = C2043r1.m7569d(companion, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7569d, c18518c.m48112A5(interfaceC3048aMo12172C, i17), 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i17), c18518c.m48112A5(interfaceC3048aMo12172C, i17), 2, null);
            Color.Companion companion2 = Color.INSTANCE;
            Modifier modifierM6778d = C1882e.m6778d(modifierM7352o, companion2.m13137g(), null, 2, null);
            interfaceC3048aMo12172C.mo12271u(-1562782903);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: rj2.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C65620g.m205191i((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM6778d, (Function1) objMo12199O);
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12799b(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241495c);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2024l c2024l = C2024l.f10204a;
            InterfaceC3070c.c cVarM12809l = companion3.m12809l();
            C2008g.e eVarM7435p = C2008g.f10113a.m7435p(c18518c.m48461s5(interfaceC3048aMo12172C, i17), companion3.m12808k());
            Modifier modifierM6778d2 = C1882e.m6778d(companion, companion2.m13137g(), null, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7435p, cVarM12809l, interfaceC3048aMo12172C, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6778d2);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(339701084);
            if (egdsStandardBadge != null) {
                i16 = i17;
                C35325f.m105605c(null, egdsStandardBadge, null, interfaceC3048aMo12172C, (i15 << 3) & 112, 5);
            } else {
                i16 = i17;
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48143E4(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65620g.m205190h(egdsStandardBadge, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m205190h(EgdsStandardBadge egdsStandardBadge, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m205189g(egdsStandardBadge, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m205191i(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m205192j(Modifier modifier, final InterfaceC53449i1<List<Image>> interfaceC53449i1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier3;
        Image image;
        Image image2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1643222901);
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
            i16 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1643222901, i16, -1, "com.eg.shareduicomponents.packages.packageSearch.card.Image (MediaSection.kt:95)");
            }
            List<Image> value = interfaceC53449i1.getValue();
            String strM120541e = null;
            String strM120543g = (value == null || (image2 = (Image) CollectionsKt.firstOrNull(value)) == null) ? null : image2.m120543g();
            AbstractC62206h.Remote remote = new AbstractC62206h.Remote(strM120543g == null ? "" : strM120543g, false, null, false, 14, null);
            Modifier modifierM7569d = C2043r1.m7569d(C3080h.m12844b(C2043r1.m7576k(modifier4, C18518c.f60317a.m48175I4(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null)), 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(695586209);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: rj2.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C65620g.m205193k((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM12816a = C3073a.m12816a(C1882e.m6778d(C77028m.m241495c(modifierM7569d, (Function1) objMo12199O), Color.INSTANCE.m13137g(), null, 2, null), 1.0f);
            List<Image> value2 = interfaceC53449i1.getValue();
            if (value2 != null && (image = (Image) CollectionsKt.firstOrNull(value2)) != null) {
                strM120541e = image.m120541e();
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            modifier3 = modifier4;
            C18399a0.m45666b(remote, modifierM12816a, strM120541e == null ? "" : strM120541e, null, EnumC62199a.f247571h, null, null, 0, false, null, null, null, null, interfaceC3048a2, 24576, 0, 8168);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65620g.m205194l(modifier3, interfaceC53449i1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m205193k(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m205194l(Modifier modifier, InterfaceC53449i1 interfaceC53449i1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m205192j(modifier, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m205195m(final PackageSearchCardMediaSection packageSearchCardMediaSection, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EgdsBadge badge;
        PackageSearchCardMediaSectionGallery gallery;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1699813260);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(packageSearchCardMediaSection) : interfaceC3048aMo12172C.mo12203Q(packageSearchCardMediaSection) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1699813260, i15, -1, "com.eg.shareduicomponents.packages.packageSearch.card.MediaSection (MediaSection.kt:33)");
            }
            List<Image> listM64120b = (packageSearchCardMediaSection == null || (gallery = packageSearchCardMediaSection.getGallery()) == null) ? null : gallery.m64120b();
            interfaceC3048aMo12172C.mo12271u(-1819739150);
            int i16 = i15 & 14;
            boolean z14 = i16 == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12268t(packageSearchCardMediaSection));
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(listM64120b, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            final EgdsStandardBadge egdsStandardBadge = (packageSearchCardMediaSection == null || (badge = packageSearchCardMediaSection.getBadge()) == null) ? null : badge.getEgdsStandardBadge();
            Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7569d(C2043r1.m7557A(Modifier.INSTANCE, C18518c.f60317a.m48135D4(interfaceC3048aMo12172C, C18518c.f60318b)), 0.0f, 1, null), Color.INSTANCE.m13137g(), null, 2, null);
            interfaceC3048aMo12172C.mo12271u(-1819729348);
            boolean zMo12203Q = (i16 == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(packageSearchCardMediaSection))) | interfaceC3048aMo12172C.mo12203Q(egdsStandardBadge);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: rj2.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C65620g.m205196n(packageSearchCardMediaSection, egdsStandardBadge, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM6778d, (Function1) objMo12199O2);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241495c);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            m205192j(null, interfaceC53449i1, interfaceC3048aMo12172C, 0, 1);
            m205189g(egdsStandardBadge, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65620g.m205197o(packageSearchCardMediaSection, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m205196n(PackageSearchCardMediaSection packageSearchCardMediaSection, EgdsStandardBadge egdsStandardBadge, InterfaceC77038w clearAndSetSemantics) {
        String text;
        PackageSearchCardMediaSectionGallery gallery;
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        StringBuilder sb4 = new StringBuilder();
        String accessibilityHeadingText = (packageSearchCardMediaSection == null || (gallery = packageSearchCardMediaSection.getGallery()) == null) ? null : gallery.getAccessibilityHeadingText();
        if (accessibilityHeadingText == null) {
            accessibilityHeadingText = "";
        }
        sb4.append(accessibilityHeadingText);
        sb4.append(" ");
        if (egdsStandardBadge != null && (text = egdsStandardBadge.getText()) != null) {
            String str = text.length() > 0 ? text : null;
            if (str != null) {
                sb4.append(str);
            }
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C77035t.m241632d0(clearAndSetSemantics, string);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m205197o(PackageSearchCardMediaSection packageSearchCardMediaSection, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m205195m(packageSearchCardMediaSection, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
