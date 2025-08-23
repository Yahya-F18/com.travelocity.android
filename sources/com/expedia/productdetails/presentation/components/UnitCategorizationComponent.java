package com.expedia.productdetails.presentation.components;

import ah1.ChoreographyConfig;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.analytics.legacy.uisprime.UISConstants;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.data.UniversalLocalProviderKt;
import com.expedia.data.UniversalStateErrorKt;
import com.expedia.productdetails.data.UniversalDetailsInputState;
import com.expedia.productdetails.data.UniversalDetailsInputStateKt;
import com.expedia.productdetails.data.UniversalDetailsState;
import com.expedia.productdetails.presentation.ProductDetailsAction;
import com.expedia.productdetails.template.ProductDetailsComponent;
import com.expedia.productdetails.template.ProductDetailsComponentId;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import ig2.PropertyUnitCategorizationFeatureConfig;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ld3.C43635d;
import ld3.EnumC43634c;
import ma.AbstractC46506w0;
import md0.PropertySearchCriteriaInput;
import md0.lr2;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import rf2.AbstractC65360e0;
import rz2.C66903q;
import s72.UISPrimePageIdentity;
import sg2.C68680f;
import sy.PropertyUnitCategorization;
import vj0.InterfaceC77835d;

/* compiled from: UnitCategorizationComponent.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003JO\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0017¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/productdetails/presentation/components/UnitCategorizationComponent;", "Lcom/expedia/productdetails/template/ProductDetailsComponent;", "<init>", "()V", "Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Lcom/expedia/productdetails/data/UniversalDetailsState;", "detailsState", "Lcom/expedia/productdetails/data/UniversalDetailsInputState;", "detailsParamState", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "Lcom/expedia/productdetails/presentation/ProductDetailsAction;", "", "onAction", "ComponentView", "(Landroidx/compose/ui/Modifier;Ln0/d3;Ln0/d3;Lah1/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/productdetails/template/ProductDetailsComponentId;", "getIdentifier", "()Lcom/expedia/productdetails/template/ProductDetailsComponentId;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "", "isEnabled", "()Z", "Companion", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class UnitCategorizationComponent extends ProductDetailsComponent {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: UnitCategorizationComponent.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Lcom/expedia/productdetails/presentation/components/UnitCategorizationComponent$Companion;", "", "<init>", "()V", "Lrf2/e0;", "unitCategorizationAction", "Lkotlin/Function1;", "Lcom/expedia/productdetails/presentation/ProductDetailsAction;", "", "onProductDetailsAction", "onPropertyUnitCategorizationInteraction$product_details_release", "(Lrf2/e0;Lkotlin/jvm/functions/Function1;)V", "onPropertyUnitCategorizationInteraction", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void onPropertyUnitCategorizationInteraction$product_details_release(@NotNull AbstractC65360e0 unitCategorizationAction, @NotNull Function1<? super ProductDetailsAction, Unit> onProductDetailsAction) {
            ProductDetailsAction updateInfoDialogState;
            Intrinsics.checkNotNullParameter(unitCategorizationAction, "unitCategorizationAction");
            Intrinsics.checkNotNullParameter(onProductDetailsAction, "onProductDetailsAction");
            if (unitCategorizationAction instanceof AbstractC65360e0.r) {
                updateInfoDialogState = new ProductDetailsAction.ScrollToComponent(ProductDetailsComponentId.PRODUCT_DETAILS_CAROUSEL.getIdentifier());
            } else if (unitCategorizationAction instanceof AbstractC65360e0.d) {
                updateInfoDialogState = ProductDetailsAction.ShowCalendar.INSTANCE;
            } else if (unitCategorizationAction instanceof AbstractC65360e0.t) {
                updateInfoDialogState = ProductDetailsAction.ShowTravelerSelector.INSTANCE;
            } else if (unitCategorizationAction instanceof AbstractC65360e0.l) {
                updateInfoDialogState = new ProductDetailsAction.LoyaltyPointsSwitchChanged(((AbstractC65360e0.l) unitCategorizationAction).getPoints() == lr2.f195198h);
            } else if (unitCategorizationAction instanceof AbstractC65360e0.a) {
                updateInfoDialogState = new ProductDetailsAction.NavigateToLink(((AbstractC65360e0.a) unitCategorizationAction).getUrl());
            } else if (unitCategorizationAction instanceof AbstractC65360e0.NavigateToLodgingCheckoutAction) {
                updateInfoDialogState = new ProductDetailsAction.NavigateToCheckout(((AbstractC65360e0.NavigateToLodgingCheckoutAction) unitCategorizationAction).getData());
            } else if (unitCategorizationAction instanceof AbstractC65360e0.Loading) {
                updateInfoDialogState = new ProductDetailsAction.UpdatePrepareCheckoutLoadingState(((AbstractC65360e0.Loading) unitCategorizationAction).getIsPrepareCheckoutLoading());
            } else if (unitCategorizationAction instanceof AbstractC65360e0.Error) {
                AbstractC65360e0.Error error = (AbstractC65360e0.Error) unitCategorizationAction;
                updateInfoDialogState = new ProductDetailsAction.UpdatePrepareCheckoutErrorState(new UniversalDetailsState.PrepareCheckoutInteractionState.Error(UniversalStateErrorKt.toStateError(error.getThrowable()), error.m204488a()));
            } else if (unitCategorizationAction instanceof AbstractC65360e0.ShowInfoDialog) {
                AbstractC65360e0.ShowInfoDialog showInfoDialog = (AbstractC65360e0.ShowInfoDialog) unitCategorizationAction;
                updateInfoDialogState = new ProductDetailsAction.UpdateInfoDialogState(new UniversalDetailsState.InfoDialogState(showInfoDialog.getHeader(), showInfoDialog.getBody()));
            } else {
                updateInfoDialogState = null;
            }
            if (updateInfoDialogState != null) {
                onProductDetailsAction.invoke(updateInfoDialogState);
                if (updateInfoDialogState instanceof ProductDetailsAction.LoyaltyPointsSwitchChanged) {
                    onProductDetailsAction.invoke(new ProductDetailsAction.UpdateLastVisibleComponentIdForScroll(ProductDetailsComponentId.UNIT_CATEGORIZATION.getIdentifier()));
                }
            }
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComponentView$lambda$4$lambda$1$lambda$0(Function1 function1, AbstractC65360e0 unitCategorizationAction) {
        Intrinsics.checkNotNullParameter(unitCategorizationAction, "unitCategorizationAction");
        INSTANCE.onPropertyUnitCategorizationInteraction$product_details_release(unitCategorizationAction, function1);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComponentView$lambda$4$lambda$3$lambda$2(InterfaceC77835d interfaceC77835d, String str, boolean z14, PropertyUnitCategorization propertyUnitCategorization) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(propertyUnitCategorization, "<unused var>");
        interfaceC77835d.publish(new UnitCategorizationAvailableSignal(null, true, 1, null));
        return Unit.f159932a;
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    public void ComponentView(@NotNull Modifier modifier, @NotNull InterfaceC53426d3<UniversalDetailsState> detailsState, @NotNull InterfaceC53426d3<UniversalDetailsInputState> detailsParamState, @NotNull ChoreographyConfig choreographyConfig, @NotNull final Function1<? super ProductDetailsAction, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(detailsState, "detailsState");
        Intrinsics.checkNotNullParameter(detailsParamState, "detailsParamState");
        Intrinsics.checkNotNullParameter(choreographyConfig, "choreographyConfig");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(1346395161);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1346395161, i14, -1, "com.expedia.productdetails.presentation.components.UnitCategorizationComponent.ComponentView (UnitCategorizationComponent.kt:50)");
        }
        PropertyUnitCategorizationFeatureConfig unitCategorizationFeatureConfig = detailsState.getValue().getUnitCategorizationFeatureConfig();
        if (unitCategorizationFeatureConfig == null) {
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return;
        }
        LineOfBusiness lineOfBusiness = (LineOfBusiness) interfaceC3048a.mo12231e(UniversalLocalProviderKt.getLocalLobProvider());
        final InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048a.mo12231e(C66903q.m209713L());
        if (detailsState.getValue().getProductDetailsError() == null) {
            Modifier modifierM15206a = C3519q2.m15206a(modifier, UnitCategorizationComponentKt.UNIT_CATEGORIZATION_TEST_TAG);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.mo12169B()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
            AbstractC46506w0 abstractC46506w0M146519c = companion2.m146519c(UniversalDetailsInputStateKt.getPropertyMarketingInfoInput(detailsParamState.getValue()));
            AbstractC46506w0 abstractC46506w0M146519c2 = companion2.m146519c(UniversalDetailsInputStateKt.getProductIdentifierInput(detailsParamState.getValue()));
            String id4 = detailsParamState.getValue().getDetailParams().getId();
            AbstractC46506w0.a aVarM146517a = companion2.m146517a();
            AbstractC46506w0<PropertySearchCriteriaInput> propertySearchCriteriaInput = UniversalDetailsInputStateKt.getPropertySearchCriteriaInput(detailsParamState.getValue());
            AbstractC46506w0 abstractC46506w0M146519c3 = companion2.m146519c(UniversalDetailsInputStateKt.getSearchOfferInput(detailsParamState.getValue()));
            AbstractC46506w0.a aVarM146517a2 = companion2.m146517a();
            AbstractC46506w0 abstractC46506w0M146519c4 = companion2.m146519c(UniversalDetailsInputStateKt.getAdTrackingInfoInput(detailsParamState.getValue()));
            AbstractC46506w0.Present presentM146518b = companion2.m146518b(Boolean.TRUE);
            AbstractC46506w0.Present presentM146518b2 = companion2.m146518b(Boolean.FALSE);
            PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfigM102719b = PropertyUnitCategorizationFeatureConfig.m102719b(unitCategorizationFeatureConfig, false, false, C43635d.m137068a(interfaceC3048a, 0).ordinal() > EnumC43634c.f174740f.ordinal(), false, false, null, false, false, 251, null);
            UISPrimePageIdentity uISPrimePageIdentity = new UISPrimePageIdentity(UISConstants.UISPrimeFunnelLocationType.DETAILS.getValue(), UISConstants.UISPrimeProductType.INSTANCE.fromLob(lineOfBusiness).getValue(), "App." + lineOfBusiness.name() + ".Product-Details");
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-2065039313, true, new Function3<Throwable, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.productdetails.presentation.components.UnitCategorizationComponent$ComponentView$1$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(th4, interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(Throwable it, InterfaceC3048a interfaceC3048a2, int i15) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-2065039313, i15, -1, "com.expedia.productdetails.presentation.components.UnitCategorizationComponent.ComponentView.<anonymous>.<anonymous> (UnitCategorizationComponent.kt:83)");
                    }
                    onAction.invoke(new ProductDetailsAction.ErrorEvent(it, null, 2, null));
                    interfaceC77835d.publish(new UnitCategorizationAvailableSignal(null, false, 1, null));
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048a, 54);
            interfaceC3048a.mo12271u(1824964040);
            boolean z14 = (((57344 & i14) ^ 24576) > 16384 && interfaceC3048a.mo12268t(onAction)) || (i14 & 24576) == 16384;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.productdetails.presentation.components.e2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UnitCategorizationComponent.ComponentView$lambda$4$lambda$1$lambda$0(onAction, (AbstractC65360e0) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1824974095);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC77835d);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function3() { // from class: com.expedia.productdetails.presentation.components.f2
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return UnitCategorizationComponent.ComponentView$lambda$4$lambda$3$lambda$2(interfaceC77835d, (String) obj, ((Boolean) obj2).booleanValue(), (PropertyUnitCategorization) obj3);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C68680f.m214691e(null, abstractC46506w0M146519c, abstractC46506w0M146519c2, id4, aVarM146517a, propertySearchCriteriaInput, abstractC46506w0M146519c3, aVarM146517a2, abstractC46506w0M146519c4, true, true, presentM146518b, presentM146518b2, null, null, null, null, false, choreographyConfig, interfaceC76973aM241308e, propertyUnitCategorizationFeatureConfigM102719b, function1, (Function3) objMo12199O2, uISPrimePageIdentity, interfaceC3048a, 805306368, (ChoreographyConfig.f4220e << 24) | 805306374 | ((i14 << 15) & 234881024), PropertyUnitCategorizationFeatureConfig.f131207i | (UISPrimePageIdentity.f272094d << 9), 253953);
            interfaceC3048a.mo12244l();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    @NotNull
    public ProductDetailsComponentId getIdentifier() {
        return ProductDetailsComponentId.UNIT_CATEGORIZATION;
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    /* renamed from: isEnabled */
    public boolean getIsEnabled() {
        return true;
    }
}
