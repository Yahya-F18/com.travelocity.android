package com.expedia.search.p140ui.blockcomposer;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.material.C2711a4;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.search.p141vo.RecentSearchSubsection;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21574e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;

/* compiled from: RecentSearchesBlockComposer.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class RecentSearchesBlockComposer$block$2$1 implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ int $index;
    final /* synthetic */ RecentSearchSubsection $subsection;

    public RecentSearchesBlockComposer$block$2$1(int i14, RecentSearchSubsection recentSearchSubsection) {
        this.$index = i14;
        this.$subsection = recentSearchSubsection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(RecentSearchSubsection recentSearchSubsection, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, recentSearchSubsection.getAccessibility());
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
        invoke(interfaceC2082c, interfaceC3048a, num.intValue());
        return Unit.f159932a;
    }

    public final void invoke(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
        float fM48144E5;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
            interfaceC3048a.mo12256p();
            return;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1969876768, i14, -1, "com.expedia.search.ui.blockcomposer.RecentSearchesBlockComposer.block.<anonymous>.<anonymous> (RecentSearchesBlockComposer.kt:47)");
        }
        if (this.$index == 0) {
            interfaceC3048a.mo12271u(1002921478);
            fM48144E5 = C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b);
        } else {
            interfaceC3048a.mo12271u(1002922310);
            fM48144E5 = C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b);
        }
        interfaceC3048a.mo12262r();
        float f14 = fM48144E5;
        String heading = this.$subsection.getHeading();
        interfaceC3048a.mo12271u(1002928913);
        Modifier modifierM241498f = Modifier.INSTANCE;
        final RecentSearchSubsection recentSearchSubsection = this.$subsection;
        interfaceC3048a.mo12271u(1002930301);
        String accessibility = recentSearchSubsection.getAccessibility();
        if (accessibility != null && !StringsKt.m130339n0(accessibility)) {
            interfaceC3048a.mo12271u(-1456870679);
            boolean zMo12268t = interfaceC3048a.mo12268t(recentSearchSubsection);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.search.ui.blockcomposer.p
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RecentSearchesBlockComposer$block$2$1.invoke$lambda$2$lambda$1$lambda$0(recentSearchSubsection, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            modifierM241498f = C77028m.m241498f(modifierM241498f, false, (Function1) objMo12199O, 1, null);
        }
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12262r();
        Modifier modifierM7573h = C2043r1.m7573h(modifierM241498f, 0.0f, 1, null);
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        C2711a4.m10603b(heading, C1998d1.m7352o(modifierM7573h, c18518c.m48128C5(interfaceC3048a, i15), f14, c18518c.m48128C5(interfaceC3048a, i15), 0.0f, 8, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C21574e.f74567a.m63401c(interfaceC3048a, C21574e.f74568b).getH5(), interfaceC3048a, 0, 0, 65532);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
