package bv1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import at1.C5389b;
import ct1.OneKeyCreditCardPresented;
import ct1.OneKeyCreditCardSelected;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.l60;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p699wb.CreditCardAccountPlacementQuery;
import zs1.EnumC88500b;

/* compiled from: AccountPlacement.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001aQ\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011²\u0006\u000e\u0010\u0010\u001a\u0004\u0018\u00010\u00028\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "uniqueKeyName", "Lzs1/b;", "trackingPageName", "Lwb/o$d;", "data", "Lmd0/l60;", "variant", "Lkotlin/Function1;", "Lke/s3;", "", "onClick", "g", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lzs1/b;Lwb/o$d;Lmd0/l60;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "linkActionAccessibility", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bv1.p */
/* loaded from: classes18.dex */
public final class C7050p {

    /* compiled from: AccountPlacement.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bv1.p$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ l60 f36855d;

        /* renamed from: e */
        public final /* synthetic */ CreditCardAccountPlacementQuery.CreditCardAccountPlacement f36856e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f36857f;

        public a(l60 l60Var, CreditCardAccountPlacementQuery.CreditCardAccountPlacement creditCardAccountPlacement, Function0<Unit> function0) {
            this.f36855d = l60Var;
            this.f36856e = creditCardAccountPlacement;
            this.f36857f = function0;
        }

        /* renamed from: a */
        public final void m30097a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1394976490, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.placement.account.AccountPlacement.<anonymous> (AccountPlacement.kt:86)");
            }
            C7043i.m30063i(null, this.f36855d, this.f36856e, this.f36857f, interfaceC3048a, 0, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m30097a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0184  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m30089g(androidx.compose.p019ui.Modifier r28, java.lang.String r29, final zs1.EnumC88500b r30, @org.jetbrains.annotations.NotNull final p699wb.CreditCardAccountPlacementQuery.CreditCardAccountPlacement r31, @org.jetbrains.annotations.NotNull final md0.l60 r32, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ke.UiLinkAction, kotlin.Unit> r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 588
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bv1.C7050p.m30089g(androidx.compose.ui.Modifier, java.lang.String, zs1.b, wb.o$d, md0.l60, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final String m30090h(InterfaceC53426d3<String> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: i */
    public static final Modifier m30091i(final InterfaceC53426d3 interfaceC53426d3, final Function0 function0, Modifier conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return C77028m.m241495c(conditional, new Function1() { // from class: bv1.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C7050p.m30092j(interfaceC53426d3, function0, (InterfaceC77038w) obj);
            }
        });
    }

    /* renamed from: j */
    public static final Unit m30092j(InterfaceC53426d3 interfaceC53426d3, final Function0 function0, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        String strM30090h = m30090h(interfaceC53426d3);
        if (strM30090h != null) {
            C77035t.m241666u0(clearAndSetSemantics, "accountPlacement");
            C77035t.m241632d0(clearAndSetSemantics, strM30090h);
            C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241445a());
            C77035t.m241593B(clearAndSetSemantics, null, new Function0() { // from class: bv1.o
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(C7050p.m30093k(function0));
                }
            }, 1, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final boolean m30093k(Function0 function0) {
        function0.invoke();
        return true;
    }

    /* renamed from: l */
    public static final Unit m30094l(Modifier modifier, String str, EnumC88500b enumC88500b, CreditCardAccountPlacementQuery.CreditCardAccountPlacement creditCardAccountPlacement, l60 l60Var, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m30089g(modifier, str, enumC88500b, creditCardAccountPlacement, l60Var, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m30095m(EnumC88500b enumC88500b, Function1 function1, CreditCardAccountPlacementQuery.CreditCardAccountPlacement creditCardAccountPlacement, C5389b c5389b) {
        if (enumC88500b != null) {
            c5389b.m25083a(new OneKeyCreditCardSelected(enumC88500b.getValue()));
        }
        function1.invoke(creditCardAccountPlacement.getCtaAction().getUiLinkAction());
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m30096n(EnumC88500b enumC88500b, C5389b c5389b) {
        if (enumC88500b != null) {
            c5389b.m25083a(new OneKeyCreditCardPresented(enumC88500b.getValue()));
        }
        return Unit.f159932a;
    }
}
