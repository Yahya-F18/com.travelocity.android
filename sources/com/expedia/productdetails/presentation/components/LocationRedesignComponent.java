package com.expedia.productdetails.presentation.components;

import ah1.ChoreographyConfig;
import ah2.C0925j0;
import ah2.LodgingPropertySummaryConfigData;
import android.content.res.Configuration;
import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.android.maps.api.configuration.EGMapConfiguration;
import com.expedia.bookings.androidcommon.utils.DeviceTypeProvider;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.productdetails.data.UniversalDetailsInputState;
import com.expedia.productdetails.data.UniversalDetailsInputStateKt;
import com.expedia.productdetails.data.UniversalDetailsState;
import com.expedia.productdetails.presentation.DevicePaddingModifiersKt;
import com.expedia.productdetails.presentation.ProductDetailsAction;
import com.expedia.productdetails.presentation.ProductDetailsIdentifiers;
import com.expedia.productdetails.presentation.components.LocationRedesignComponent;
import com.expedia.productdetails.template.ProductDetailsComponent;
import com.expedia.productdetails.template.ProductDetailsComponentId;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ProductIdentifierInput;
import md0.PropertySearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import rf2.AbstractC65356c0;
import tm2.AbstractC73759z;
import tm2.C73698e2;

/* compiled from: LocationRedesignComponent.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JO\u0010\u0015\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0017¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u001a\u0010\u001a\u001a\u00020\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lcom/expedia/productdetails/presentation/components/LocationRedesignComponent;", "Lcom/expedia/productdetails/template/ProductDetailsComponent;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/androidcommon/utils/DeviceTypeProvider;", "deviceTypeProvider", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/androidcommon/utils/DeviceTypeProvider;)V", "Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Lcom/expedia/productdetails/data/UniversalDetailsState;", "detailsState", "Lcom/expedia/productdetails/data/UniversalDetailsInputState;", "detailsParamState", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "Lcom/expedia/productdetails/presentation/ProductDetailsAction;", "", "onAction", "ComponentView", "(Landroidx/compose/ui/Modifier;Ln0/d3;Ln0/d3;Lah1/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/androidcommon/utils/DeviceTypeProvider;", "Lcom/expedia/productdetails/template/ProductDetailsComponentId;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Lcom/expedia/productdetails/template/ProductDetailsComponentId;", "getIdentifier", "()Lcom/expedia/productdetails/template/ProductDetailsComponentId;", "", "isEnabled", "()Z", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class LocationRedesignComponent extends ProductDetailsComponent {
    public static final int $stable = 8;

    @NotNull
    private final DeviceTypeProvider deviceTypeProvider;

    @NotNull
    private final ProductDetailsComponentId identifier;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    /* compiled from: LocationRedesignComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.productdetails.presentation.components.LocationRedesignComponent$ComponentView$1 */
    public static final class C172321 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ ChoreographyConfig $choreographyConfig;
        final /* synthetic */ InterfaceC53426d3<UniversalDetailsInputState> $detailsParamState;
        final /* synthetic */ Modifier $modifier;
        final /* synthetic */ InterfaceC53449i1<Boolean> $showMapsOverlay;
        final /* synthetic */ InterfaceC53449i1<Boolean> $showReviewsOverlay;

        public C172321(InterfaceC53426d3<UniversalDetailsInputState> interfaceC53426d3, Modifier modifier, ChoreographyConfig choreographyConfig, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12) {
            this.$detailsParamState = interfaceC53426d3;
            this.$modifier = modifier;
            this.$choreographyConfig = choreographyConfig;
            this.$showMapsOverlay = interfaceC53449i1;
            this.$showReviewsOverlay = interfaceC53449i12;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, AbstractC73759z it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it instanceof AbstractC73759z.b) {
                interfaceC53449i1.setValue(Boolean.TRUE);
            } else {
                if (!(it instanceof AbstractC73759z.HighlightLinkClickedEvent)) {
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC53449i12.setValue(Boolean.TRUE);
            }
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
                C3049b.m12472S(144832521, i14, -1, "com.expedia.productdetails.presentation.components.LocationRedesignComponent.ComponentView.<anonymous> (LocationRedesignComponent.kt:56)");
            }
            String identifier = LocationRedesignComponent.this.getIdentifier().getIdentifier();
            ProductIdentifierInput productIdentifierInput = UniversalDetailsInputStateKt.getProductIdentifierInput(this.$detailsParamState.getValue());
            Modifier modifierM15206a = C3519q2.m15206a(DevicePaddingModifiersKt.m280044pdpContainerComponentHorizontalPadding3ABfNKs$default(DevicePaddingModifiersKt.m280046pdpContainerComponentTopPadding3ABfNKs$default(this.$modifier, 0.0f, 1, null), 0.0f, 1, null), ProductDetailsIdentifiers.TEST_TAG_LOCATION_REDESIGN);
            EGMapConfiguration eGMapConfiguration = new EGMapConfiguration(0.0f, null, null, false, false, 0, 0, 0, 0, 0, 0, 0.0f, 0.0f, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 511, null);
            ChoreographyConfig choreographyConfig = this.$choreographyConfig;
            interfaceC3048a.mo12271u(-1544770359);
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.$showMapsOverlay;
            final InterfaceC53449i1<Boolean> interfaceC53449i12 = this.$showReviewsOverlay;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.productdetails.presentation.components.l0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LocationRedesignComponent.C172321.invoke$lambda$1$lambda$0(interfaceC53449i1, interfaceC53449i12, (AbstractC73759z) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C73698e2.m232334b(null, productIdentifierInput, null, null, null, false, choreographyConfig, null, identifier, null, modifierM15206a, eGMapConfiguration, (Function1) objMo12199O, interfaceC3048a, ChoreographyConfig.f4220e << 18, 432, 701);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public LocationRedesignComponent(@NotNull TnLEvaluator tnLEvaluator, @NotNull DeviceTypeProvider deviceTypeProvider) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(deviceTypeProvider, "deviceTypeProvider");
        this.tnLEvaluator = tnLEvaluator;
        this.deviceTypeProvider = deviceTypeProvider;
        this.identifier = ProductDetailsComponentId.PRODUCT_LOCATION_REDESIGN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComponentView$lambda$3$lambda$2(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComponentView$lambda$5$lambda$4(AbstractC65356c0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComponentView$lambda$7$lambda$6(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    public void ComponentView(@NotNull Modifier modifier, @NotNull InterfaceC53426d3<UniversalDetailsState> detailsState, @NotNull InterfaceC53426d3<UniversalDetailsInputState> detailsParamState, @NotNull ChoreographyConfig choreographyConfig, @NotNull Function1<? super ProductDetailsAction, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(detailsState, "detailsState");
        Intrinsics.checkNotNullParameter(detailsParamState, "detailsParamState");
        Intrinsics.checkNotNullParameter(choreographyConfig, "choreographyConfig");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a2.mo12271u(1274662091);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1274662091, i14, -1, "com.expedia.productdetails.presentation.components.LocationRedesignComponent.ComponentView (LocationRedesignComponent.kt:52)");
        }
        interfaceC3048a2.mo12271u(1130853109);
        Object objMo12199O = interfaceC3048a2.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
            interfaceC3048a2.mo12187I(objMo12199O);
        }
        final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a2.mo12262r();
        interfaceC3048a2.mo12271u(1130855285);
        Object objMo12199O2 = interfaceC3048a2.mo12199O();
        if (objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
            interfaceC3048a2.mo12187I(objMo12199O2);
        }
        final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
        interfaceC3048a2.mo12262r();
        LocationRedesignComponentKt.m280055SetCompositionLocalskHDZbjc(C42759h.m134762p(((Configuration) interfaceC3048a2.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenHeightDp), C76975c.m241308e(144832521, true, new C172321(detailsParamState, modifier, choreographyConfig, interfaceC53449i1, interfaceC53449i12), interfaceC3048a2, 54), interfaceC3048a2, 48);
        interfaceC3048a2.mo12271u(1130894073);
        if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
            String id4 = UniversalDetailsInputStateKt.getProductIdentifierInput(detailsParamState.getValue()).getId();
            String productDetailsTitle = detailsState.getValue().getProductDetailsTitle();
            if (productDetailsTitle == null) {
                productDetailsTitle = "";
            }
            AbstractC46506w0<PropertySearchCriteriaInput> propertySearchCriteriaInput = UniversalDetailsInputStateKt.getPropertySearchCriteriaInput(detailsParamState.getValue());
            AbstractC46506w0.a aVarM146517a = AbstractC46506w0.INSTANCE.m146517a();
            LodgingPropertySummaryConfigData lodgingPropertySummaryConfigData = new LodgingPropertySummaryConfigData(0, false, false, false, null, null, false, null, false, false, 1023, null);
            interfaceC3048a2.mo12271u(1130908980);
            Object objMo12199O3 = interfaceC3048a2.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: com.expedia.productdetails.presentation.components.i0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LocationRedesignComponent.ComponentView$lambda$3$lambda$2(interfaceC53449i1);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O3);
            }
            Function0 function0 = (Function0) objMo12199O3;
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(1130911285);
            Object objMo12199O4 = interfaceC3048a2.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: com.expedia.productdetails.presentation.components.j0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LocationRedesignComponent.ComponentView$lambda$5$lambda$4((AbstractC65356c0) obj);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O4);
            }
            interfaceC3048a2.mo12262r();
            C0925j0.m2866n(id4, productDetailsTitle, propertySearchCriteriaInput, aVarM146517a, lodgingPropertySummaryConfigData, function0, (Function1) objMo12199O4, null, interfaceC3048a2, (LodgingPropertySummaryConfigData.f4783k << 12) | 1769472, 128);
            interfaceC3048a2 = interfaceC3048a2;
        }
        interfaceC3048a2.mo12262r();
        if (((Boolean) interfaceC53449i12.getValue()).booleanValue()) {
            interfaceC3048a2.mo12271u(1130915260);
            Object objMo12199O5 = interfaceC3048a2.mo12199O();
            if (objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function1() { // from class: com.expedia.productdetails.presentation.components.k0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LocationRedesignComponent.ComponentView$lambda$7$lambda$6(interfaceC53449i12, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O5);
            }
            interfaceC3048a2.mo12262r();
            LocationComponentKt.ReviewsOverlay(detailsParamState, onAction, (Function1) objMo12199O5, interfaceC3048a2, ((i14 >> 6) & 14) | 384 | ((i14 >> 9) & 112));
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a2.mo12262r();
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    @NotNull
    public ProductDetailsComponentId getIdentifier() {
        return this.identifier;
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    /* renamed from: isEnabled */
    public boolean getIsEnabled() {
        return this.tnLEvaluator.isVariant(TnLMVTValue.TOP_OF_PDP_REDESIGN, false) && !this.deviceTypeProvider.isTablet();
    }
}
