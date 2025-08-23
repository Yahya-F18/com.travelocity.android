package com.expedia.productdetails.presentation.components;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.productdetails.presentation.ProductDetailsAction;
import com.expediagroup.egds.tokens.C18518c;
import gh2.C30108w3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import md0.PropertySearchCriteriaInput;

/* compiled from: GuestChoiceV2Component.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class GuestChoiceV2Component$ComponentView$reviewDialogLauncher$1$1 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ ContextInput $contextInput;
    final /* synthetic */ Function1<ProductDetailsAction, Unit> $onAction;
    final /* synthetic */ String $propertyId;
    final /* synthetic */ PropertySearchCriteriaInput $searchCriteria;

    /* JADX WARN: Multi-variable type inference failed */
    public GuestChoiceV2Component$ComponentView$reviewDialogLauncher$1$1(PropertySearchCriteriaInput propertySearchCriteriaInput, ContextInput contextInput, String str, Function1<? super ProductDetailsAction, Unit> function1) {
        this.$searchCriteria = propertySearchCriteriaInput;
        this.$contextInput = contextInput;
        this.$propertyId = str;
        this.$onAction = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(new ProductDetailsAction.NavigateToLink(it));
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
        invoke(interfaceC3048a, num.intValue());
        return Unit.f159932a;
    }

    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
            interfaceC3048a.mo12256p();
            return;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-904989884, i14, -1, "com.expedia.productdetails.presentation.components.GuestChoiceV2Component.ComponentView.<anonymous>.<anonymous> (GuestChoiceV2Component.kt:68)");
        }
        PropertySearchCriteriaInput propertySearchCriteriaInput = this.$searchCriteria;
        if (propertySearchCriteriaInput != null) {
            ContextInput contextInput = this.$contextInput;
            String str = this.$propertyId;
            final Function1<ProductDetailsAction, Unit> function1 = this.$onAction;
            Modifier modifierM7350m = C1998d1.m7350m(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null);
            interfaceC3048a.mo12271u(-91361830);
            boolean zMo12268t = interfaceC3048a.mo12268t(function1);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.productdetails.presentation.components.y
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return GuestChoiceV2Component$ComponentView$reviewDialogLauncher$1$1.invoke$lambda$2$lambda$1$lambda$0(function1, (String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C30108w3.m89780g0(contextInput, str, propertySearchCriteriaInput, modifierM7350m, (Function1) objMo12199O, null, null, null, interfaceC3048a, 0, 224);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
