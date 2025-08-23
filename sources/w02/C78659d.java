package w02;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18409b0;
import f02.C26232c;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p189du.TermsAndConditionsDialog;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;

/* compiled from: DiscoveryTermsAndConditionsDialog.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t²\u0006\u000e\u0010\b\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ldu/b;", "termsAndConditionsDialog", "", "d", "(Landroidx/compose/ui/Modifier;Ldu/b;Landroidx/compose/runtime/a;II)V", "", "showDialog", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: w02.d */
/* loaded from: classes19.dex */
public final class C78659d {
    /* renamed from: d */
    public static final void m247007d(Modifier modifier, @NotNull final TermsAndConditionsDialog termsAndConditionsDialog, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(termsAndConditionsDialog, "termsAndConditionsDialog");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1819180951);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(termsAndConditionsDialog) ? 32 : 16;
        }
        int i18 = i16;
        if ((i18 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1819180951, i18, -1, "com.eg.shareduicomponents.discovery.termsandconditions.DiscoveryTermsAndConditions (DiscoveryTermsAndConditionsDialog.kt:24)");
            }
            interfaceC3048aMo12172C.mo12271u(1753626962);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            AbstractC72106j.c cVar = new AbstractC72106j.c(termsAndConditionsDialog.getOnTermsAndConditions().getLinkText(), EnumC72105i.f289076g, false, false, 0.0f, 0, termsAndConditionsDialog.getOnTermsAndConditions().getLinkText(), 60, null);
            interfaceC3048aMo12172C.mo12271u(1753638169);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: w02.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C78659d.m247010g(interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            modifier3 = modifier4;
            C18409b0.m45711a(cVar, modifier3, (Function0) objMo12199O2, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k | 384 | ((i18 << 3) & 112), 8);
            if (m247008e(interfaceC53449i1)) {
                interfaceC3048aMo12172C.mo12271u(1753644066);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: w02.b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C78659d.m247011h(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C26232c.m77812c(termsAndConditionsDialog, (Function0) objMo12199O3, interfaceC3048aMo12172C, ((i18 >> 3) & 14) | 48);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: w02.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78659d.m247012i(modifier3, termsAndConditionsDialog, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final boolean m247008e(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: f */
    public static final void m247009f(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: g */
    public static final Unit m247010g(InterfaceC53449i1 interfaceC53449i1) {
        m247009f(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m247011h(InterfaceC53449i1 interfaceC53449i1) {
        m247009f(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m247012i(Modifier modifier, TermsAndConditionsDialog termsAndConditionsDialog, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m247007d(modifier, termsAndConditionsDialog, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
