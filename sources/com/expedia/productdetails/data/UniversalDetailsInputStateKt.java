package com.expedia.productdetails.data;

import com.expedia.bookings.data.hotels.SearchOfferData;
import com.expedia.bookings.utils.PropertyMarketingInfoInputUtils;
import com.expedia.data.UniversalDetailParams;
import com.expedia.data.UniversalFilterParams;
import com.expedia.data.UniversalSearchParams;
import com.expedia.data.lodging.LodgingDetailParams;
import com.expedia.data.lodging.LodgingSearchParams;
import com.expedia.data.lodging.PropertyTravelAdTrackingInfoInputData;
import com.expedia.data.lodging.PropertyTravelAdTrackingInfoInputDataKt;
import com.expedia.data.mappers.UniversalParamsMapperKt;
import com.expedia.data.mappers.productdetails.LodgingDetailParamsMapperKt;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.DestinationInput;
import md0.PrimaryPropertyCriteriaInput;
import md0.ProductIdentifierInput;
import md0.PropertyMarketingInfoInput;
import md0.PropertySearchCriteriaInput;
import md0.PropertyTravelAdTrackingInfoInput;
import md0.SearchOfferInput;
import md0.SelectedValueInput;
import md0.xh1;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalDetailsInputState.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\t\u001a\u0004\u0018\u00010\b*\u00020\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\f\u001a\u0004\u0018\u00010\u000b*\u00020\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0019\u0010\u0011\u001a\u00020\u000e*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012\u001a%\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0002\u0010\u0019\u001a\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u001a*\u00020\u0000¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/productdetails/data/UniversalDetailsInputState;", "Lmd0/jx2;", "getProductIdentifierInput", "(Lcom/expedia/productdetails/data/UniversalDetailsInputState;)Lmd0/jx2;", "Lma/w0;", "Lmd0/w23;", "getPropertySearchCriteriaInput", "(Lcom/expedia/productdetails/data/UniversalDetailsInputState;)Lma/w0;", "Lmd0/q13;", "getPropertyMarketingInfoInput", "(Lcom/expedia/productdetails/data/UniversalDetailsInputState;)Lmd0/q13;", "Lmd0/m33;", "getAdTrackingInfoInput", "(Lcom/expedia/productdetails/data/UniversalDetailsInputState;)Lmd0/m33;", "Lmd0/lw2;", "", "propertyId", "setPropertyId", "(Lmd0/lw2;Ljava/lang/String;)Lmd0/lw2;", "Lcom/expedia/data/UniversalDetailParams;", "detailParams", "Lcom/expedia/data/UniversalSearchParams;", "searchParams", "Lcom/expedia/data/UniversalFilterParams;", "filterParams", "(Lcom/expedia/data/UniversalDetailParams;Lcom/expedia/data/UniversalSearchParams;Lcom/expedia/data/UniversalFilterParams;)Lmd0/jx2;", "Lmd0/t83;", "getSearchOfferInput", "(Lcom/expedia/productdetails/data/UniversalDetailsInputState;)Lmd0/t83;", "product-details_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class UniversalDetailsInputStateKt {
    public static final PropertyTravelAdTrackingInfoInput getAdTrackingInfoInput(@NotNull UniversalDetailsInputState universalDetailsInputState) {
        PropertyTravelAdTrackingInfoInputData adTrackingInfoInput;
        Intrinsics.checkNotNullParameter(universalDetailsInputState, "<this>");
        if (!(universalDetailsInputState.getDetailParams() instanceof LodgingDetailParams) || (adTrackingInfoInput = ((LodgingDetailParams) universalDetailsInputState.getDetailParams()).getAdTrackingInfoInput()) == null) {
            return null;
        }
        return PropertyTravelAdTrackingInfoInputDataKt.toPropertyTravelAdTrackingInfoInput(adTrackingInfoInput);
    }

    @NotNull
    public static final ProductIdentifierInput getProductIdentifierInput(@NotNull UniversalDetailsInputState universalDetailsInputState) {
        Intrinsics.checkNotNullParameter(universalDetailsInputState, "<this>");
        return getProductIdentifierInput(universalDetailsInputState.getDetailParams(), universalDetailsInputState.getSearchParams(), universalDetailsInputState.getFilterParams());
    }

    public static final PropertyMarketingInfoInput getPropertyMarketingInfoInput(@NotNull UniversalDetailsInputState universalDetailsInputState) {
        Intrinsics.checkNotNullParameter(universalDetailsInputState, "<this>");
        if (!(universalDetailsInputState.getDetailParams() instanceof LodgingDetailParams)) {
            return null;
        }
        Integer mctc = ((LodgingDetailParams) universalDetailsInputState.getDetailParams()).getMctc();
        return new PropertyMarketingInfoInput(null, null, null, null, null, null, null, null, null, null, null, null, PropertyMarketingInfoInputUtils.INSTANCE.mapMCTCToMarketingChannels(mctc), null, AbstractC46506w0.INSTANCE.m146519c(mctc), null, null, null, null, null, null, null, 4173823, null);
    }

    @NotNull
    public static final AbstractC46506w0<PropertySearchCriteriaInput> getPropertySearchCriteriaInput(@NotNull UniversalDetailsInputState universalDetailsInputState) {
        Intrinsics.checkNotNullParameter(universalDetailsInputState, "<this>");
        return UniversalParamsMapperKt.getPropertySearchCriteriaInput(universalDetailsInputState.getSearchParams(), universalDetailsInputState.getFilterParams());
    }

    public static final SearchOfferInput getSearchOfferInput(@NotNull UniversalDetailsInputState universalDetailsInputState) {
        LodgingSearchParams lodgingSearchParams;
        Intrinsics.checkNotNullParameter(universalDetailsInputState, "<this>");
        UniversalDetailParams detailParams = universalDetailsInputState.getDetailParams();
        LodgingDetailParams lodgingDetailParams = detailParams instanceof LodgingDetailParams ? (LodgingDetailParams) detailParams : null;
        SearchOfferData searchOfferData = (lodgingDetailParams == null || (lodgingSearchParams = lodgingDetailParams.getLodgingSearchParams()) == null) ? null : lodgingSearchParams.getSearchOfferData();
        if (searchOfferData == null) {
            return null;
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        String roomTypeId = searchOfferData.getRoomTypeId();
        if (roomTypeId.length() <= 0) {
            roomTypeId = null;
        }
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(roomTypeId);
        String ratePlanId = searchOfferData.getRatePlanId();
        return new SearchOfferInput(companion.m146518b(C41062e.m123518e(new SelectedValueInput("selectedRoomBadgeType", "brandedDeal"))), null, companion.m146519c(ratePlanId.length() > 0 ? ratePlanId : null), abstractC46506w0M146519c, 2, null);
    }

    @NotNull
    public static final PrimaryPropertyCriteriaInput setPropertyId(@NotNull PrimaryPropertyCriteriaInput primaryPropertyCriteriaInput, @NotNull String propertyId) {
        Intrinsics.checkNotNullParameter(primaryPropertyCriteriaInput, "<this>");
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        DestinationInput destination = primaryPropertyCriteriaInput.getDestination();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return PrimaryPropertyCriteriaInput.m153513b(primaryPropertyCriteriaInput, null, DestinationInput.m147213b(destination, null, null, null, companion.m146518b(propertyId), companion.m146518b(C41063f.m123521h(propertyId)), null, null, 103, null), null, null, 13, null);
    }

    @NotNull
    public static final ProductIdentifierInput getProductIdentifierInput(@NotNull UniversalDetailParams detailParams, @NotNull UniversalSearchParams searchParams, @NotNull UniversalFilterParams filterParams) {
        Intrinsics.checkNotNullParameter(detailParams, "detailParams");
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        Intrinsics.checkNotNullParameter(filterParams, "filterParams");
        if ((detailParams instanceof LodgingDetailParams) && (searchParams instanceof LodgingSearchParams)) {
            return LodgingDetailParamsMapperKt.toProductIdentifierInput((LodgingDetailParams) detailParams, (LodgingSearchParams) searchParams, filterParams);
        }
        return new ProductIdentifierInput("", null, null, null, null, xh1.f206135q, 30, null);
    }
}
