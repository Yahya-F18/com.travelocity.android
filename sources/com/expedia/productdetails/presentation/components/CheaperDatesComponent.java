package com.expedia.productdetails.presentation.components;

import ah1.ChoreographyConfig;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.EnumC2739f3;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.data.SnackbarModel;
import com.expedia.productdetails.data.UniversalDetailsInputState;
import com.expedia.productdetails.data.UniversalDetailsInputStateKt;
import com.expedia.productdetails.data.UniversalDetailsState;
import com.expedia.productdetails.presentation.DevicePaddingModifiersKt;
import com.expedia.productdetails.presentation.ProductDetailsAction;
import com.expedia.productdetails.template.ProductDetailsComponent;
import com.expedia.productdetails.template.ProductDetailsComponentId;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import eh2.CheaperDatesInput;
import kotlin.C53498u;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ld3.C43635d;
import ld3.EnumC43634c;
import md0.ProductIdentifierInput;
import org.jetbrains.annotations.NotNull;
import pf2.AbstractC59988e;
import pf2.C59991f0;
import pf2.LodgingCheaperDatesAvailableSignal;
import rz2.C66903q;
import vj0.InterfaceC77835d;
import xv3.AbstractC84089k2;
import xv3.C84060e1;
import xv3.InterfaceC84103o0;

