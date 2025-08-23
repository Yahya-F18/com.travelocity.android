package com.expedia.productdetails.presentation.components;

import ah1.ChoreographyConfig;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.analytics.legacy.uisprime.UISConstants;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.data.UniversalLocalProviderKt;
import com.expedia.productdetails.data.UniversalDetailsInputState;
import com.expedia.productdetails.data.UniversalDetailsInputStateKt;
import com.expedia.productdetails.data.UniversalDetailsState;
import com.expedia.productdetails.presentation.DevicePaddingModifiersKt;
import com.expedia.productdetails.presentation.ProductDetailsAction;
import com.expedia.productdetails.template.ProductDetailsComponent;
import com.expedia.productdetails.template.ProductDetailsComponentId;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ProductIdentifierInput;
import md0.PropertySearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import s72.UISPrimePageIdentity;
import yg2.AbstractC85395g0;
import yg2.C85403k0;
import yg2.LodgingPropertyOffersConfig;

/* compiled from: ProductOffersComponent.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003JO\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0017¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/productdetails/presentation/components/ProductOffersComponent;", "Lcom/expedia/productdetails/template/ProductDetailsComponent;", "<init>", "()V", "Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Lcom/expedia/productdetails/data/UniversalDetailsState;", "detailsState", "Lcom/expedia/productdetails/data/UniversalDetailsInputState;", "detailsParamState", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "Lcom/expedia/productdetails/presentation/ProductDetailsAction;", "", "onAction", "ComponentView", "(Landroidx/compose/ui/Modifier;Ln0/d3;Ln0/d3;Lah1/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/productdetails/template/ProductDetailsComponentId;", "getIdentifier", "()Lcom/expedia/productdetails/template/ProductDetailsComponentId;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "", "isEnabled", "()Z", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ProductOffersComponent extends ProductDetailsComponent {
    public static final int $stable = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComponentView$lambda$1$lambda$0(Function1 function1, AbstractC85395g0 launch) {
        Intrinsics.checkNotNullParameter(launch, "launch");
        if (launch instanceof AbstractC85395g0.b) {
            function1.invoke(new ProductDetailsAction.NavigateToSignInSignUp("/signup"));
        } else if (launch instanceof AbstractC85395g0.a) {
            function1.invoke(new ProductDetailsAction.NavigateToSignInSignUp("/signin"));
        } else if (launch instanceof AbstractC85395g0.c) {
            function1.invoke(new ProductDetailsAction.NavigateToLink(((AbstractC85395g0.c) launch).getUrl()));
        }
        return Unit.f159932a;
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    public void ComponentView(@NotNull Modifier modifier, @NotNull InterfaceC53426d3<UniversalDetailsState> detailsState, @NotNull InterfaceC53426d3<UniversalDetailsInputState> detailsParamState, @NotNull ChoreographyConfig choreographyConfig, @NotNull final Function1<? super ProductDetailsAction, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(detailsState, "detailsState");
        Intrinsics.checkNotNullParameter(detailsParamState, "detailsParamState");
        Intrinsics.checkNotNullParameter(choreographyConfig, "choreographyConfig");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(-1279922679);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1279922679, i14, -1, "com.expedia.productdetails.presentation.components.ProductOffersComponent.ComponentView (ProductOffersComponent.kt:38)");
        }
        ProductIdentifierInput productIdentifierInput = UniversalDetailsInputStateKt.getProductIdentifierInput(detailsParamState.getValue());
        LineOfBusiness lineOfBusiness = (LineOfBusiness) interfaceC3048a.mo12231e(UniversalLocalProviderKt.getLocalLobProvider());
        String id4 = productIdentifierInput.getId();
        AbstractC46506w0<PropertySearchCriteriaInput> propertySearchCriteriaInput = UniversalDetailsInputStateKt.getPropertySearchCriteriaInput(detailsParamState.getValue());
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(productIdentifierInput);
        AbstractC46506w0.a aVarM146517a = companion.m146517a();
        AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(UniversalDetailsInputStateKt.getAdTrackingInfoInput(detailsParamState.getValue()));
        AbstractC46506w0.a aVarM146517a2 = companion.m146517a();
        AbstractC46506w0.a aVarM146517a3 = companion.m146517a();
        AbstractC46506w0 abstractC46506w0M146519c3 = companion.m146519c(UniversalDetailsInputStateKt.getPropertyMarketingInfoInput(detailsParamState.getValue()));
        AbstractC46506w0 abstractC46506w0M146519c4 = companion.m146519c(Boolean.FALSE);
        Modifier modifierM280044pdpContainerComponentHorizontalPadding3ABfNKs$default = DevicePaddingModifiersKt.m280044pdpContainerComponentHorizontalPadding3ABfNKs$default(DevicePaddingModifiersKt.m280046pdpContainerComponentTopPadding3ABfNKs$default(modifier, 0.0f, 1, null), 0.0f, 1, null);
        LodgingPropertyOffersConfig productOffersConfig = detailsState.getValue().getProductOffersConfig();
        LodgingPropertyOffersConfig lodgingPropertyOffersConfig = productOffersConfig == null ? new LodgingPropertyOffersConfig(false, false, false, 7, null) : productOffersConfig;
        UISPrimePageIdentity uISPrimePageIdentity = new UISPrimePageIdentity(UISConstants.UISPrimeFunnelLocationType.DETAILS.getValue(), UISConstants.UISPrimeProductType.INSTANCE.fromLob(lineOfBusiness).getValue(), "App." + lineOfBusiness.name() + ".Product-Details");
        interfaceC3048a.mo12271u(-79865905);
        boolean z14 = (((57344 & i14) ^ 24576) > 16384 && interfaceC3048a.mo12268t(onAction)) || (i14 & 24576) == 16384;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: com.expedia.productdetails.presentation.components.i1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProductOffersComponent.ComponentView$lambda$1$lambda$0(onAction, (AbstractC85395g0) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C85403k0.m268383b(null, id4, abstractC46506w0M146519c, propertySearchCriteriaInput, aVarM146517a, abstractC46506w0M146519c2, aVarM146517a2, aVarM146517a3, abstractC46506w0M146519c3, false, true, abstractC46506w0M146519c4, null, null, null, null, null, false, false, choreographyConfig, null, null, null, modifierM280044pdpContainerComponentHorizontalPadding3ABfNKs$default, lodgingPropertyOffersConfig, (Function1) objMo12199O, uISPrimePageIdentity, interfaceC3048a, 805306368, (ChoreographyConfig.f4220e << 27) | 6 | ((i14 << 18) & 1879048192), (LodgingPropertyOffersConfig.f352371d << 12) | (UISPrimePageIdentity.f272094d << 18), 7860225);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    @NotNull
    public ProductDetailsComponentId getIdentifier() {
        return ProductDetailsComponentId.PRODUCT_OFFERS;
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    public boolean isEnabled() {
        return true;
    }
}
