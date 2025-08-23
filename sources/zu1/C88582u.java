package zu1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21575f;
import ke.UiLinkAction;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p699wb.CreditCardOneKeyCashSectionQuery;
import rz2.C66903q;
import s72.C68042r;
import su1.C69811z0;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vu1.C78412y0;
import zu1.C88582u;

/* compiled from: OneKeyCashSection.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a-\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lwb/c0$d;", "data", "Lkotlin/Function1;", "Lke/s3;", "", "onLinkClick", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lwb/c0$d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zu1.u */
/* loaded from: classes18.dex */
public final class C88582u {

    /* compiled from: OneKeyCashSection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zu1.u$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CreditCardOneKeyCashSectionQuery.CreditCardOneKeyCashSection f366547d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f366548e;

        /* renamed from: f */
        public final /* synthetic */ Function1<UiLinkAction, Unit> f366549f;

        /* compiled from: OneKeyCashSection.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: zu1.u$a$a, reason: collision with other inner class name */
        public static final class C90389a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ CreditCardOneKeyCashSectionQuery.CreditCardOneKeyCashSection f366550d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC74590v f366551e;

            /* renamed from: f */
            public final /* synthetic */ Function1<UiLinkAction, Unit> f366552f;

            /* JADX WARN: Multi-variable type inference failed */
            public C90389a(CreditCardOneKeyCashSectionQuery.CreditCardOneKeyCashSection creditCardOneKeyCashSection, InterfaceC74590v interfaceC74590v, Function1<? super UiLinkAction, Unit> function1) {
                this.f366550d = creditCardOneKeyCashSection;
                this.f366551e = interfaceC74590v;
                this.f366552f = function1;
            }

            /* renamed from: h */
            public static final Unit m278493h(InterfaceC74590v interfaceC74590v, Function1 function1, UiLinkAction it) {
                Intrinsics.checkNotNullParameter(it, "it");
                C68042r.m213549l(interfaceC74590v, it.getAnalytics().getClientSideAnalytics());
                function1.invoke(it);
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m278494g(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1991008867, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.onekeycash.OneKeyCashSection.<anonymous>.<anonymous> (OneKeyCashSection.kt:32)");
                }
                CreditCardOneKeyCashSectionQuery.CreditCardOneKeyCashSection creditCardOneKeyCashSection = this.f366550d;
                interfaceC3048a.mo12271u(1453576335);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f366551e) | interfaceC3048a.mo12268t(this.f366552f);
                final InterfaceC74590v interfaceC74590v = this.f366551e;
                final Function1<UiLinkAction, Unit> function1 = this.f366552f;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: zu1.t
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C88582u.a.C90389a.m278493h(interfaceC74590v, function1, (UiLinkAction) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C88570i.m278465d(null, creditCardOneKeyCashSection, (Function1) objMo12199O, interfaceC3048a, 0, 1);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m278494g(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(CreditCardOneKeyCashSectionQuery.CreditCardOneKeyCashSection creditCardOneKeyCashSection, InterfaceC74590v interfaceC74590v, Function1<? super UiLinkAction, Unit> function1) {
            this.f366547d = creditCardOneKeyCashSection;
            this.f366548e = interfaceC74590v;
            this.f366549f = function1;
        }

        /* renamed from: a */
        public final void m278491a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(342588311, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.onekeycash.OneKeyCashSection.<anonymous> (OneKeyCashSection.kt:31)");
            }
            C21575f.m63405d(C69811z0.m217926a(interfaceC3048a, 0), C76975c.m241308e(1991008867, true, new C90389a(this.f366547d, this.f366548e, this.f366549f), interfaceC3048a, 54), interfaceC3048a, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m278491a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: c */
    public static final void m278488c(@NotNull final CreditCardOneKeyCashSectionQuery.CreditCardOneKeyCashSection data, final Function1<? super UiLinkAction, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1717748679);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(-1563392745);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: zu1.r
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C88582u.m278489d((UiLinkAction) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1717748679, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.onekeycash.OneKeyCashSection (OneKeyCashSection.kt:20)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Modifier modifierM7561E = C2043r1.m7561E(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null);
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            C78412y0.m246274b(C1998d1.m7349l(modifierM7561E, c18518c.m48120B5(interfaceC3048aMo12172C, i18), c18518c.m48144E5(interfaceC3048aMo12172C, i18)), C76975c.m241308e(342588311, true, new a(data, tracking, function1), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zu1.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88582u.m278490e(data, function1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m278489d(UiLinkAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m278490e(CreditCardOneKeyCashSectionQuery.CreditCardOneKeyCashSection creditCardOneKeyCashSection, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m278488c(creditCardOneKeyCashSection, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
