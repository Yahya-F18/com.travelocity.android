package com.expedia.search.p140ui.blockcomposer;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.action.AppAction;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.search.p141vo.RecentSearchItem;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nq2.C55898c;

/* compiled from: RecentSearchesBlockComposer.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class RecentSearchesBlockComposer$block$2$2 implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ RecentSearchItem $item;
    final /* synthetic */ Function1<Object, Unit> $onAction;

    public RecentSearchesBlockComposer$block$2$2(RecentSearchItem recentSearchItem, Function1<Object, Unit> function1) {
        this.$item = recentSearchItem;
        this.$onAction = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(RecentSearchItem recentSearchItem, Function1 function1) {
        AppAction action = recentSearchItem.getAction();
        if (action != null) {
            function1.invoke(action);
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
        invoke(interfaceC2082c, interfaceC3048a, num.intValue());
        return Unit.f159932a;
    }

    public final void invoke(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
            interfaceC3048a.mo12256p();
            return;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1097355001, i14, -1, "com.expedia.search.ui.blockcomposer.RecentSearchesBlockComposer.block.<anonymous>.<anonymous> (RecentSearchesBlockComposer.kt:73)");
        }
        String primary = this.$item.getPrimary();
        List<String> secondaries = this.$item.getSecondaries();
        DrawableResource.ResIdHolder icon = this.$item.getIcon();
        int id4 = icon != null ? icon.getId() : C18515R.drawable.icon__lob_hotels;
        interfaceC3048a.mo12271u(1002972511);
        boolean zMo12268t = interfaceC3048a.mo12268t(this.$item) | interfaceC3048a.mo12268t(this.$onAction);
        final RecentSearchItem recentSearchItem = this.$item;
        final Function1<Object, Unit> function1 = this.$onAction;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: com.expedia.search.ui.blockcomposer.q
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RecentSearchesBlockComposer$block$2$2.invoke$lambda$1$lambda$0(recentSearchItem, function1);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C55898c.m174431b(primary, secondaries, id4, (Function0) objMo12199O, C1998d1.m7352o(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null), interfaceC3048a, 0, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
