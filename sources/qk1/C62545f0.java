package qk1;

import ak1.C1245a;
import ak1.InterfaceC1248d;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import fk1.C27426x;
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
import p378kc.AffiliateButton;
import p378kc.AffiliatesButtonAction;
import p378kc.AffiliatesToast;
import sb3.EnumC68193r;

/* compiled from: AffiliatesToastView.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0007H\u0003¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lkc/zs;", "affiliatesToast", "Lkotlin/Function0;", "", "onDimiss", "e", "(Lkc/zs;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lkotlin/Function1;", "Lkc/f$a;", "i", "(Landroidx/compose/runtime/a;I)Lkotlin/jvm/functions/Function1;", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qk1.f0 */
/* loaded from: classes18.dex */
public final class C62545f0 {
    /* renamed from: e */
    public static final void m194731e(@NotNull final AffiliatesToast affiliatesToast, @NotNull final Function0<Unit> onDimiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final AffiliatesToast affiliatesToast2;
        Intrinsics.checkNotNullParameter(affiliatesToast, "affiliatesToast");
        Intrinsics.checkNotNullParameter(onDimiss, "onDimiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1999556716);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(affiliatesToast) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDimiss) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            affiliatesToast2 = affiliatesToast;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1999556716, i15, -1, "com.eg.shareduicomponents.affiliate.managecollection.ui.detail.AffiliatesToastView (AffiliatesToastView.kt:13)");
            }
            final Function1<AffiliateButton.Action, Unit> function1M194735i = m194735i(interfaceC3048aMo12172C, 0);
            EnumC68193r enumC68193r = EnumC68193r.f272843e;
            interfaceC3048aMo12172C.mo12271u(-311562875);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(affiliatesToast) | interfaceC3048aMo12172C.mo12268t(function1M194735i);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: qk1.b0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C62545f0.m194732f(affiliatesToast, function1M194735i);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-311558285);
            boolean z14 = (i15 & 112) == 32;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: qk1.c0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C62545f0.m194733g(onDimiss);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            affiliatesToast2 = affiliatesToast;
            C27426x.m81660c(affiliatesToast2, enumC68193r, null, function0, (Function0) objMo12199O2, interfaceC3048aMo12172C, (i15 & 14) | 48, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qk1.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C62545f0.m194734h(affiliatesToast2, onDimiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m194732f(AffiliatesToast affiliatesToast, Function1 function1) {
        AffiliateButton affiliateButton;
        AffiliateButton.Action action;
        AffiliatesToast.Button button = affiliatesToast.getButton();
        if (button != null && (affiliateButton = button.getAffiliateButton()) != null && (action = affiliateButton.getAction()) != null) {
            function1.invoke(action);
        }
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m194733g(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m194734h(AffiliatesToast affiliatesToast, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m194731e(affiliatesToast, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Function1<AffiliateButton.Action, Unit> m194735i(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1340099250);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1340099250, i14, -1, "com.eg.shareduicomponents.affiliate.managecollection.ui.detail.actionHandler (AffiliatesToastView.kt:29)");
        }
        final InterfaceC1248d<String> interfaceC1248dM3799a = C1245a.m3799a(interfaceC3048a, 0);
        interfaceC3048a.mo12271u(719074378);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC1248dM3799a);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: qk1.e0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C62545f0.m194736j(interfaceC1248dM3799a, (AffiliateButton.Action) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        Function1<AffiliateButton.Action, Unit> function1 = (Function1) objMo12199O;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return function1;
    }

    /* renamed from: j */
    public static final Unit m194736j(InterfaceC1248d<String> interfaceC1248d, AffiliateButton.Action action) {
        AffiliatesButtonAction affiliatesButtonAction = action.getAffiliatesButtonAction();
        if (affiliatesButtonAction.getAffiliatesNavigateAction() != null) {
            interfaceC1248d.mo3800a(affiliatesButtonAction.getAffiliatesNavigateAction().getDestination());
        }
        return Unit.f159932a;
    }
}
