package cv1;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import at1.C5389b;
import com.expediagroup.egds.components.core.composables.C18436j;
import ct1.C20630c;
import ct1.OneKeyCreditCardPresented;
import ct1.OneKeyCreditCardSelected;
import ke.UiLinkAction;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p699wb.CreditCardAwarenessPlacementQuery;
import rz2.C66903q;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import sb3.EnumC68180e;
import tz2.InterfaceC74591w;
import vq1.C78233p;
import zs1.EnumC88500b;

/* compiled from: AwarenessPlacement.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a7\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lwb/t$d;", "data", "Lkotlin/Function1;", "Lke/s3;", "", "onClick", "e", "(Landroidx/compose/ui/Modifier;Lwb/t$d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cv1.o */
/* loaded from: classes18.dex */
public final class C20717o {

    /* compiled from: AwarenessPlacement.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cv1.o$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CreditCardAwarenessPlacementQuery.CreditCardAwarenessPlacement f71442d;

        public a(CreditCardAwarenessPlacementQuery.CreditCardAwarenessPlacement creditCardAwarenessPlacement) {
            this.f71442d = creditCardAwarenessPlacement;
        }

        /* renamed from: a */
        public final void m60693a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-362334381, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.placement.awareness.AwarenessPlacement.<anonymous> (AwarenessPlacement.kt:69)");
            }
            C20712j.m60665j(this.f71442d, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m60693a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: e */
    public static final void m60688e(Modifier modifier, @NotNull final CreditCardAwarenessPlacementQuery.CreditCardAwarenessPlacement data, @NotNull final Function1<? super UiLinkAction, Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-592430940);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-592430940, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.placement.awareness.AwarenessPlacement (AwarenessPlacement.kt:32)");
            }
            final C5389b c5389b = new C5389b(((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking(), new C20630c());
            interfaceC3048aMo12172C.mo12271u(2047231559);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c5389b) | ((i16 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(data);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: cv1.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C20717o.m60689f(c5389b, onClick, data);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7573h = C2043r1.m7573h(modifier3, 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(2047244778);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(c5389b);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: cv1.l
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C20717o.m60690g(c5389b);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245735z = C78233p.m245735z(modifierM7573h, "awareness_placement", null, false, true, false, null, (Function0) objMo12199O2, 54, null);
            interfaceC3048aMo12172C.mo12271u(2047252197);
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(data);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: cv1.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C20717o.m60691h(data, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, EnumC68180e.f272738d, C76975c.m241308e(-362334381, true, new a(data), interfaceC3048aMo12172C, 54)), EnumC68177b.f272713e, null, null, EnumC68178c.f272728e, false, false, 108, null), C77028m.m241498f(modifierM245735z, false, (Function1) objMo12199O3, 1, null), function0, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cv1.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C20717o.m60692i(modifier3, data, onClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m60689f(C5389b c5389b, Function1 function1, CreditCardAwarenessPlacementQuery.CreditCardAwarenessPlacement creditCardAwarenessPlacement) {
        c5389b.m25083a(new OneKeyCreditCardSelected(EnumC88500b.f366365i.getValue()));
        CreditCardAwarenessPlacementQuery.CtaAction ctaAction = creditCardAwarenessPlacement.getCtaAction();
        function1.invoke(ctaAction != null ? ctaAction.getUiLinkAction() : null);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m60690g(C5389b c5389b) {
        c5389b.m25083a(new OneKeyCreditCardPresented(EnumC88500b.f366365i.getValue()));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m60691h(CreditCardAwarenessPlacementQuery.CreditCardAwarenessPlacement creditCardAwarenessPlacement, InterfaceC77038w semantics) {
        UiLinkAction uiLinkAction;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241666u0(semantics, "awarenessPlacement");
        CreditCardAwarenessPlacementQuery.CtaAction ctaAction = creditCardAwarenessPlacement.getCtaAction();
        String accessibility = (ctaAction == null || (uiLinkAction = ctaAction.getUiLinkAction()) == null) ? null : uiLinkAction.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(semantics, accessibility);
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m60692i(Modifier modifier, CreditCardAwarenessPlacementQuery.CreditCardAwarenessPlacement creditCardAwarenessPlacement, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m60688e(modifier, creditCardAwarenessPlacement, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
