package com.expedia.cars.search;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.components.RewardPointKt;
import com.expedia.cars.data.details.CarPhrase;
import com.expedia.cars.data.details.DataExtensionsKt;
import com.expedia.cars.search.CarSearchResultsEvent;
import com.expediagroup.egds.tokens.C18518c;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p579rl.C65668f;
import tl.CarAction;

/* compiled from: SearchResultsScreen.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class SearchResultsScreenKt$scrollableContent$3$1 implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ Function1<CarSearchResultsEvent, Unit> $action;
    final /* synthetic */ List<C65668f.LoyaltyInfo> $it;

    /* JADX WARN: Multi-variable type inference failed */
    public SearchResultsScreenKt$scrollableContent$3$1(List<C65668f.LoyaltyInfo> list, Function1<? super CarSearchResultsEvent, Unit> function1) {
        this.$it = list;
        this.$action = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Function1 function1, CarAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        function1.invoke(new CarSearchResultsEvent.HandleAction(action, null, 2, null));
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
            C3049b.m12472S(977649737, i14, -1, "com.expedia.cars.search.scrollableContent.<anonymous>.<anonymous> (SearchResultsScreen.kt:400)");
        }
        List<CarPhrase> carPhrase = DataExtensionsKt.toCarPhrase(this.$it);
        interfaceC3048a.mo12271u(1889332722);
        boolean zMo12268t = interfaceC3048a.mo12268t(this.$action);
        final Function1<CarSearchResultsEvent, Unit> function1 = this.$action;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: com.expedia.cars.search.t0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SearchResultsScreenKt$scrollableContent$3$1.invoke$lambda$1$lambda$0(function1, (CarAction) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        RewardPointKt.RewardPoint(carPhrase, (Function1) objMo12199O, interfaceC3048a, 0);
        C2049t1.m7612a(C2043r1.m7587v(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
