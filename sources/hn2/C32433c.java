package hn2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.EnumC2048t0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import f00.ProductReviewFragment;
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
import md3.AbstractC52073a;
import md3.EnumC52076d;
import sa2.C68127b;

/* compiled from: ProductReviewItemManagementResponses.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"", "Lf00/u$b;", "responses", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hn2.c */
/* loaded from: classes2.dex */
public final class C32433c {
    /* renamed from: c */
    public static final void m96039c(final List<ProductReviewFragment.ManagementResponse> list, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048a3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1758469392);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1758469392, i15, -1, "com.eg.shareduicomponents.product.reviewDetails.reviewslist.views.ProductReviewItemManagementResponses (ProductReviewItemManagementResponses.kt:23)");
            }
            List<ProductReviewFragment.ManagementResponse> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hn2.a
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C32433c.m96040d(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            for (ProductReviewFragment.ManagementResponse managementResponse : list) {
                if (managementResponse.getReviewSectionFragment().getText() == null || managementResponse.getReviewSectionFragment().getTitle() == null) {
                    interfaceC3048a3 = interfaceC3048aMo12172C;
                } else {
                    Modifier.Companion companion = Modifier.INSTANCE;
                    Modifier modifierM7573h = C2043r1.m7573h(C2042r0.m7555a(companion, EnumC2048t0.Min), 0.0f, 1, null);
                    C2008g c2008g = C2008g.f10113a;
                    C2008g.e eVarM7426g = c2008g.m7426g();
                    InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                    InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion2.m12809l(), interfaceC3048aMo12172C, 0);
                    int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
                    C18518c c18518c = C18518c.f60317a;
                    int i16 = C18518c.f60318b;
                    InterfaceC3048a interfaceC3048a4 = interfaceC3048aMo12172C;
                    C68127b.m213824b(C1998d1.m7352o(companion, 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 11, null), 0L, c18518c.m48268U1(interfaceC3048aMo12172C, i16), interfaceC3048a4, 0, 2);
                    InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a4, 0);
                    int iM167445a2 = C53447i.m167445a(interfaceC3048a4, 0);
                    InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a4.mo12239i();
                    Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a4, companion);
                    Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
                    if (interfaceC3048a4.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a4.mo12250n();
                    if (interfaceC3048a4.getInserting()) {
                        interfaceC3048a4.mo12213V(function0M14357a2);
                    } else {
                        interfaceC3048a4.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a4);
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                    if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                        interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                        interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                    C2044s c2044s = C2044s.f10280a;
                    String title = managementResponse.getReviewSectionFragment().getTitle();
                    AbstractC52073a.b bVar = new AbstractC52073a.b(EnumC52076d.f208150g, null, 0, null, 14, null);
                    Modifier modifierM15206a = C3519q2.m15206a(companion, "MANAGEMENT_RESPONSE_TITLE");
                    int i17 = AbstractC52073a.b.f208126f;
                    C18465v0.m46468a(title, bVar, modifierM15206a, 0, 0, null, interfaceC3048a4, (i17 << 3) | 384, 56);
                    C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48112A5(interfaceC3048a4, i16)), interfaceC3048a4, 0);
                    C18465v0.m46468a(managementResponse.getReviewSectionFragment().getText(), new AbstractC52073a.b(null, null, 0, null, 15, null), C3519q2.m15206a(companion, "MANAGEMENT_RESPONSE_TEXT"), 0, 0, null, interfaceC3048a4, (i17 << 3) | 384, 56);
                    interfaceC3048a3 = interfaceC3048a4;
                    interfaceC3048a3.mo12244l();
                    interfaceC3048a3.mo12244l();
                }
                interfaceC3048aMo12172C = interfaceC3048a3;
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: hn2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32433c.m96041e(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m96040d(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m96039c(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m96041e(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m96039c(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
