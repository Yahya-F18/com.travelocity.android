package kotlin;

import android.content.Context;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsHeading;
import hz2.C33414c;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.um0;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p358jt.HelpCenterTripViewQuery;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qq1.C62931l;
import ri2.C65483a;
import rz2.C66892f0;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: HelpCenterTripSignInView.kt.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t²\u0006\u000e\u0010\b\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ljt/l$k;", "signInDetails", "Landroidx/compose/ui/Modifier;", "modifier", "", "d", "(Ljt/l$k;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "", "signInView", "help-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: o72.k1 */
/* loaded from: classes19.dex */
public final class C57074k1 {
    /* renamed from: d */
    public static final void m177926d(@NotNull final HelpCenterTripViewQuery.HelpCenterSignInCTAView signInDetails, @NotNull final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(signInDetails, "signInDetails");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1266745147);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(signInDetails) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1266745147, i15, -1, "com.eg.shareduicomponents.helpcenter.tripview.HelpCenterTripSignInView (HelpCenterTripSignInView.kt.kt:36)");
            }
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            final String str = C33414c.f126050a.m99016a(C66892f0.m209675E(interfaceC3048aMo12172C, 0)) + "://signin";
            interfaceC3048aMo12172C.mo12271u(-1897354321);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            if (m177927e(interfaceC53449i1)) {
                C2008g c2008g = C2008g.f10113a;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                float fM48128C5 = c18518c.m48128C5(interfaceC3048aMo12172C, i16);
                InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                C2008g.m mVarM7436q = c2008g.m7436q(fM48128C5, companion2.m12809l());
                InterfaceC3070c.b bVarM12804g = companion2.m12804g();
                Modifier modifierM7352o = C1998d1.m7352o(modifier, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 10, null);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7436q, bVarM12804g, interfaceC3048aMo12172C, 48);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
                C18399a0.m45666b(new AbstractC62206h.Remote(signInDetails.getIllustration().getIllustration().getUrl(), false, null, false, 14, null), null, null, new AbstractC62205g.SizeValue(c18518c.m48199L4(interfaceC3048aMo12172C, i16), c18518c.m48199L4(interfaceC3048aMo12172C, i16), null), null, null, null, 0, false, null, null, null, null, interfaceC3048aMo12172C, 0, 0, 8182);
                C62931l.m195906b(null, new EgdsHeading(signInDetails.getHeading(), um0.f202305l), null, null, C33519j.INSTANCE.m99525a(), interfaceC3048aMo12172C, 0, 13);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                EnumC82438h enumC82438h = EnumC82438h.f340253g;
                EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(enumC82438h), null, signInDetails.getSignInButton().getPrimary(), false, false, false, null, 122, null);
                Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
                interfaceC3048aMo12172C.mo12271u(-1926276531);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(context) | interfaceC3048aMo12172C.mo12268t(str);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: o72.h1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C57074k1.m177929g(context, str);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O2, modifierM7573h, null, interfaceC3048aMo12172C, 384, 8);
                EGDSButtonAttributes eGDSButtonAttributes2 = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(enumC82438h, null, 2, null), null, signInDetails.getDismissButton().getPrimary(), false, false, false, null, 122, null);
                interfaceC3048aMo12172C.mo12271u(-1926264537);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: o72.i1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C57074k1.m177930h(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSButtonKt.m45617f(eGDSButtonAttributes2, (Function0) objMo12199O3, null, null, interfaceC3048aMo12172C, 48, 12);
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o72.j1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C57074k1.m177931i(signInDetails, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final boolean m177927e(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: f */
    public static final void m177928f(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: g */
    public static final Unit m177929g(Context context, String str) {
        C65483a.m204830c(C65483a.f262433a, context, str, false, false, false, false, false, 124, null);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m177930h(InterfaceC53449i1 interfaceC53449i1) {
        m177928f(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m177931i(HelpCenterTripViewQuery.HelpCenterSignInCTAView helpCenterSignInCTAView, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m177926d(helpCenterSignInCTAView, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
