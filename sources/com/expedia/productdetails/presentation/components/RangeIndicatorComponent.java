package com.expedia.productdetails.presentation.components;

import ah1.ChoreographyConfig;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.productdetails.data.UniversalDetailsInputState;
import com.expedia.productdetails.data.UniversalDetailsInputStateKt;
import com.expedia.productdetails.data.UniversalDetailsState;
import com.expedia.productdetails.presentation.DevicePaddingModifiersKt;
import com.expedia.productdetails.presentation.ProductDetailsAction;
import com.expedia.productdetails.template.ProductDetailsComponent;
import com.expedia.productdetails.template.ProductDetailsComponentId;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import eh2.C24774h0;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import md0.ContextInput;
import md0.PropertySearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import rz2.C66892f0;
import vb2.InterfaceC77553f;
import zk2.InterfaceC87968d;

/* compiled from: RangeIndicatorComponent.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JO\u0010\u0015\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0017¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lcom/expedia/productdetails/presentation/components/RangeIndicatorComponent;", "Lcom/expedia/productdetails/template/ProductDetailsComponent;", "Lvb2/f;", "lodgingPriceAlertsActionHandler", "Lzk2/d;", "permissionRequesterHandler", "<init>", "(Lvb2/f;Lzk2/d;)V", "Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Lcom/expedia/productdetails/data/UniversalDetailsState;", "detailsState", "Lcom/expedia/productdetails/data/UniversalDetailsInputState;", "detailsParamState", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "Lcom/expedia/productdetails/presentation/ProductDetailsAction;", "", "onAction", "ComponentView", "(Landroidx/compose/ui/Modifier;Ln0/d3;Ln0/d3;Lah1/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lvb2/f;", "Lzk2/d;", "Lcom/expedia/productdetails/template/ProductDetailsComponentId;", "getIdentifier", "()Lcom/expedia/productdetails/template/ProductDetailsComponentId;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "", "isEnabled", "()Z", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class RangeIndicatorComponent extends ProductDetailsComponent {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC77553f lodgingPriceAlertsActionHandler;

    @NotNull
    private final InterfaceC87968d permissionRequesterHandler;

    public RangeIndicatorComponent(@NotNull InterfaceC77553f lodgingPriceAlertsActionHandler, @NotNull InterfaceC87968d permissionRequesterHandler) {
        Intrinsics.checkNotNullParameter(lodgingPriceAlertsActionHandler, "lodgingPriceAlertsActionHandler");
        Intrinsics.checkNotNullParameter(permissionRequesterHandler, "permissionRequesterHandler");
        this.lodgingPriceAlertsActionHandler = lodgingPriceAlertsActionHandler;
        this.permissionRequesterHandler = permissionRequesterHandler;
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    public void ComponentView(@NotNull Modifier modifier, @NotNull InterfaceC53426d3<UniversalDetailsState> detailsState, @NotNull InterfaceC53426d3<UniversalDetailsInputState> detailsParamState, @NotNull ChoreographyConfig choreographyConfig, @NotNull Function1<? super ProductDetailsAction, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(detailsState, "detailsState");
        Intrinsics.checkNotNullParameter(detailsParamState, "detailsParamState");
        Intrinsics.checkNotNullParameter(choreographyConfig, "choreographyConfig");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(-1644488285);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1644488285, i14, -1, "com.expedia.productdetails.presentation.components.RangeIndicatorComponent.ComponentView (RangeIndicatorComponent.kt:37)");
        }
        PropertySearchCriteriaInput propertySearchCriteriaInputM146515a = UniversalDetailsInputStateKt.getPropertySearchCriteriaInput(detailsParamState.getValue()).m146515a();
        if (propertySearchCriteriaInputM146515a != null) {
            ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048a, 0);
            String id4 = detailsParamState.getValue().getDetailParams().getId();
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C24774h0.m73513V(DevicePaddingModifiersKt.m280044pdpContainerComponentHorizontalPadding3ABfNKs$default(C1998d1.m7352o(modifier, 0.0f, c18518c.m48128C5(interfaceC3048a, i15), 0.0f, c18518c.m48112A5(interfaceC3048a, i15), 5, null), 0.0f, 1, null), contextInputM209675E, id4, propertySearchCriteriaInputM146515a, this.permissionRequesterHandler, null, null, null, choreographyConfig, null, null, this.lodgingPriceAlertsActionHandler, null, interfaceC3048a, (ChoreographyConfig.f4220e << 24) | ((i14 << 15) & 234881024), 0, 5856);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    @NotNull
    public ProductDetailsComponentId getIdentifier() {
        return ProductDetailsComponentId.RANGE_INDICATOR;
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    /* renamed from: isEnabled */
    public boolean getIsEnabled() {
        return true;
    }
}
