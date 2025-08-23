package com.expedia.bookings.androidcommon.searchentry;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import dq2.C22978l;
import dq2.ProductSelectorGridList;
import kotlin.AbstractC88164e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.s73;

/* compiled from: SearchEntryLobBlockComposer.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class SearchEntryLobBlockComposer$ProductSelectorWithPictograms$1 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ ProductSelectorGridList $fallbackProductSelectorItems;
    final /* synthetic */ float $horizontalPadding;
    final /* synthetic */ Function1<Object, Unit> $onAction;
    final /* synthetic */ ProductSelectorGridList $productSelectorItems;
    final /* synthetic */ AbstractC88164e $result;
    final /* synthetic */ SearchEntryLobBlockComposer this$0;

    public SearchEntryLobBlockComposer$ProductSelectorWithPictograms$1(float f14, AbstractC88164e abstractC88164e, ProductSelectorGridList productSelectorGridList, ProductSelectorGridList productSelectorGridList2, Function1<Object, Unit> function1, SearchEntryLobBlockComposer searchEntryLobBlockComposer) {
        this.$horizontalPadding = f14;
        this.$result = abstractC88164e;
        this.$productSelectorItems = productSelectorGridList;
        this.$fallbackProductSelectorItems = productSelectorGridList2;
        this.$onAction = function1;
        this.this$0 = searchEntryLobBlockComposer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Function1 function1, SearchEntryLobBlockComposer searchEntryLobBlockComposer, s73 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(searchEntryLobBlockComposer.actionFactory.lobAction(it));
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
        invoke(interfaceC3048a, num.intValue());
        return Unit.f159932a;
    }

    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
        ProductSelectorGridList productSelectorGridList;
        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
            interfaceC3048a.mo12256p();
            return;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1887128088, i14, -1, "com.expedia.bookings.androidcommon.searchentry.SearchEntryLobBlockComposer.ProductSelectorWithPictograms.<anonymous> (SearchEntryLobBlockComposer.kt:238)");
        }
        Modifier modifierM7561E = C2043r1.m7561E(C1998d1.m7350m(Modifier.INSTANCE, this.$horizontalPadding, 0.0f, 2, null), null, false, 3, null);
        if (this.$result instanceof AbstractC88164e.b) {
            productSelectorGridList = new ProductSelectorGridList(null);
        } else {
            productSelectorGridList = this.$productSelectorItems;
            if (productSelectorGridList == null) {
                productSelectorGridList = this.$fallbackProductSelectorItems;
            }
        }
        interfaceC3048a.mo12271u(-1439534952);
        boolean zMo12268t = interfaceC3048a.mo12268t(this.$onAction) | interfaceC3048a.mo12268t(this.this$0);
        final Function1<Object, Unit> function1 = this.$onAction;
        final SearchEntryLobBlockComposer searchEntryLobBlockComposer = this.this$0;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: com.expedia.bookings.androidcommon.searchentry.t
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SearchEntryLobBlockComposer$ProductSelectorWithPictograms$1.invoke$lambda$1$lambda$0(function1, searchEntryLobBlockComposer, (s73) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C22978l.m67316e(modifierM7561E, productSelectorGridList, (Function1) objMo12199O, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
