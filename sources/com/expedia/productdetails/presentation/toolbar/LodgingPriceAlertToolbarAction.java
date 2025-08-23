package com.expedia.productdetails.presentation.toolbar;

import ah1.ChoreographyConfig;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.lodging.LodgingPriceAlertsDataPersistence;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.data.SnackbarModel;
import com.expedia.productdetails.data.UniversalDetailsInputState;
import com.expedia.productdetails.data.UniversalDetailsInputStateKt;
import com.expedia.productdetails.data.UniversalDetailsState;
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
import md0.PropertySearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import vb2.C77579n1;
import vb2.InterfaceC77553f;
import xb2.AbstractC82429a;
import zk2.InterfaceC87968d;

/* compiled from: LodgingPriceAlertToolbarAction.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJO\u0010\u0019\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015H\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001eR\u0014\u0010\"\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0014\u0010$\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Lcom/expedia/productdetails/presentation/toolbar/LodgingPriceAlertToolbarAction;", "Lcom/expedia/productdetails/template/ProductDetailsComponent;", "Lcom/expedia/bookings/lodging/LodgingPriceAlertsDataPersistence;", "lodgingPriceAlertsDataPersistence", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lvb2/f;", "lodgingPriceAlertsActionHandler", "Lzk2/d;", "permissionRequesterHandler", "<init>", "(Lcom/expedia/bookings/lodging/LodgingPriceAlertsDataPersistence;Lcom/expedia/bookings/tnl/TnLEvaluator;Lvb2/f;Lzk2/d;)V", "Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Lcom/expedia/productdetails/data/UniversalDetailsState;", "detailsState", "Lcom/expedia/productdetails/data/UniversalDetailsInputState;", "detailsParamState", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "Lcom/expedia/productdetails/presentation/ProductDetailsAction;", "", "onAction", "ComponentView", "(Landroidx/compose/ui/Modifier;Ln0/d3;Ln0/d3;Lah1/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/lodging/LodgingPriceAlertsDataPersistence;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lvb2/f;", "Lzk2/d;", "Lcom/expedia/productdetails/template/ProductDetailsComponentId;", "getIdentifier", "()Lcom/expedia/productdetails/template/ProductDetailsComponentId;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "", "isEnabled", "()Z", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class LodgingPriceAlertToolbarAction extends ProductDetailsComponent {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC77553f lodgingPriceAlertsActionHandler;

    @NotNull
    private final LodgingPriceAlertsDataPersistence lodgingPriceAlertsDataPersistence;

    @NotNull
    private final InterfaceC87968d permissionRequesterHandler;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public LodgingPriceAlertToolbarAction(@NotNull LodgingPriceAlertsDataPersistence lodgingPriceAlertsDataPersistence, @NotNull TnLEvaluator tnLEvaluator, @NotNull InterfaceC77553f lodgingPriceAlertsActionHandler, @NotNull InterfaceC87968d permissionRequesterHandler) {
        Intrinsics.checkNotNullParameter(lodgingPriceAlertsDataPersistence, "lodgingPriceAlertsDataPersistence");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(lodgingPriceAlertsActionHandler, "lodgingPriceAlertsActionHandler");
        Intrinsics.checkNotNullParameter(permissionRequesterHandler, "permissionRequesterHandler");
        this.lodgingPriceAlertsDataPersistence = lodgingPriceAlertsDataPersistence;
        this.tnLEvaluator = tnLEvaluator;
        this.lodgingPriceAlertsActionHandler = lodgingPriceAlertsActionHandler;
        this.permissionRequesterHandler = permissionRequesterHandler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComponentView$lambda$1$lambda$0(Function1 function1, AbstractC82429a action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof AbstractC82429a.OnToastAction) {
            AbstractC82429a.OnToastAction onToastAction = (AbstractC82429a.OnToastAction) action;
            function1.invoke(new ProductDetailsAction.ShowSnackbar(new SnackbarModel(onToastAction.getMessage(), onToastAction.getDuration(), null, null)));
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
        interfaceC3048a.mo12271u(-459434868);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-459434868, i14, -1, "com.expedia.productdetails.presentation.toolbar.LodgingPriceAlertToolbarAction.ComponentView (LodgingPriceAlertToolbarAction.kt:39)");
        }
        Modifier.Companion companion = Modifier.INSTANCE;
        boolean zIsHotelPriceAlertsSheetFirstTime = this.lodgingPriceAlertsDataPersistence.isHotelPriceAlertsSheetFirstTime();
        String id4 = detailsParamState.getValue().getDetailParams().getId();
        AbstractC46506w0<PropertySearchCriteriaInput> propertySearchCriteriaInput = UniversalDetailsInputStateKt.getPropertySearchCriteriaInput(detailsParamState.getValue());
        boolean shouldHandleAlertDeeplink = detailsState.getValue().getShouldHandleAlertDeeplink();
        InterfaceC77553f interfaceC77553f = this.lodgingPriceAlertsActionHandler;
        InterfaceC87968d interfaceC87968d = this.permissionRequesterHandler;
        interfaceC3048a.mo12271u(-1887524722);
        boolean z14 = (((57344 & i14) ^ 24576) > 16384 && interfaceC3048a.mo12268t(onAction)) || (i14 & 24576) == 16384;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: com.expedia.productdetails.presentation.toolbar.n
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LodgingPriceAlertToolbarAction.ComponentView$lambda$1$lambda$0(onAction, (AbstractC82429a) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C77579n1.m243403b(null, zIsHotelPriceAlertsSheetFirstTime, id4, propertySearchCriteriaInput, null, null, null, false, null, null, null, companion, true, interfaceC87968d, interfaceC77553f, shouldHandleAlertDeeplink, (Function1) objMo12199O, interfaceC3048a, 0, 432, 2033);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    @NotNull
    public ProductDetailsComponentId getIdentifier() {
        return ProductDetailsComponentId.LODGING_PRICE_ALERTS_ACTION;
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    /* renamed from: isEnabled */
    public boolean getIsEnabled() {
        return (this.tnLEvaluator.isVariant(TnLMVTValue.HCOM_LODGING_PRICING_ALERTS, true) && this.tnLEvaluator.isVariant(TnLMVTValue.HCOM_LODGING_PRICE_ALERTS_CONTAINERS_FG, true)) || this.tnLEvaluator.isVariant(TnLMVTValue.BEX_LODGING_PRICE_ALERTS_FG, true);
    }
}
