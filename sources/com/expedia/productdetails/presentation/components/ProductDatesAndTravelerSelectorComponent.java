package com.expedia.productdetails.presentation.components;

import ah1.ChoreographyConfig;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.featureconfig.SatelliteFeatureConfigManager;
import com.expedia.productdetails.data.UniversalDetailsInputState;
import com.expedia.productdetails.data.UniversalDetailsInputStateKt;
import com.expedia.productdetails.data.UniversalDetailsState;
import com.expedia.productdetails.presentation.DevicePaddingModifiersKt;
import com.expedia.productdetails.presentation.ProductDetailsAction;
import com.expedia.productdetails.presentation.ProductDetailsIdentifiers;
import com.expedia.productdetails.template.ProductDetailsComponent;
import com.expedia.productdetails.template.ProductDetailsComponentId;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ChildInput;
import md0.ProductIdentifierInput;
import md0.RoomInput;
import org.jetbrains.annotations.NotNull;
import uf2.AbstractC75595a;
import vf2.C77758j;

/* compiled from: ProductDatesAndTravelerSelectorComponent.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JC\u0010\u000b\u001a,\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00060\t0\b*\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJO\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f2\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0016H\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010 \u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001c2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0016H\u0001¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u0014\u0010%\u001a\u00020\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Lcom/expedia/productdetails/presentation/components/ProductDatesAndTravelerSelectorComponent;", "Lcom/expedia/productdetails/template/ProductDetailsComponent;", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", SatelliteFeatureConfigManager.PREFS_FILE_NAME, "<init>", "(Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;)V", "", "Lmd0/y63;", "Lkotlin/Pair;", "", "", "toTravelerMap", "(Ljava/util/List;)Lkotlin/Pair;", "Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Lcom/expedia/productdetails/data/UniversalDetailsState;", "detailsState", "Lcom/expedia/productdetails/data/UniversalDetailsInputState;", "detailsParamState", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "Lcom/expedia/productdetails/presentation/ProductDetailsAction;", "", "onAction", "ComponentView", "(Landroidx/compose/ui/Modifier;Ln0/d3;Ln0/d3;Lah1/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Luf2/a;", "action", "handleDateTravelerAction$product_details_release", "(Luf2/a;Lkotlin/jvm/functions/Function1;)V", "handleDateTravelerAction", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "Lcom/expedia/productdetails/template/ProductDetailsComponentId;", "getIdentifier", "()Lcom/expedia/productdetails/template/ProductDetailsComponentId;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "", "isEnabled", "()Z", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ProductDatesAndTravelerSelectorComponent extends ProductDetailsComponent {
    public static final int $stable = 8;

    @NotNull
    private final ProductFlavourFeatureConfig featureConfig;

    public ProductDatesAndTravelerSelectorComponent(@NotNull ProductFlavourFeatureConfig featureConfig) {
        Intrinsics.checkNotNullParameter(featureConfig, "featureConfig");
        this.featureConfig = featureConfig;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComponentView$lambda$1$lambda$0(ProductDatesAndTravelerSelectorComponent productDatesAndTravelerSelectorComponent, Function1 function1, AbstractC75595a action) {
        Intrinsics.checkNotNullParameter(action, "action");
        productDatesAndTravelerSelectorComponent.handleDateTravelerAction$product_details_release(action, function1);
        return Unit.f159932a;
    }

    private final Pair<Map<Integer, Integer>, Map<Integer, List<Integer>>> toTravelerMap(List<RoomInput> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        int i14 = 0;
        for (Object obj : list) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            RoomInput roomInput = (RoomInput) obj;
            linkedHashMap.put(Integer.valueOf(i15), Integer.valueOf(roomInput.getAdults()));
            List<ChildInput> listM146515a = roomInput.m162682b().m146515a();
            if (listM146515a != null) {
                Integer numValueOf = Integer.valueOf(i15);
                List<ChildInput> list2 = listM146515a;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((ChildInput) it.next()).getAge()));
                }
                linkedHashMap2.put(numValueOf, arrayList);
            }
            i14 = i15;
        }
        return new Pair<>(linkedHashMap, linkedHashMap2);
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    public void ComponentView(@NotNull Modifier modifier, @NotNull InterfaceC53426d3<UniversalDetailsState> detailsState, @NotNull InterfaceC53426d3<UniversalDetailsInputState> detailsParamState, @NotNull ChoreographyConfig choreographyConfig, @NotNull final Function1<? super ProductDetailsAction, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(detailsState, "detailsState");
        Intrinsics.checkNotNullParameter(detailsParamState, "detailsParamState");
        Intrinsics.checkNotNullParameter(choreographyConfig, "choreographyConfig");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(-66098199);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-66098199, i14, -1, "com.expedia.productdetails.presentation.components.ProductDatesAndTravelerSelectorComponent.ComponentView (ProductDatesAndTravelerSelectorComponent.kt:36)");
        }
        boolean z14 = true;
        Modifier modifierM15206a = C3519q2.m15206a(DevicePaddingModifiersKt.m280044pdpContainerComponentHorizontalPadding3ABfNKs$default(DevicePaddingModifiersKt.m280046pdpContainerComponentTopPadding3ABfNKs$default(modifier, 0.0f, 1, null), 0.0f, 1, null), ProductDetailsIdentifiers.TEST_TAG_PRODUCT_DATES_AND_TRAVELER_SELECTOR);
        ProductIdentifierInput productIdentifierInput = UniversalDetailsInputStateKt.getProductIdentifierInput(detailsParamState.getValue());
        interfaceC3048a.mo12271u(-716230154);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this);
        if ((((57344 & i14) ^ 24576) <= 16384 || !interfaceC3048a.mo12268t(onAction)) && (i14 & 24576) != 16384) {
            z14 = false;
        }
        boolean z15 = zMo12203Q | z14;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: com.expedia.productdetails.presentation.components.a1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProductDatesAndTravelerSelectorComponent.ComponentView$lambda$1$lambda$0(this.f54211d, onAction, (AbstractC75595a) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C77758j.m243885f(productIdentifierInput, modifierM15206a, choreographyConfig, (Function1) objMo12199O, interfaceC3048a, (ChoreographyConfig.f4220e << 6) | ((i14 >> 3) & 896), 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    @NotNull
    public ProductDetailsComponentId getIdentifier() {
        return ProductDetailsComponentId.PRODUCT_DATES_TRAVELER_SELECTOR;
    }

    public final void handleDateTravelerAction$product_details_release(@NotNull AbstractC75595a action, @NotNull Function1<? super ProductDetailsAction, Unit> onAction) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        if (action instanceof AbstractC75595a.TravelersChanged) {
            Pair<Map<Integer, Integer>, Map<Integer, List<Integer>>> travelerMap = toTravelerMap(((AbstractC75595a.TravelersChanged) action).getSearchCriteriaInput().getPrimary().m153518f());
            onAction.invoke(new ProductDetailsAction.UpdateTravelersMap(travelerMap.m122970e(), travelerMap.m122971f()));
            onAction.invoke(new ProductDetailsAction.UpdateLastVisibleComponentIdForScroll(getIdentifier().getIdentifier()));
        } else {
            if (!(action instanceof AbstractC75595a.DateSelected)) {
                throw new NoWhenBranchMatchedException();
            }
            onAction.invoke(new ProductDetailsAction.UpdateDates(((AbstractC75595a.DateSelected) action).getDates()));
            onAction.invoke(new ProductDetailsAction.UpdateLastVisibleComponentIdForScroll(getIdentifier().getIdentifier()));
        }
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    /* renamed from: isEnabled */
    public boolean getIsEnabled() {
        return !this.featureConfig.isVrBrand();
    }
}