/* compiled from: CheaperDatesComponent.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001!B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0002¢\u0006\u0004\b\f\u0010\rJO\u0010\u0017\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00102\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0017¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006$²\u0006\u0010\u0010#\u001a\u0004\u0018\u00010\"8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/expedia/productdetails/presentation/components/CheaperDatesComponent;", "Lcom/expedia/productdetails/template/ProductDetailsComponent;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "", "toastMessage", "Lkotlin/Function1;", "Lcom/expedia/productdetails/presentation/ProductDetailsAction;", "", "onAction", "showToast", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Lcom/expedia/productdetails/data/UniversalDetailsState;", "detailsState", "Lcom/expedia/productdetails/data/UniversalDetailsInputState;", "detailsParamState", "Lah1/d;", "choreographyConfig", "ComponentView", "(Landroidx/compose/ui/Modifier;Ln0/d3;Ln0/d3;Lah1/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/productdetails/template/ProductDetailsComponentId;", "getIdentifier", "()Lcom/expedia/productdetails/template/ProductDetailsComponentId;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "", "isEnabled", "()Z", "Companion", "Leh2/a;", "cheaperDatesInput", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class CheaperDatesComponent extends ProductDetailsComponent {

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: CheaperDatesComponent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/productdetails/presentation/components/CheaperDatesComponent$Companion;", "", "<init>", "()V", "Lpf2/e;", "interaction", "Lkotlin/Function1;", "Lcom/expedia/productdetails/presentation/ProductDetailsAction;", "", "onAction", "", "onCheaperDatesInteraction$product_details_release", "(Lpf2/e;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "onCheaperDatesInteraction", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String onCheaperDatesInteraction$product_details_release(@NotNull AbstractC59988e interaction, @NotNull Function1<? super ProductDetailsAction, Unit> onAction) {
            Intrinsics.checkNotNullParameter(interaction, "interaction");
            Intrinsics.checkNotNullParameter(onAction, "onAction");
            if (!(interaction instanceof AbstractC59988e.a)) {
                return null;
            }
            AbstractC59988e.a aVar = (AbstractC59988e.a) interaction;
            onAction.invoke(new ProductDetailsAction.UpdateDates(aVar.getDateRange()));
            onAction.invoke(new ProductDetailsAction.UpdateLastVisibleComponentIdForScroll(ProductDetailsComponentId.PRODUCT_DATES_TRAVELER_SELECTOR.getIdentifier()));
            return aVar.getToastMessage();
        }

        private Companion() {
        }
    }

    public CheaperDatesComponent(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.tnLEvaluator = tnLEvaluator;
    }

    private static final CheaperDatesInput ComponentView$lambda$1(InterfaceC53449i1<CheaperDatesInput> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComponentView$lambda$12$lambda$11$lambda$10(Function1 function1, InterfaceC53449i1 interfaceC53449i1, AbstractC59988e interaction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        String strOnCheaperDatesInteraction$product_details_release = INSTANCE.onCheaperDatesInteraction$product_details_release(interaction, function1);
        if (strOnCheaperDatesInteraction$product_details_release != null) {
            interfaceC53449i1.setValue(strOnCheaperDatesInteraction$product_details_release);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComponentView$lambda$6$lambda$5$lambda$4(InterfaceC53426d3 interfaceC53426d3, CheaperDatesComponent cheaperDatesComponent, String str, Function1 function1, InterfaceC53449i1 interfaceC53449i1, UnitCategorizationAvailableSignal signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (signal.getPayload().booleanValue() && ((UniversalDetailsState) interfaceC53426d3.getValue()).getProductDetailsError() == null) {
            cheaperDatesComponent.showToast(str, function1);
        }
        interfaceC53449i1.setValue(null);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComponentView$lambda$8$lambda$7(InterfaceC53449i1 interfaceC53449i1, LodgingCheaperDatesAvailableSignal it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(it.getPayload());
        return Unit.f159932a;
    }

    private final void showToast(String toastMessage, Function1<? super ProductDetailsAction, Unit> onAction) {
        onAction.invoke(new ProductDetailsAction.ShowSnackbar(new SnackbarModel(toastMessage, EnumC2739f3.Short, null, null)));
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    public void ComponentView(@NotNull Modifier modifier, @NotNull final InterfaceC53426d3<UniversalDetailsState> detailsState, @NotNull InterfaceC53426d3<UniversalDetailsInputState> detailsParamState, @NotNull ChoreographyConfig choreographyConfig, @NotNull final Function1<? super ProductDetailsAction, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Object obj;
        InterfaceC77835d interfaceC77835d;
        float fM48216N5;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(detailsState, "detailsState");
        Intrinsics.checkNotNullParameter(detailsParamState, "detailsParamState");
        Intrinsics.checkNotNullParameter(choreographyConfig, "choreographyConfig");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(-2104197423);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2104197423, i14, -1, "com.expedia.productdetails.presentation.components.CheaperDatesComponent.ComponentView (CheaperDatesComponent.kt:52)");
        }
        ProductIdentifierInput productIdentifierInput = UniversalDetailsInputStateKt.getProductIdentifierInput(detailsParamState.getValue());
        interfaceC3048a.mo12271u(-621755791);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53513x2.m167685f(null, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-621753167);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = C53513x2.m167685f(null, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
        interfaceC3048a.mo12262r();
        InterfaceC77835d interfaceC77835d2 = (InterfaceC77835d) interfaceC3048a.mo12231e(C66903q.m209713L());
        final String str = (String) interfaceC53449i12.getValue();
        interfaceC3048a.mo12271u(-621749086);
        if (str == null) {
            interfaceC77835d = interfaceC77835d2;
        } else {
            interfaceC3048a.mo12271u(-536800465);
            boolean zMo12203Q = ((((i14 & 57344) ^ 24576) > 16384 && interfaceC3048a.mo12268t(onAction)) || (i14 & 24576) == 16384) | ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12268t(detailsState)) || (i14 & 48) == 32) | interfaceC3048a.mo12203Q(this) | interfaceC3048a.mo12268t(str);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                obj = new Function1() { // from class: com.expedia.productdetails.presentation.components.l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return CheaperDatesComponent.ComponentView$lambda$6$lambda$5$lambda$4(detailsState, this, str, onAction, interfaceC53449i12, (UnitCategorizationAvailableSignal) obj2);
                    }
                };
                interfaceC3048a.mo12187I(obj);
            } else {
                obj = objMo12199O3;
            }
            Function1 function1 = (Function1) obj;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12197N(-780939221);
            Unit unit = Unit.f159932a;
            AbstractC84089k2 abstractC84089k2M264496c = C84060e1.m264496c();
            interfaceC3048a.mo12197N(-1623276805);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(interfaceC77835d2) | interfaceC3048a.mo12203Q(abstractC84089k2M264496c) | interfaceC3048a.mo12268t(null) | interfaceC3048a.mo12268t(function1);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new C17225xe80b7620(interfaceC77835d2, abstractC84089k2M264496c, null, function1, null);
                interfaceC77835d = interfaceC77835d2;
                interfaceC3048a.mo12187I(objMo12199O4);
            } else {
                interfaceC77835d = interfaceC77835d2;
            }
            interfaceC3048a.mo12221Z();
            C90423g0.m167427g(unit, (Function2) objMo12199O4, interfaceC3048a, 0);
            interfaceC3048a.mo12221Z();
        }
        interfaceC3048a.mo12262r();
        Object objMo12199O5 = interfaceC3048a.mo12199O();
        if (objMo12199O5 == companion.m12453a()) {
            Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
            interfaceC3048a.mo12187I(c53498u);
            objMo12199O5 = c53498u;
        }
        InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O5).getCoroutineScope();
        interfaceC3048a.mo12271u(-621733806);
        Object objMo12199O6 = interfaceC3048a.mo12199O();
        if (objMo12199O6 == companion.m12453a()) {
            objMo12199O6 = new Function1() { // from class: com.expedia.productdetails.presentation.components.m
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return CheaperDatesComponent.ComponentView$lambda$8$lambda$7(interfaceC53449i1, (LodgingCheaperDatesAvailableSignal) obj2);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O6);
        }
        Function1 function12 = (Function1) objMo12199O6;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12197N(-780939221);
        AbstractC84089k2 abstractC84089k2M264496c2 = C84060e1.m264496c();
        interfaceC3048a.mo12197N(-1623276805);
        boolean zMo12203Q3 = interfaceC3048a.mo12203Q(interfaceC77835d) | interfaceC3048a.mo12203Q(abstractC84089k2M264496c2) | interfaceC3048a.mo12268t(null);
        Object objMo12199O7 = interfaceC3048a.mo12199O();
        if (zMo12203Q3 || objMo12199O7 == companion.m12453a()) {
            objMo12199O7 = new C17224xb52fe5d9(interfaceC77835d, abstractC84089k2M264496c2, null, function12, null);
            interfaceC3048a.mo12187I(objMo12199O7);
        }
        interfaceC3048a.mo12221Z();
        C90423g0.m167427g(coroutineScope, (Function2) objMo12199O7, interfaceC3048a, 0);
        interfaceC3048a.mo12221Z();
        CheaperDatesInput cheaperDatesInputComponentView$lambda$1 = ComponentView$lambda$1(interfaceC53449i1);
        if (cheaperDatesInputComponentView$lambda$1 != null) {
            if (C43635d.m137068a(interfaceC3048a, 0).ordinal() >= EnumC43634c.f174740f.ordinal()) {
                interfaceC3048a.mo12271u(539649537);
                fM48216N5 = C18518c.f60317a.m48208M5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(539736833);
                fM48216N5 = C18518c.f60317a.m48216N5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            }
            Modifier modifierM280044pdpContainerComponentHorizontalPadding3ABfNKs$default = DevicePaddingModifiersKt.m280044pdpContainerComponentHorizontalPadding3ABfNKs$default(C1998d1.m7352o(modifier, 0.0f, C18518c.f60317a.m48240Q5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null), 0.0f, 1, null);
            InterfaceC2006f1 interfaceC2006f1M7340c = C1998d1.m7340c(fM48216N5, 0.0f, 2, null);
            boolean z14 = true;
            double leadPrice = cheaperDatesInputComponentView$lambda$1.getLeadPrice();
            String maxLabel = cheaperDatesInputComponentView$lambda$1.getMaxLabel();
            String minLabel = cheaperDatesInputComponentView$lambda$1.getMinLabel();
            String pinLabel = cheaperDatesInputComponentView$lambda$1.getPinLabel();
            int pinPos = cheaperDatesInputComponentView$lambda$1.getPinPos();
            interfaceC3048a.mo12271u(-536755510);
            if ((((i14 & 57344) ^ 24576) <= 16384 || !interfaceC3048a.mo12268t(onAction)) && (i14 & 24576) != 16384) {
                z14 = false;
            }
            Object objMo12199O8 = interfaceC3048a.mo12199O();
            if (z14 || objMo12199O8 == companion.m12453a()) {
                objMo12199O8 = new Function1() { // from class: com.expedia.productdetails.presentation.components.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return CheaperDatesComponent.ComponentView$lambda$12$lambda$11$lambda$10(onAction, interfaceC53449i12, (AbstractC59988e) obj2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O8);
            }
            interfaceC3048a.mo12262r();
            C59991f0.m187390b(null, productIdentifierInput, leadPrice, maxLabel, minLabel, pinLabel, pinPos, null, null, null, false, choreographyConfig, null, null, null, modifierM280044pdpContainerComponentHorizontalPadding3ABfNKs$default, interfaceC2006f1M7340c, (Function1) objMo12199O8, interfaceC3048a, 0, (ChoreographyConfig.f4220e << 3) | ((i14 >> 6) & 112), 30593);
            Unit unit2 = Unit.f159932a;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    @NotNull
    public ProductDetailsComponentId getIdentifier() {
        return ProductDetailsComponentId.CHEAPER_DATES;
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    /* renamed from: isEnabled */
    public boolean getIsEnabled() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.LODGING_PDP_CHEAPER_DATES, false, 2, null);
    }
}
