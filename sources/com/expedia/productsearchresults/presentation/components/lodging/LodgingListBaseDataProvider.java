package com.expedia.productsearchresults.presentation.components.lodging;

import com.expedia.analytics.legacy.uisprime.UISConstants;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.expedia.productsearchresults.data.UniversalPropertiesInputState;
import com.expedia.productsearchresults.data.UniversalPropertiesInputStateKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.ProductShoppingCriteriaInput;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import s72.UISPrimePageIdentity;
import td2.LodgingPropertiesInputState;

/* compiled from: LodgingListBaseDataProvider.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/productsearchresults/presentation/components/lodging/LodgingListBaseDataProvider;", "", "footerProviderFactory", "Lcom/expedia/productsearchresults/presentation/components/lodging/LodgingPropertySearchFooterProviderFactory;", "<init>", "(Lcom/expedia/productsearchresults/presentation/components/lodging/LodgingPropertySearchFooterProviderFactory;)V", "lodgingSRPPageIdentifier", "", "build", "Lcom/expedia/productsearchresults/presentation/components/lodging/LodgingListingBaseData;", "inputState", "Lcom/expedia/productsearchresults/data/UniversalPropertiesInputState;", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class LodgingListBaseDataProvider {
    public static final int $stable = 8;

    @NotNull
    private final LodgingPropertySearchFooterProviderFactory footerProviderFactory;

    @NotNull
    private final String lodgingSRPPageIdentifier;

    public LodgingListBaseDataProvider(@NotNull LodgingPropertySearchFooterProviderFactory footerProviderFactory) {
        Intrinsics.checkNotNullParameter(footerProviderFactory, "footerProviderFactory");
        this.footerProviderFactory = footerProviderFactory;
        this.lodgingSRPPageIdentifier = HotelDetailConstants.LODGING_SRP_PAGE_IDENTIFIER;
    }

    @NotNull
    public final LodgingListingBaseData build(@NotNull UniversalPropertiesInputState inputState) {
        AbstractC46506w0<ShoppingSearchCriteriaInput> abstractC46506w0M158845d;
        Intrinsics.checkNotNullParameter(inputState, "inputState");
        LodgingPropertiesInputState lodgingPropertiesInputState = UniversalPropertiesInputStateKt.getLodgingPropertiesInputState(inputState.getSearchParams(), inputState.getPaginationParams(), inputState.getBatching());
        ProductShoppingCriteriaInput productShoppingCriteriaInput = lodgingPropertiesInputState.getProductShoppingCriteriaInput();
        return new LodgingListingBaseData(lodgingPropertiesInputState, lodgingPropertiesInputState.getPropertySearchCriteria(), (productShoppingCriteriaInput == null || (abstractC46506w0M158845d = productShoppingCriteriaInput.m158845d()) == null) ? null : abstractC46506w0M158845d.m146515a(), this.footerProviderFactory.create(lodgingPropertiesInputState), new UISPrimePageIdentity(UISConstants.UISPrimeFunnelLocationType.SEARCH.getValue(), UISConstants.UISPrimeProductType.HOTELS.getValue(), this.lodgingSRPPageIdentifier));
    }
}
