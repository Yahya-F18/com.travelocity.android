package com.expedia.productdetails.presentation.components;

import ah1.ChoreographyConfig;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c02.AbstractC7318s;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.productdetails.data.UniversalDetailsInputState;
import com.expedia.productdetails.data.UniversalDetailsInputStateKt;
import com.expedia.productdetails.data.UniversalDetailsState;
import com.expedia.productdetails.presentation.DevicePaddingModifiersKt;
import com.expedia.productdetails.presentation.ProductDetailsAction;
import com.expedia.productdetails.presentation.ProductDetailsIdentifiers;
import com.expedia.productdetails.template.ProductDetailsComponent;
import com.expedia.productdetails.template.ProductDetailsComponentId;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import is2.C35533j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import jo.DiscoveryClientSideAnalytics;
import jo.DiscoveryUILinkAction;
import ke.HttpURI;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41076s;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import rz2.C66903q;
import tz2.AbstractC74587s;
import tz2.C74588t;
import tz2.InterfaceC74589u;

/* compiled from: SponsoredTravelCarouselAd.kt */
@Metadata(m122959d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JO\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fH\u0017¢\u0006\u0004\b\u0013\u0010\u0014JA\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJA\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u001e2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001f\u0010 JE\u0010%\u001a\u00020\u00112\b\u0010\"\u001a\u0004\u0018\u00010!2\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010#2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b%\u0010&J;\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110)2\u0006\u0010(\u001a\u00020'2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b*\u0010+J\u001f\u0010.\u001a\u00020\u00112\u0006\u0010-\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00100R\u001a\u00102\u001a\u0002018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0014\u00107\u001a\u0002068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u00108¨\u00069"}, m122960d2 = {"Lcom/expedia/productdetails/presentation/components/SponsoredTravelCarouselAd;", "Lcom/expedia/productdetails/template/ProductDetailsComponent;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Lcom/expedia/productdetails/data/UniversalDetailsState;", "detailsState", "Lcom/expedia/productdetails/data/UniversalDetailsInputState;", "detailsParamState", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "Lcom/expedia/productdetails/presentation/ProductDetailsAction;", "", "onAction", "ComponentView", "(Landroidx/compose/ui/Modifier;Ln0/d3;Ln0/d3;Lah1/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lc02/s;", "discoveryInteraction", "", "", "impressionURLs", "Ltz2/u;", "telemetry", "handleDiscoveryInteraction", "(Lc02/s;Lkotlin/jvm/functions/Function1;Ljava/util/Set;Ltz2/u;)V", "Lc02/s$l;", "handleDiscoveryCardShow", "(Lc02/s$l;Ljava/util/Set;Lkotlin/jvm/functions/Function1;Ltz2/u;)V", "Lke/x1;", "httpURI", "", "clickBeacons", "onAlternateDestinationCardClick", "(Lke/x1;Ljava/util/List;Lkotlin/jvm/functions/Function1;Ltz2/u;)V", "Ljo/c3;", "analytics", "Lkotlin/Result;", "onTravelAdsCarouselRenderAndCardShow-0E7RQCE", "(Ljo/c3;Lkotlin/jvm/functions/Function1;Ltz2/u;)Ljava/lang/Object;", "onTravelAdsCarouselRenderAndCardShow", GrowthMobileProviderImpl.MESSAGE, "logError", "(Ljava/lang/String;Ltz2/u;)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/productdetails/template/ProductDetailsComponentId;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Lcom/expedia/productdetails/template/ProductDetailsComponentId;", "getIdentifier", "()Lcom/expedia/productdetails/template/ProductDetailsComponentId;", "", "isEnabled", "()Z", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class SponsoredTravelCarouselAd extends ProductDetailsComponent {
    public static final int $stable = 8;

    @NotNull
    private final ProductDetailsComponentId identifier;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public SponsoredTravelCarouselAd(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.tnLEvaluator = tnLEvaluator;
        this.identifier = ProductDetailsComponentId.SPONSORED_TRAVEL_AD_CAROUSEL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComponentView$lambda$2$lambda$1(SponsoredTravelCarouselAd sponsoredTravelCarouselAd, Function1 function1, Set set, InterfaceC74589u interfaceC74589u, AbstractC7318s interaction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        sponsoredTravelCarouselAd.handleDiscoveryInteraction(interaction, function1, set, interfaceC74589u);
        return Unit.f159932a;
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    public void ComponentView(@NotNull Modifier modifier, @NotNull InterfaceC53426d3<UniversalDetailsState> detailsState, @NotNull InterfaceC53426d3<UniversalDetailsInputState> detailsParamState, @NotNull ChoreographyConfig choreographyConfig, @NotNull final Function1<? super ProductDetailsAction, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(detailsState, "detailsState");
        Intrinsics.checkNotNullParameter(detailsParamState, "detailsParamState");
        Intrinsics.checkNotNullParameter(choreographyConfig, "choreographyConfig");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(675204109);
        if (C3049b.m12463J()) {
            C3049b.m12472S(675204109, i14, -1, "com.expedia.productdetails.presentation.components.SponsoredTravelCarouselAd.ComponentView (SponsoredTravelCarouselAd.kt:44)");
        }
        interfaceC3048a.mo12271u(-1209423659);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = new LinkedHashSet();
            interfaceC3048a.mo12187I(objMo12199O);
        }
        final Set set = (Set) objMo12199O;
        interfaceC3048a.mo12262r();
        final InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048a.mo12231e(C66903q.m209721T());
        interfaceC3048a.mo12271u(-1209420028);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new Function1() { // from class: com.expedia.productdetails.presentation.components.a2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SponsoredTravelCarouselAd.ComponentView$lambda$2$lambda$1(this.f54213d, onAction, set, interfaceC74589u, (AbstractC7318s) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        Modifier modifierM15206a = C3519q2.m15206a(DevicePaddingModifiersKt.m280046pdpContainerComponentTopPadding3ABfNKs$default(modifier, 0.0f, 1, null), ProductDetailsIdentifiers.TEST_TAG_TRAVEL_AD_CAROUSAL);
        C35533j.m106081j(UniversalDetailsInputStateKt.getProductIdentifierInput(detailsParamState.getValue()), modifierM15206a, choreographyConfig, (Function1) objMo12199O2, interfaceC3048a, (ChoreographyConfig.f4220e << 6) | 3072 | ((i14 >> 3) & 896), 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    @NotNull
    public ProductDetailsComponentId getIdentifier() {
        return this.identifier;
    }

    public final void handleDiscoveryCardShow(@NotNull AbstractC7318s.l discoveryInteraction, @NotNull Set<String> impressionURLs, @NotNull Function1<? super ProductDetailsAction, Unit> onAction, @NotNull InterfaceC74589u telemetry) {
        Intrinsics.checkNotNullParameter(discoveryInteraction, "discoveryInteraction");
        Intrinsics.checkNotNullParameter(impressionURLs, "impressionURLs");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        List<String> listM111748e = discoveryInteraction.getData().m111748e();
        if (listM111748e == null) {
            listM111748e = C41063f.m123527n();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM111748e) {
            if (!impressionURLs.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            logError("No URLs found for DiscoveryCardShow", telemetry);
        } else {
            impressionURLs.addAll(arrayList);
            Result.m122973a(m280057onTravelAdsCarouselRenderAndCardShow0E7RQCE(discoveryInteraction.getData(), onAction, telemetry));
        }
    }

    public final void handleDiscoveryInteraction(@NotNull AbstractC7318s discoveryInteraction, @NotNull Function1<? super ProductDetailsAction, Unit> onAction, @NotNull Set<String> impressionURLs, @NotNull InterfaceC74589u telemetry) {
        Intrinsics.checkNotNullParameter(discoveryInteraction, "discoveryInteraction");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        Intrinsics.checkNotNullParameter(impressionURLs, "impressionURLs");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        if (discoveryInteraction instanceof AbstractC7318s.p) {
            DiscoveryClientSideAnalytics data = ((AbstractC7318s.p) discoveryInteraction).getData();
            if (data != null) {
                Result.m122973a(m280057onTravelAdsCarouselRenderAndCardShow0E7RQCE(data, onAction, telemetry));
                return;
            }
            return;
        }
        if (discoveryInteraction instanceof AbstractC7318s.j) {
            DiscoveryUILinkAction discoveryUILinkAction = ((AbstractC7318s.j) discoveryInteraction).getData().getDiscoveryUILinkAction();
            onAlternateDestinationCardClick(discoveryUILinkAction.getResource().getUri().getHttpURI(), discoveryUILinkAction.getAnalytics().getDiscoveryClientSideAnalytics().m111748e(), onAction, telemetry);
            return;
        }
        if (!(discoveryInteraction instanceof AbstractC7318s.k)) {
            if (discoveryInteraction instanceof AbstractC7318s.l) {
                handleDiscoveryCardShow((AbstractC7318s.l) discoveryInteraction, impressionURLs, onAction, telemetry);
                return;
            }
            logError("Unknown interaction type: " + discoveryInteraction, telemetry);
            return;
        }
        List<String> listM111748e = ((AbstractC7318s.k) discoveryInteraction).getData().m111748e();
        if (listM111748e == null) {
            listM111748e = C41063f.m123527n();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM111748e) {
            if (!impressionURLs.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            logError("No URLs found for DiscoveryCardRender", telemetry);
            return;
        }
        impressionURLs.addAll(arrayList);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            onAction.invoke(new ProductDetailsAction.FireMesoBeacon((String) it.next()));
        }
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    /* renamed from: isEnabled */
    public boolean getIsEnabled() {
        return this.tnLEvaluator.isVariant(TnLMVTValue.TRAVEL_ADS_CAROUSEL_IN_PDP_CONTAINER, true);
    }

    public final void logError(@NotNull String message, @NotNull InterfaceC74589u telemetry) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        C74588t.m234663a(telemetry, new AbstractC74587s.Error("PDP_TRAVEL_ADS_CAROUSEL", message, C41076s.m123584f(TuplesKt.m122991a("Page", "PDP"))));
    }

    public final void onAlternateDestinationCardClick(HttpURI httpURI, List<String> clickBeacons, @NotNull Function1<? super ProductDetailsAction, Unit> onAction, @NotNull InterfaceC74589u telemetry) {
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        if (clickBeacons != null) {
            Iterator<T> it = clickBeacons.iterator();
            while (it.hasNext()) {
                onAction.invoke(new ProductDetailsAction.FireMesoBeacon((String) it.next()));
            }
        }
        if (httpURI != null) {
            onAction.invoke(new ProductDetailsAction.NavigateToProductDetails(httpURI.getValue(), ""));
        } else {
            logError("Invalid URI in onAlternateDestinationCardClick", telemetry);
        }
    }

    @NotNull
    /* renamed from: onTravelAdsCarouselRenderAndCardShow-0E7RQCE, reason: not valid java name */
    public final Object m280057onTravelAdsCarouselRenderAndCardShow0E7RQCE(@NotNull DiscoveryClientSideAnalytics analytics, @NotNull Function1<? super ProductDetailsAction, Unit> onAction, @NotNull InterfaceC74589u telemetry) {
        Object objM122974b;
        Unit unit;
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        try {
            Result.Companion companion = Result.INSTANCE;
            List<String> listM111748e = analytics.m111748e();
            if (listM111748e != null) {
                Iterator<T> it = listM111748e.iterator();
                while (it.hasNext()) {
                    onAction.invoke(new ProductDetailsAction.FireMesoBeacon((String) it.next()));
                }
                unit = Unit.f159932a;
            } else {
                unit = null;
            }
            objM122974b = Result.m122974b(unit);
        } catch (Throwable th4) {
            Result.Companion companion2 = Result.INSTANCE;
            objM122974b = Result.m122974b(ResultKt.m122983a(th4));
        }
        Throwable thM122977e = Result.m122977e(objM122974b);
        if (thM122977e != null) {
            logError("onTravelAdsCarouselRenderAndCardShow: " + thM122977e.getMessage(), telemetry);
        }
        return objM122974b;
    }
}
