package m02;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.account.signin.viewmodel.MFADialogViewModel;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.google.android.gms.location.GeofenceStatusCodes;
import dd3.AbstractC21641d;
import dd3.AbstractC21644g;
import dd3.EnumC21639b;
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
import org.jetbrains.annotations.NotNull;
import pq1.C60875j;
import sb3.EnumC68178c;

/* compiled from: CatRecsModuleLoading.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u000f\u0010\u0005\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Landroidx/compose/foundation/layout/f1;", "paddingValues", "", "e", "(Landroidx/compose/foundation/layout/f1;Landroidx/compose/runtime/a;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/a;I)V", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m02.c */
/* loaded from: classes19.dex */
public final class C45740c {
    /* renamed from: c */
    public static final void m144083c(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-292621179);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-292621179, i14, -1, "com.eg.shareduicomponents.discovery.modules.CardContent (CatRecsModuleLoading.kt:69)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.mo12169B()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            EnumC21639b enumC21639b = EnumC21639b.f74830d;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C60875j.m190233i(null, enumC21639b, 0.0f, c18518c.m48127C4(interfaceC3048aMo12172C, i15), 0.0f, null, true, null, interfaceC3048aMo12172C, 1572912, 181);
            C18449p0.m46232b(false, new AbstractC21644g.b.Primary(AbstractC21641d.a.f74838a), C1998d1.m7348k(companion, c18518c.m48163H0(interfaceC3048aMo12172C, i15)), 0, false, null, null, null, C45776l.f183823a.m144184b(), interfaceC3048aMo12172C, (AbstractC21644g.b.Primary.f74855d << 3) | 100663302, 248);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: m02.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45740c.m144084d(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m144084d(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m144083c(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final void m144085e(@NotNull final InterfaceC2006f1 paddingValues, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(777498920);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(paddingValues) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(777498920, i15, -1, "com.eg.shareduicomponents.discovery.modules.CatRecsModuleLoading (CatRecsModuleLoading.kt:29)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Object obj = null;
            Modifier modifierM7561E = C2043r1.m7561E(C2043r1.m7573h(companion, 0.0f, 1, null), null, false, 3, null);
            C18516a c18516a = C18516a.f60310a;
            int i16 = C18516a.f60311b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7347j(C1882e.m6778d(modifierM7561E, c18516a.m47731lp(interfaceC3048aMo12172C, i16), null, 2, null), paddingValues), "Discovery Tabbed List Module Loading");
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48120B5(interfaceC3048aMo12172C, i17));
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, companion2.m12804g(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.mo12169B()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            float f14 = 0.0f;
            int i18 = 1;
            Modifier modifierM6777c = C1882e.m6777c(C2043r1.m7561E(C2043r1.m7573h(companion, 0.0f, 1, null), null, false, 3, null), c18516a.m47731lp(interfaceC3048aMo12172C, i16), C2329e.m8720d(c18518c.m48317a5(interfaceC3048aMo12172C, i17)));
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i17)), companion2.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6777c);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.mo12169B()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(-825777741);
            int i19 = 0;
            while (i19 < 4) {
                C18518c c18518c2 = C18518c.f60317a;
                int i24 = C18518c.f60318b;
                InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                C60875j.m190233i(null, null, 0.0f, c18518c2.m48128C5(interfaceC3048aMo12172C, i24), c18518c2.m48509y5(interfaceC3048aMo12172C, i24), null, false, null, interfaceC3048a2, 0, MFADialogViewModel.CHALLENGE);
                obj = obj;
                i19++;
                f14 = f14;
                i18 = i18;
                interfaceC3048aMo12172C = interfaceC3048a2;
            }
            InterfaceC3048a interfaceC3048a3 = interfaceC3048aMo12172C;
            interfaceC3048a3.mo12262r();
            interfaceC3048a3.mo12244l();
            interfaceC3048aMo12172C = interfaceC3048a3;
            C18436j.m46020j(false, C2043r1.m7573h(Modifier.INSTANCE, f14, i18, obj), null, null, EnumC68178c.f272728e, false, false, false, null, null, C45776l.f183823a.m144183a(), interfaceC3048aMo12172C, 24630, 6, GeofenceStatusCodes.GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: m02.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C45740c.m144086f(paddingValues, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m144086f(InterfaceC2006f1 interfaceC2006f1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m144085e(interfaceC2006f1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
