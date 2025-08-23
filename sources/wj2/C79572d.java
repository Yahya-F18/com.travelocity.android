package wj2;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsStandardLink;
import ke.UiLinkAction;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.hn0;
import org.jetbrains.annotations.NotNull;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import qq1.C62915c0;

/* compiled from: PackageSearchResultExplanationLink.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a-\u0010\u0006\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t²\u0006\u000e\u0010\b\u001a\u0004\u0018\u00010\u00008\nX\u008a\u0084\u0002"}, m122960d2 = {"Lge/x7;", "explanationLink", "Lkotlin/Function1;", "Lke/s3;", "", "onClick", "d", "(Lge/x7;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "explanationLinkData", "packages_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wj2.d */
/* loaded from: classes2.dex */
public final class C79572d {
    /* renamed from: d */
    public static final void m250750d(final EgdsStandardLink egdsStandardLink, @NotNull final Function1<? super UiLinkAction, Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(933210667);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egdsStandardLink) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(933210667, i15, -1, "com.eg.shareduicomponents.packages.packageSearch.explanation.PackageSearchResultExplanationLink (PackageSearchResultExplanationLink.kt:30)");
            }
            interfaceC3048aMo12172C.mo12271u(-194129253);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(egdsStandardLink);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(egdsStandardLink, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            final EgdsStandardLink egdsStandardLinkM250751e = m250751e((InterfaceC53449i1) objMo12199O);
            if (egdsStandardLinkM250751e != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "RecommendedPropertiesExplanation");
                interfaceC3048aMo12172C.mo12271u(1849928416);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
                if (objMo12199O2 == companion2.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: wj2.a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C79572d.m250752f((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241497e = C77028m.m241497e(modifierM15206a, true, (Function1) objMo12199O2);
                InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241497e);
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
                Modifier modifierM7350m = C1998d1.m7350m(C2024l.f10204a.mo7508d(companion, companion3.m12802e()), C18518c.f60317a.m48215N4(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null);
                EgdsStandardLink egdsStandardLinkM88451b = EgdsStandardLink.m88451b(egdsStandardLinkM250751e, null, false, hn0.f192393i, null, null, null, 59, null);
                int i16 = C18515R.color.link__default__icon__fill_color;
                interfaceC3048aMo12172C.mo12271u(-2052128249);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(egdsStandardLinkM250751e) | ((i15 & 112) == 32);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O3 == companion2.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: wj2.b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C79572d.m250753g(onClick, egdsStandardLinkM250751e);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C62915c0.m195844f(egdsStandardLinkM88451b, (Function0) objMo12199O3, modifierM7350m, 0.0f, Integer.valueOf(i16), interfaceC3048aMo12172C, 0, 8);
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wj2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C79572d.m250754h(egdsStandardLink, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final EgdsStandardLink m250751e(InterfaceC53449i1<EgdsStandardLink> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: f */
    public static final Unit m250752f(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m250753g(Function1 function1, EgdsStandardLink egdsStandardLink) {
        function1.invoke(egdsStandardLink.getLinkAction().getUiLinkAction());
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m250754h(EgdsStandardLink egdsStandardLink, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m250750d(egdsStandardLink, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
