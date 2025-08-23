package av1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import ke.UiLinkAction;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.pa0;
import org.jetbrains.annotations.NotNull;
import p699wb.CreditCardComparisonTableSectionQuery;
import re.CreditCardApplicationBenefitCardContainer;
import re.CreditCardDetailedComparison;
import vu1.C78368c1;
import vu1.C78388m0;
import vu1.EnumC78363b;

/* compiled from: ComparisonTableSection.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aE\u0010\t\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\u0007H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lwb/x$c;", "data", "Lkotlin/Function2;", "Lke/s3;", "Lmd0/pa0;", "", "onApplyClick", "Lkotlin/Function1;", "onLinkClick", "b", "(Lwb/x$c;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: av1.i */
/* loaded from: classes18.dex */
public final class C5451i {
    /* renamed from: b */
    public static final void m25188b(@NotNull final CreditCardComparisonTableSectionQuery.CreditCardComparisonTableSection data, @NotNull final Function2<? super UiLinkAction, ? super pa0, Unit> onApplyClick, @NotNull Function1<? super UiLinkAction, Unit> onLinkClick, InterfaceC3048a interfaceC3048a, final int i14) {
        final Function1<? super UiLinkAction, Unit> function1;
        Function1<? super UiLinkAction, Unit> function12;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onApplyClick, "onApplyClick");
        Intrinsics.checkNotNullParameter(onLinkClick, "onLinkClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1023269636);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onApplyClick) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onLinkClick) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function1 = onLinkClick;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1023269636, i15, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.table.ComparisonTableSection (ComparisonTableSection.kt:24)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "pillarPageComparisonTableSection");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C78368c1.m246132e(C1998d1.m7350m(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 2, null), data.getTitle().getCreditCardSpannableText(), interfaceC3048aMo12172C, 0, 0);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(1468766026);
            for (CreditCardComparisonTableSectionQuery.Content content : data.m249358a()) {
                CreditCardApplicationBenefitCardContainer creditCardApplicationBenefitCardContainer = content.getCreditCardApplicationBenefitCardContainer();
                interfaceC3048aMo12172C.mo12271u(1468768403);
                if (creditCardApplicationBenefitCardContainer == null) {
                    function12 = onLinkClick;
                } else {
                    int i17 = i15 << 6;
                    Function1<? super UiLinkAction, Unit> function13 = onLinkClick;
                    InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                    C78388m0.m246219k(null, creditCardApplicationBenefitCardContainer, EnumC78363b.f320991e, onApplyClick, function13, interfaceC3048a2, (i17 & 7168) | 384 | (i17 & 57344), 1);
                    function12 = function13;
                    interfaceC3048aMo12172C = interfaceC3048a2;
                }
                interfaceC3048aMo12172C.mo12262r();
                CreditCardDetailedComparison creditCardDetailedComparison = content.getCreditCardDetailedComparison();
                interfaceC3048aMo12172C.mo12271u(1468778819);
                if (creditCardDetailedComparison != null) {
                    C5447e.m25173e(null, creditCardDetailedComparison, function12, interfaceC3048aMo12172C, i15 & 896, 1);
                }
                interfaceC3048aMo12172C.mo12262r();
                onLinkClick = function12;
            }
            function1 = onLinkClick;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: av1.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5451i.m25189c(data, onApplyClick, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m25189c(CreditCardComparisonTableSectionQuery.CreditCardComparisonTableSection creditCardComparisonTableSection, Function2 function2, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m25188b(creditCardComparisonTableSection, function2, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
