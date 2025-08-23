package com.expedia.productdetails.presentation.components.intelligentRecommendations;

import ah1.ChoreographyConfig;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bg2.C6516h;
import c02.AbstractC7318s;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.productdetails.data.UniversalDetailsInputState;
import com.expedia.productdetails.data.UniversalDetailsInputStateKt;
import com.expedia.productdetails.data.UniversalDetailsState;
import com.expedia.productdetails.presentation.DevicePaddingModifiersKt;
import com.expedia.productdetails.presentation.ProductDetailsAction;
import com.expedia.productdetails.presentation.ProductDetailsIdentifiers;
import com.expedia.productdetails.presentation.components.intelligentRecommendations.IntelligentRecommendationsCarouselComponent;
import com.expedia.productdetails.template.ProductDetailsComponent;
import com.expedia.productdetails.template.ProductDetailsComponentId;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import jo.DiscoveryClientSideAnalytics;
import jo.DiscoveryUILinkAction;
import ke.HttpURI;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ProductIdentifierInput;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: IntelligentRecommendationsCarouselComponent.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JO\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fH\u0017¢\u0006\u0004\b\u0013\u0010\u0014J3\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ-\u0010!\u001a\u00020\u00112\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fH\u0007¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0014\u0010'\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006+"}, m122960d2 = {"Lcom/expedia/productdetails/presentation/components/intelligentRecommendations/IntelligentRecommendationsCarouselComponent;", "Lcom/expedia/productdetails/template/ProductDetailsComponent;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Lcom/expedia/productdetails/data/UniversalDetailsState;", "detailsState", "Lcom/expedia/productdetails/data/UniversalDetailsInputState;", "detailsParamState", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "Lcom/expedia/productdetails/presentation/ProductDetailsAction;", "", "onAction", "ComponentView", "(Landroidx/compose/ui/Modifier;Ln0/d3;Ln0/d3;Lah1/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lc02/s;", "discoveryInteraction", "Ltz2/v;", "tracking", "discoveryInteractionHandler", "(Lc02/s;Lkotlin/jvm/functions/Function1;Ltz2/v;)V", "Ljo/c3;", "discoveryClientSideAnalytics", "handleAnalytics", "(Ltz2/v;Ljo/c3;)V", "Lke/x1;", "uri", "onDiscoveryCardClick", "(Lke/x1;Lkotlin/jvm/functions/Function1;)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/productdetails/template/ProductDetailsComponentId;", "getIdentifier", "()Lcom/expedia/productdetails/template/ProductDetailsComponentId;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "", "isEnabled", "()Z", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class IntelligentRecommendationsCarouselComponent extends ProductDetailsComponent {
    public static final int $stable = 8;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public IntelligentRecommendationsCarouselComponent(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.tnLEvaluator = tnLEvaluator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComponentView$lambda$1$lambda$0(IntelligentRecommendationsCarouselComponent intelligentRecommendationsCarouselComponent, Function1 function1, InterfaceC74590v interfaceC74590v, AbstractC7318s interaction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        intelligentRecommendationsCarouselComponent.discoveryInteractionHandler(interaction, function1, interfaceC74590v);
        return Unit.f159932a;
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    public void ComponentView(@NotNull Modifier modifier, @NotNull InterfaceC53426d3<UniversalDetailsState> detailsState, @NotNull InterfaceC53426d3<UniversalDetailsInputState> detailsParamState, @NotNull ChoreographyConfig choreographyConfig, @NotNull final Function1<? super ProductDetailsAction, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(detailsState, "detailsState");
        Intrinsics.checkNotNullParameter(detailsParamState, "detailsParamState");
        Intrinsics.checkNotNullParameter(choreographyConfig, "choreographyConfig");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(1218068362);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1218068362, i14, -1, "com.expedia.productdetails.presentation.components.intelligentRecommendations.IntelligentRecommendationsCarouselComponent.ComponentView (IntelligentRecommendationsCarouselComponent.kt:43)");
        }
        ProductIdentifierInput productIdentifierInput = UniversalDetailsInputStateKt.getProductIdentifierInput(detailsParamState.getValue());
        final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
        interfaceC3048a.mo12271u(1767766365);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: u83.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return IntelligentRecommendationsCarouselComponent.ComponentView$lambda$1$lambda$0(this.f303137d, onAction, tracking, (AbstractC7318s) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C6516h.m28341k(productIdentifierInput, (Function1) objMo12199O, DevicePaddingModifiersKt.m280044pdpContainerComponentHorizontalPadding3ABfNKs$default(DevicePaddingModifiersKt.m280046pdpContainerComponentTopPadding3ABfNKs$default(C3519q2.m15206a(Modifier.INSTANCE, ProductDetailsIdentifiers.TEST_TAG_INTELLIGENT_RECS_CAROUSEL), 0.0f, 1, null), 0.0f, 1, null), 0.0f, null, null, interfaceC3048a, 48, 56);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    public final void discoveryInteractionHandler(@NotNull AbstractC7318s discoveryInteraction, @NotNull Function1<? super ProductDetailsAction, Unit> onAction, @NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(discoveryInteraction, "discoveryInteraction");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        if (discoveryInteraction instanceof AbstractC7318s.j) {
            DiscoveryUILinkAction discoveryUILinkAction = ((AbstractC7318s.j) discoveryInteraction).getData().getDiscoveryUILinkAction();
            onDiscoveryCardClick(discoveryUILinkAction.getResource().getUri().getHttpURI(), onAction);
            handleAnalytics(tracking, discoveryUILinkAction.getAnalytics().getDiscoveryClientSideAnalytics());
        } else if (!(discoveryInteraction instanceof AbstractC7318s.p)) {
            if (discoveryInteraction instanceof AbstractC7318s.l) {
                handleAnalytics(tracking, ((AbstractC7318s.l) discoveryInteraction).getData());
            }
        } else {
            DiscoveryClientSideAnalytics data = ((AbstractC7318s.p) discoveryInteraction).getData();
            if (data != null) {
                handleAnalytics(tracking, data);
            }
        }
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    @NotNull
    public ProductDetailsComponentId getIdentifier() {
        return ProductDetailsComponentId.INTELLIGENT_RECOMMENDATIONS_CAROUSEL;
    }

    public final void handleAnalytics(@NotNull InterfaceC74590v tracking, @NotNull DiscoveryClientSideAnalytics discoveryClientSideAnalytics) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(discoveryClientSideAnalytics, "discoveryClientSideAnalytics");
        vr0 eventType = discoveryClientSideAnalytics.getEventType();
        InterfaceC74590v.a.m234672f(tracking, discoveryClientSideAnalytics.getReferrerId(), discoveryClientSideAnalytics.getLinkName(), eventType != null ? eventType.getRawValue() : null, null, 8, null);
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    /* renamed from: isEnabled */
    public boolean getIsEnabled() {
        return this.tnLEvaluator.isVariant(TnLMVTValue.INTELLIGENT_RECOMMENDATIONS_CAROUSEL, true);
    }

    public final void onDiscoveryCardClick(HttpURI uri, @NotNull Function1<? super ProductDetailsAction, Unit> onAction) {
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        if (uri != null) {
            onAction.invoke(new ProductDetailsAction.NavigateToProductDetails(uri.getValue(), null));
        }
    }
}
