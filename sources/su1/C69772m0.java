package su1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ca3.C7810a;
import db3.C21575f;
import db3.C21578i;
import ge.EgdsStandardBadge;
import iq1.C35325f;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81400d;
import s72.C68039o;
import su1.C69772m0;
import vb3.AbstractC77610d;
import vb3.EnumC77608b;
import vb3.EnumC77615i;
import wc3.AbstractC79166b;

/* compiled from: CreditCardLimitedTimeOfferBadge.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a-\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lge/r7;", "data", "Lvb3/b;", "defaultSize", "", "b", "(Landroidx/compose/ui/Modifier;Lge/r7;Lvb3/b;Landroidx/compose/runtime/a;II)V", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: su1.m0 */
/* loaded from: classes18.dex */
public final class C69772m0 {

    /* compiled from: CreditCardLimitedTimeOfferBadge.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: su1.m0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f279515d;

        /* renamed from: e */
        public final /* synthetic */ EgdsStandardBadge f279516e;

        /* renamed from: f */
        public final /* synthetic */ EnumC77608b f279517f;

        public a(Modifier modifier, EgdsStandardBadge egdsStandardBadge, EnumC77608b enumC77608b) {
            this.f279515d = modifier;
            this.f279516e = egdsStandardBadge;
            this.f279517f = enumC77608b;
        }

        /* renamed from: h */
        public static final Unit m217856h(EgdsStandardBadge egdsStandardBadge, InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241666u0(clearAndSetSemantics, "ltoBadge");
            String text = egdsStandardBadge.getText();
            C77035t.m241670w0(clearAndSetSemantics, new C81400d(text == null ? "" : text, null, null, 6, null));
            String accessibility = egdsStandardBadge.getAccessibility();
            if (accessibility == null || StringsKt.m130339n0(accessibility)) {
                C77035t.m241675z(clearAndSetSemantics);
            } else {
                String accessibility2 = egdsStandardBadge.getAccessibility();
                C77035t.m241632d0(clearAndSetSemantics, accessibility2 != null ? accessibility2 : "");
                C77035t.m241640h0(clearAndSetSemantics, true);
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m217857g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1368697973, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.common.CreditCardLimitedTimeOfferBadge.<anonymous>.<anonymous> (CreditCardLimitedTimeOfferBadge.kt:32)");
            }
            Modifier modifier = this.f279515d;
            interfaceC3048a.mo12271u(-2092482577);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f279516e);
            final EgdsStandardBadge egdsStandardBadge = this.f279516e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: su1.l0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C69772m0.a.m217856h(egdsStandardBadge, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C7810a.m32195a(new AbstractC77610d.Standard(EnumC77615i.f316544e, C68039o.m213521a(this.f279516e.getSize(), this.f279517f)), C77028m.m241495c(modifier, (Function1) objMo12199O), this.f279516e.getText(), C35325f.m105610h(this.f279516e, interfaceC3048a, 0), null, interfaceC3048a, AbstractC77610d.Standard.f316509e | (AbstractC79166b.f326105c << 9), 16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m217857g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: b */
    public static final void m217853b(Modifier modifier, final EgdsStandardBadge egdsStandardBadge, EnumC77608b enumC77608b, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-397455727);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(egdsStandardBadge) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(enumC77608b) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i18 != 0) {
                enumC77608b = EnumC77608b.f316456j;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-397455727, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.common.CreditCardLimitedTimeOfferBadge (CreditCardLimitedTimeOfferBadge.kt:29)");
            }
            if (egdsStandardBadge != null) {
                C21575f.m63405d(C21578i.m63413a(interfaceC3048aMo12172C, 0), C76975c.m241308e(1368697973, true, new a(modifier, egdsStandardBadge, enumC77608b), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        final EnumC77608b enumC77608b2 = enumC77608b;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: su1.k0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69772m0.m217854c(modifier2, egdsStandardBadge, enumC77608b2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m217854c(Modifier modifier, EgdsStandardBadge egdsStandardBadge, EnumC77608b enumC77608b, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m217853b(modifier, egdsStandardBadge, enumC77608b, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
