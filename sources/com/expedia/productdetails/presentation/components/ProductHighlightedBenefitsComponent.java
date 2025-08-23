package com.expedia.productdetails.presentation.components;

import ah1.ChoreographyConfig;
import ah2.C0928j3;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.productdetails.data.UniversalDetailsInputState;
import com.expedia.productdetails.data.UniversalDetailsInputStateKt;
import com.expedia.productdetails.data.UniversalDetailsState;
import com.expedia.productdetails.presentation.DevicePaddingModifiersKt;
import com.expedia.productdetails.presentation.ProductDetailsAction;
import com.expedia.productdetails.presentation.ProductDetailsIdentifiers;
import com.expedia.productdetails.presentation.components.GuestChoiceV2Component;
import com.expedia.productdetails.template.ProductDetailsComponent;
import com.expedia.productdetails.template.ProductDetailsComponentId;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p723x0.C81225c;
import rz2.C66903q;
import vj0.InterfaceC77835d;
import xv3.AbstractC84089k2;
import xv3.C84060e1;

/* compiled from: ProductHighlightedBenefitsComponent.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JO\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fH\u0017¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e²\u0006\u000e\u0010\u001d\u001a\u00020\u001a8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/expedia/productdetails/presentation/components/ProductHighlightedBenefitsComponent;", "Lcom/expedia/productdetails/template/ProductDetailsComponent;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Lcom/expedia/productdetails/data/UniversalDetailsState;", "detailsState", "Lcom/expedia/productdetails/data/UniversalDetailsInputState;", "detailsParamState", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "Lcom/expedia/productdetails/presentation/ProductDetailsAction;", "", "onAction", "ComponentView", "(Landroidx/compose/ui/Modifier;Ln0/d3;Ln0/d3;Lah1/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/productdetails/template/ProductDetailsComponentId;", "getIdentifier", "()Lcom/expedia/productdetails/template/ProductDetailsComponentId;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "", "isEnabled", "()Z", "shouldHide", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ProductHighlightedBenefitsComponent extends ProductDetailsComponent {
    public static final int $stable = 8;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public ProductHighlightedBenefitsComponent(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.tnLEvaluator = tnLEvaluator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC53449i1 ComponentView$lambda$1$lambda$0(ChoreographyConfig choreographyConfig, boolean z14) {
        if (choreographyConfig.getEnableChoreography()) {
            z14 = false;
        }
        return C53513x2.m167685f(Boolean.valueOf(z14), null, 2, null);
    }

    private static final boolean ComponentView$lambda$2(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    private static final void ComponentView$lambda$3(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComponentView$lambda$5$lambda$4(ChoreographyConfig choreographyConfig, InterfaceC53449i1 interfaceC53449i1, GuestChoiceV2Component.GuestChoiceV2Signal it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ComponentView$lambda$3(interfaceC53449i1, choreographyConfig.getEnableChoreography());
        return Unit.f159932a;
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    public void ComponentView(@NotNull Modifier modifier, @NotNull InterfaceC53426d3<UniversalDetailsState> detailsState, @NotNull InterfaceC53426d3<UniversalDetailsInputState> detailsParamState, @NotNull final ChoreographyConfig choreographyConfig, @NotNull Function1<? super ProductDetailsAction, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(detailsState, "detailsState");
        Intrinsics.checkNotNullParameter(detailsParamState, "detailsParamState");
        Intrinsics.checkNotNullParameter(choreographyConfig, "choreographyConfig");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(-951277313);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-951277313, i14, -1, "com.expedia.productdetails.presentation.components.ProductHighlightedBenefitsComponent.ComponentView (ProductHighlightedBenefitsComponent.kt:45)");
        }
        final boolean zIsVariant$default = TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.PDP_GUEST_CHOICE_V2, false, 2, null);
        Object[] objArr = new Object[0];
        interfaceC3048a.mo12271u(202252585);
        int i15 = (i14 & 7168) ^ 3072;
        boolean zMo12274v = ((i15 > 2048 && interfaceC3048a.mo12203Q(choreographyConfig)) || (i14 & 3072) == 2048) | interfaceC3048a.mo12274v(zIsVariant$default);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12274v || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: com.expedia.productdetails.presentation.components.g1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ProductHighlightedBenefitsComponent.ComponentView$lambda$1$lambda$0(choreographyConfig, zIsVariant$default);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048a, 0, 6);
        InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048a.mo12231e(C66903q.m209713L());
        interfaceC3048a.mo12271u(202259468);
        if (zIsVariant$default) {
            interfaceC3048a.mo12271u(202263147);
            boolean zMo12268t = interfaceC3048a.mo12268t(interfaceC53449i1) | ((i15 > 2048 && interfaceC3048a.mo12203Q(choreographyConfig)) || (i14 & 3072) == 2048);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.productdetails.presentation.components.h1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ProductHighlightedBenefitsComponent.ComponentView$lambda$5$lambda$4(choreographyConfig, interfaceC53449i1, (GuestChoiceV2Component.GuestChoiceV2Signal) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            Function1 function1 = (Function1) objMo12199O2;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12197N(-780939221);
            Unit unit = Unit.f159932a;
            AbstractC84089k2 abstractC84089k2M264496c = C84060e1.m264496c();
            interfaceC3048a.mo12197N(-1623276805);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC77835d) | interfaceC3048a.mo12203Q(abstractC84089k2M264496c) | interfaceC3048a.mo12268t(null) | interfaceC3048a.mo12268t(function1);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new C17241x600dbf30(interfaceC77835d, abstractC84089k2M264496c, null, function1, null);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12221Z();
            C90423g0.m167427g(unit, (Function2) objMo12199O3, interfaceC3048a, 0);
            interfaceC3048a.mo12221Z();
        }
        interfaceC3048a.mo12262r();
        C0928j3.m2881b(null, detailsParamState.getValue().getDetailParams().getId(), UniversalDetailsInputStateKt.getPropertySearchCriteriaInput(detailsParamState.getValue()), null, null, null, null, null, null, null, false, choreographyConfig, null, getIdentifier().getIdentifier(), null, C3519q2.m15206a(DevicePaddingModifiersKt.m280044pdpContainerComponentHorizontalPadding3ABfNKs$default(DevicePaddingModifiersKt.m280045pdpContainerComponentTopPadding3ABfNKs(C2043r1.m7573h(modifier.then(ComponentView$lambda$2(interfaceC53449i1) ? C2043r1.m7574i(modifier, C42759h.m134762p(0)) : modifier), 0.0f, 1, null), C18518c.f60317a.m48240Q5(interfaceC3048a, C18518c.f60318b)), 0.0f, 1, null), ProductDetailsIdentifiers.TEST_TAG_HIGHLIGHTED_BENEFITS), interfaceC3048a, 0, (ChoreographyConfig.f4220e << 3) | ((i14 >> 6) & 112), 22521);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    @NotNull
    public ProductDetailsComponentId getIdentifier() {
        return ProductDetailsComponentId.HIGHLIGHTED_BENEFITS;
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    /* renamed from: isEnabled */
    public boolean getIsEnabled() {
        return !TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.TOP_OF_PDP_REDESIGN, false, 2, null);
    }
}
